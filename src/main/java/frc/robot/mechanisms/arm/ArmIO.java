package frc.robot.mechanisms.arm;

import com.stzteam.features.marsprocessor.Fallback;
import com.stzteam.features.unitprocessor.Unit;
import com.stzteam.mars.models.singlemodule.Data;
import com.stzteam.mars.models.singlemodule.IO;

@Fallback
public interface ArmIO extends IO<ArmIO.ArmInputs> {

  public static class ArmInputs extends Data<ArmInputs> {

    @Unit(value = "Degrees", group = "Arm")
    public double angleDeg = 0;

    @Unit(value = "Volts", group = "Arm")
    public double appliedVolts = 0;

    @Unit(value = "DegreesPerSecond", group = "Arm")
    public double velocityDegPerSec = 0;

    public double CurrentAngle;
  }

  public void applyOutput(@Unit(value = "Volts", group = "Arm") double volts);

  default void setAngle(@Unit(value = "Degrees", group = "Arm") double angleDeg) {
    applyOutput(0);
  }

  default void holdPosition() {
    applyOutput(0);
  }

  default void setCurrent(@Unit(value = "Amps", group = "Arm") double current) {
    applyOutput(0);
  }

  default void stop() {
    applyOutput(0);
  }
}