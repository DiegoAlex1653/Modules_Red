package frc.robot.actuators;

//import edu.wpi.first.wpilibj.drive.RobotDriveBase.MotorType;
import edu.wpi.first.wpilibj.Timer;
import frc.robot.mechanisms.arm.ArmIO;

import com.revrobotics.PersistMode;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;

public class ArmIONeo implements ArmIO {
  private final SparkMax m_leader   = new SparkMax(1, MotorType.kBrushless);
  private final SparkMax m_follower = new SparkMax(2, MotorType.kBrushless);
  private final RelativeEncoder m_encoder = m_leader.getEncoder();

  /** Motor rotations per arm rotation. TODO: set to the real gearbox reduction. */
  private static final double GEAR_RATIO = 1.0;

  public ArmIONeo() {
    SparkMaxConfig leaderConfig = new SparkMaxConfig();
    leaderConfig.smartCurrentLimit(40);

    SparkMaxConfig followerConfig = new SparkMaxConfig();
    followerConfig.smartCurrentLimit(40);
    followerConfig.follow(m_leader, true);

    m_leader.configure(leaderConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    m_follower.configure(followerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  @Override
  public void updateInputs(ArmInputs inputs) {
    inputs.timestamp = Timer.getFPGATimestamp();
    // Encoder reports motor rotations / RPM; convert to arm degrees.
    inputs.angleDeg = m_encoder.getPosition() / GEAR_RATIO * 360.0;
    inputs.velocityDegPerSec = m_encoder.getVelocity() / GEAR_RATIO * 360.0 / 60.0;
    inputs.appliedVolts = m_leader.getAppliedOutput() * m_leader.getBusVoltage();
  }

  @Override
  public void applyOutput(double volts) {
    m_leader.setVoltage(volts);
  }

}
