package frc.robot.mechanisms.claw;

import com.stzteam.features.marsprocessor.Fallback;
import com.stzteam.features.unitprocessor.Unit;
import com.stzteam.mars.models.singlemodule.Data;
import com.stzteam.mars.models.singlemodule.IO;

@Fallback
public interface ClawIO extends IO<ClawIO.ClawInputs> {

  public static class ClawInputs extends Data<ClawInputs> {

    @Unit(value = "Volts", group = "Claw")
    public double appliedVolts = 0;

    @Unit(value = "Degrees", group = "Claw")
    public double angleDeg = 0;

    @Unit(value = "DegreesPerSecond", group = "Claw")
    public double velocityDegPerSec = 0;

    @Unit(value = "Rotations", group = "Claw")
    public double positionRot = 0;

    @Unit(value = "Amps", group = "Claw")
    public double currentAmps = 0;
  }

  public void applyOutput(@Unit(value = "Volts", group = "Claw") double volts);

  default void setAngle(@Unit(value = "Degrees", group = "Claw") double angleDeg) {
    applyOutput(0);
  }

  default void stop() {
    applyOutput(0);
  }
}