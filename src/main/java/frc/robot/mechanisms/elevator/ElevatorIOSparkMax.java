package frc.robot.mechanisms.elevator;

import static frc.robot.mechanismsConstants.IntakeConstants.*;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.ProfiledPIDController;
import edu.wpi.first.math.trajectory.TrapezoidProfile;

public class ElevatorIOSparkMax implements ElevatorIO {

  private final SparkMax leader = new SparkMax(ELEVATOR_LEADER_ID, MotorType.kBrushless);
  private final SparkMax follower = new SparkMax(ELEVATOR_FOLLOWER_ID, MotorType.kBrushless);
  private final RelativeEncoder encoder = leader.getEncoder();

  private final ProfiledPIDController pid = new ProfiledPIDController(
      40.0, 0.0, 1.0, new TrapezoidProfile.Constraints(1.0, 3.0));

  private boolean enabled = false;
  private double goalM = 0.0;

  public ElevatorIOSparkMax() {
    double metersPerMotorRot = 2 * Math.PI * ELEVATOR_DRUM_RADIUS_M / ELEVATOR_GEARING;

    SparkMaxConfig config = new SparkMaxConfig();
    config.idleMode(IdleMode.kBrake).smartCurrentLimit(40);
    config.encoder
        .positionConversionFactor(metersPerMotorRot)
        .velocityConversionFactor(metersPerMotorRot / 60.0);
    leader.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    SparkMaxConfig followerConfig = new SparkMaxConfig();
    followerConfig.idleMode(IdleMode.kBrake).smartCurrentLimit(40).follow(leader, true);
    follower.configure(followerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    encoder.setPosition(0.0); 
  }

  @Override
  public void updateInputs(ElevatorInputs inputs) {
    if (enabled) {
      leader.setVoltage(MathUtil.clamp(pid.calculate(encoder.getPosition(), goalM), -12, 12));
    }

    inputs.extMeters = encoder.getPosition();
    inputs.velocityMps = encoder.getVelocity();
    inputs.appliedVolts = leader.getAppliedOutput() * leader.getBusVoltage();
    inputs.currentAmps = leader.getOutputCurrent();
  }

  @Override
  public void applyOutput(double volts) {
    enabled = false;
    leader.setVoltage(MathUtil.clamp(volts, -12, 12));
  }

  @Override
  public void setExtension(double meters) {
    if (!enabled) {
      pid.reset(encoder.getPosition(), encoder.getVelocity());
      enabled = true;
    }
    goalM = MathUtil.clamp(meters, ELEVATOR_MIN_M, ELEVATOR_MAX_M);
  }

  @Override
  public void holdPosition() {
    if (!enabled) {
      setExtension(encoder.getPosition());
    }
  }
}
