package frc.robot.mechanisms.claw;

import static frc.robot.mechanismsConstants.IntakeConstants.*;

import com.revrobotics.PersistMode;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.PIDController;


public class ClawIOSparkMax implements ClawIO {

  private final SparkMax motor = new SparkMax(CLAW_ID, MotorType.kBrushless);
  private final RelativeEncoder encoder = motor.getEncoder();
  private final PIDController pid = new PIDController(0.15, 0.0, 0.0);

  private boolean usingAngle = false;
  private double goalDeg = 0.0;

  public ClawIOSparkMax() {
    SparkMaxConfig config = new SparkMaxConfig();
   
    config.idleMode(IdleMode.kBrake).smartCurrentLimit(CLAW_CURRENT_LIMIT_A);
    config.encoder
        .positionConversionFactor(360.0 / CLAW_GEARING)         
        .velocityConversionFactor(360.0 / CLAW_GEARING / 60.0);  
    motor.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    encoder.setPosition(0.0); 
  }

  @Override
  public void updateInputs(ClawInputs inputs) {
    if (usingAngle) {
      motor.setVoltage(MathUtil.clamp(pid.calculate(encoder.getPosition(), goalDeg), -12, 12));
    }

    inputs.angleDeg = encoder.getPosition();
    inputs.velocityDegPerSec = encoder.getVelocity();
    inputs.appliedVolts = motor.getAppliedOutput() * motor.getBusVoltage();
    inputs.positionRot = encoder.getPosition() / 360.0;
    inputs.currentAmps = motor.getOutputCurrent();
  }

  @Override
  public void applyOutput(double volts) {
    usingAngle = false;
    motor.setVoltage(MathUtil.clamp(volts, -12, 12));
  }

  @Override
  public void setAngle(double angleDeg) {
    goalDeg = MathUtil.clamp(angleDeg, CLAW_MIN_DEG, CLAW_MAX_DEG);
    usingAngle = true;
  }

  @Override
  public void stop() {
    usingAngle = false;
    motor.stopMotor();
  }
}
