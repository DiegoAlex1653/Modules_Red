package frc.robot.mechanisms.elevator;

import com.stzteam.features.unitprocessor.Unit;
import com.stzteam.mars.models.singlemodule.Data;
import com.stzteam.mars.models.singlemodule.IO;

public interface ElevatorIO extends IO<ElevatorIO.ElevatorInputs> {

  public static class ElevatorInputs extends Data<ElevatorInputs> {

    @Unit(value = "Meters", group = "Elevator")
    public double extMeters = 0;

    @Unit(value = "MetersPerSecond", group = "Elevator")
    public double velocityMps = 0;

    @Unit(value = "Volts", group = "Elevator")
    public double appliedVolts = 0;

    @Unit(value = "Amps", group = "Elevator")
    public double currentAmps = 0;

  }

  public void applyOutput(@Unit(value = "Volts", group = "Elevator") double volts);

    // TODO -> add the specific hardware methods for this IO here
    // (e.g., setPosition, resetPosition, stopAll...). The wizard only generates
    // the minimum contract (inputs + applyOutput).
}
