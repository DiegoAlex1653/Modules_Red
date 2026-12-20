package frc.robot.actuators;

import frc.robot.mechanisms.elevator.ElevatorIO;

import com.revrobotics.PersistMode;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;


public class ElevatorIONeo implements ElevatorIO {
  private static final int CAN_ID = 3;
  private static final int CURRENT_LIMIT_AMPS = 40;
  // Set to true if positive voltage retracts instead of extending.
  private static final boolean INVERTED = false;

  private static final double METERS_PER_MOTOR_ROTATION = 1.0;

  private final SparkMax m_motor = new SparkMax(CAN_ID, MotorType.kBrushless);
  private final RelativeEncoder m_encoder = m_motor.getEncoder();

  public ElevatorIONeo() {
    SparkMaxConfig config = new SparkMaxConfig();
    config
        .smartCurrentLimit(CURRENT_LIMIT_AMPS)
        .idleMode(IdleMode.kBrake)
        .inverted(INVERTED);
    config.encoder
        .positionConversionFactor(METERS_PER_MOTOR_ROTATION)
        .velocityConversionFactor(METERS_PER_MOTOR_ROTATION / 60.0);

    m_motor.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    m_encoder.setPosition(0.0);
  }

  @Override
  public void updateInputs(ElevatorInputs inputs) {
    inputs.extMeters    = m_encoder.getPosition();
    inputs.velocityMps  = m_encoder.getVelocity();
    inputs.appliedVolts = m_motor.getAppliedOutput() * m_motor.getBusVoltage();
    inputs.currentAmps  = m_motor.getOutputCurrent();
  }

  @Override
  public void applyOutput(double volts) {
    m_motor.setVoltage(volts);
  }

}
