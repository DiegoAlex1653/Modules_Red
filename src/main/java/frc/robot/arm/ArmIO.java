package frc.robot.arm;

import com.stzteam.features.unitprocessor.Unit;
import com.stzteam.mars.models.singlemodule.Data;
import com.stzteam.mars.models.singlemodule.IO;

public interface ArmIO extends IO<ArmIO.ArmInputs> {

  public static class ArmInputs extends Data<ArmInputs> {

    @Unit(value = "Degrees", group = "Arm")
    public double angleDeg = 0;

    @Unit(value = "Volts", group = "Arm")
    public double appliedVolts = 0;

    @Unit(value = "DegreesPerSecond", group = "Arm")
    public double velocityDegPerSec = 0;

    @Unit(value = "Degrees", group = "Arm")
    public double targetAngle = 0;

    @Unit(value = "Degrees", group = "Arm")
    public double scoreAngle = 0;

    @Unit(value = "Degrees", group = "Arm")
    public double inicialAngle = 0;

  }

  public void applyOutput(@Unit(value = "Volts", group = "Arm") double volts);

  public void setPositionVoltage(double voltage);

public void setTargetAngle(double targetAngle);

// AÑADIR? public void resetPositionVoltage(double voltage);

    // TODO -> add the specific hardware methods for this IO here
    // (e.g., setPosition, resetPosition, stopAll...). The wizard only generates
    // the minimum contract (inputs + applyOutput).
}
