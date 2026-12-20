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

  }

  public void applyOutput(double volts);
  
    // TODO -> add the specific hardware methods for this IO here
    // (e.g., setPosition, resetPosition, stopAll...). The wizard only generates
    // the minimum contract (inputs + applyOutput).
}
