package frc.robot.mechanisms.arm;

import static frc.robot.mechanismsConstants.IntakeConstants.*;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.ArmFeedforward;
import edu.wpi.first.math.controller.ProfiledPIDController;
import edu.wpi.first.math.trajectory.TrapezoidProfile;
import edu.wpi.first.math.util.Units;

public class ArmIOSparkMax implements ArmIO {

  private final SparkMax leader = new SparkMax(ARM_LEADER_ID, MotorType.kBrushless);
  private final SparkMax follower = new SparkMax(ARM_FOLLOWER_ID, MotorType.kBrushless);
  private final RelativeEncoder encoder = leader.getEncoder();

  private final ProfiledPIDController pid = new ProfiledPIDController(
      8.0, 0.0, 0.3, new TrapezoidProfile.Constraints(Math.PI, 2 * Math.PI));
  private final ArmFeedforward feedforward = new ArmFeedforward(0.0, 0.4, 1.9);

  private boolean enabled = false;
  private double goalDeg = ARM_START_DEG;

  public ArmIOSparkMax() {
    SparkMaxConfig config = new SparkMaxConfig();
    config.idleMode(IdleMode.kBrake).smartCurrentLimit(40);
    config.encoder
        .positionConversionFactor(360.0 / ARM_GEARING)          
        .velocityConversionFactor(360.0 / ARM_GEARING / 60.0); 
    leader.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    SparkMaxConfig followerConfig = new SparkMaxConfig();
    followerConfig.idleMode(IdleMode.kBrake).smartCurrentLimit(40).follow(leader, true);
    follower.configure(followerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    encoder.setPosition(ARM_START_DEG); 
  }

  @Override
  public void updateInputs(ArmInputs inputs) {
    if (enabled) {
      double pidVolts = pid.calculate(
          Units.degreesToRadians(encoder.getPosition()), Units.degreesToRadians(goalDeg));
      var sp = pid.getSetpoint();
      leader.setVoltage(MathUtil.clamp(pidVolts + feedforward.calculate(sp.position, sp.velocity), -12, 12));
    }

    inputs.angleDeg = encoder.getPosition();
    inputs.velocityDegPerSec = encoder.getVelocity();
    inputs.appliedVolts = leader.getAppliedOutput() * leader.getBusVoltage();
  }

  @Override
  public void applyOutput(double volts) {
    enabled = false;
    leader.setVoltage(MathUtil.clamp(volts, -12, 12));
  }

  @Override
  public void setAngle(double angleDeg) {
    if (!enabled) {
      pid.reset(Units.degreesToRadians(encoder.getPosition()),
                Units.degreesToRadians(encoder.getVelocity()));
      enabled = true;
    }
    goalDeg = MathUtil.clamp(angleDeg, ARM_MIN_DEG, ARM_MAX_DEG);
  }

  @Override
  public void holdPosition() {
    if (!enabled) {
      setAngle(encoder.getPosition());
    }
  }
}
