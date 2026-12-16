package frc.robot.elevator;

import com.stzteam.features.marsprocessor.Fallback;
import com.stzteam.features.unitprocessor.Unit;
import com.stzteam.mars.models.singlemodule.Data;
import com.stzteam.mars.models.singlemodule.IO;

@Fallback 
public interface ElevatorIO extends IO<ElevatorIO.ElevatorInputs> {

  public static class ElevatorInputs extends Data<ElevatorInputs> {

    @Unit(value = "Meters", group = "Elevator")
    public double extMeters = 0;

    @Unit(value = "MetersPerSecond", group = "Elevator")
    public double velocityMps = 0;

    @Unit(value = "Volts", group = "Elevator")
    public double appliedVolts = 0;
  }

  public void setExtension(@Unit(value = "Meters", group = "Elevator") double meters); 
  public void holdPosition(); 
}