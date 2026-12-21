package frc.robot.mechanisms.elevator;

import com.stzteam.forgemini.io.NetworkIO;
import com.stzteam.mars.models.SubsystemBuilder;
import com.stzteam.mars.models.Telemetry;
import com.stzteam.mars.models.singlemodule.ModularSubsystem;
import edu.wpi.first.wpilibj2.command.Command;
import java.util.function.Supplier;
import frc.robot.configuration.KeyManager;
import frc.robot.mechanisms.elevator.ElevatorIO.ElevatorInputs;
import frc.robot.requests.ElevatorCommands;
import frc.robot.requests.ElevatorRequest;
import frc.robot.requests.ElevatorRequestFactory;

public class Elevator extends ModularSubsystem<ElevatorInputs, ElevatorIO> implements ElevatorCommands {

  public Elevator(ElevatorIO io) {
    super(
        SubsystemBuilder.<ElevatorInputs, ElevatorIO>setup()
            .key(KeyManager.ELEVATOR_KEY)
            .hardware(io, new ElevatorInputs())
            .request(ElevatorRequestFactory.hold())
            .telemetry(new ElevatorTelemetry()));
  }

  @Override
  public Command setControl(Supplier<ElevatorRequest> request) {
    return runRequestUntilDone(request);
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