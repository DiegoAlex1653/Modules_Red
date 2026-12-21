package frc.robot.actuators;

import frc.robot.mechanisms.claw.ClawIO;

import com.revrobotics.PersistMode;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;

public class ClawIONeo implements ClawIO {
  private static final int CAN_ID = 5;
  private static final int CURRENT_LIMIT_AMPS = 40;
  // Motor rotations per roller rotation (belt/pulley reduction). 1.0 = report motor rotations.
  private static final double GEAR_RATIO = 1.0;

  private final SparkMax m_motor = new SparkMax(CAN_ID, MotorType.kBrushless);
  private final RelativeEncoder m_encoder = m_motor.getEncoder();

  public ClawIONeo() {
    SparkMaxConfig config = new SparkMaxConfig();
    config
        .smartCurrentLimit(CURRENT_LIMIT_AMPS)
        .idleMode(IdleMode.kBrake);

    m_motor.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  @Override
  public void updateInputs(ClawInputs inputs) {
    inputs.appliedVolts = m_motor.getAppliedOutput() * m_motor.getBusVoltage();
    inputs.positionRot  = m_encoder.getPosition() / GEAR_RATIO;
    inputs.currentAmps  = m_motor.getOutputCurrent();
  }

  @Override
  public void applyOutput(double volts) {
    m_motor.setVoltage(volts);
  }

}
