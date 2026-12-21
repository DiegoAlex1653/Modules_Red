package frc.robot.mechanisms.elevator;

import java.util.function.Supplier;


import com.stzteam.forgemini.io.NetworkIO;
import com.stzteam.mars.models.SubsystemBuilder;
import com.stzteam.mars.models.Telemetry;
import com.stzteam.mars.models.singlemodule.ModularSubsystem;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.configuration.KeyManager;
import frc.robot.mechanisms.elevator.ElevatorIO.ElevatorInputs;
import frc.robot.requests.ElevatorCommands;        
import frc.robot.requests.ElevatorRequest;

public class Elevator extends ModularSubsystem<ElevatorInputs, ElevatorIO> implements ElevatorCommands {

  public Elevator(ElevatorIO io) {
    super(
        SubsystemBuilder.<ElevatorInputs, ElevatorIO>setup()
            .key(KeyManager.ELEVATOR_KEY)
            .hardware(io, new ElevatorInputs())
            .request(new ElevatorRequest.Hold())   
            .telemetry(new ElevatorTelemetry()));
  }

  public Command elevatorTo(double meters) {
    return runRequestUntilDone(() -> new ElevatorRequest.Position().withMeters(meters));
  }
   @Override                                                      
  public Command setControl(Supplier<ElevatorRequest> request) {  
    return runRequest(request);                                   
  }   

  @Override
  public void absolutePeriodic(ElevatorInputs inputs) {}

  public static class ElevatorTelemetry extends Telemetry<ElevatorInputs> {
    @Override
    public void telemeterize(ElevatorInputs data) {
      NetworkIO.set(KeyManager.ELEVATOR_KEY, "Ext Meters", data.extMeters);
      NetworkIO.set(KeyManager.ELEVATOR_KEY, "Applied Volts", data.appliedVolts);
    }
  }

  @Override
  public void simulationPeriodic() {}
}
