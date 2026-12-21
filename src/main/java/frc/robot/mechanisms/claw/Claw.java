package frc.robot.mechanisms.claw;

import com.stzteam.forgemini.io.NetworkIO;
import com.stzteam.mars.models.SubsystemBuilder;
import com.stzteam.mars.models.Telemetry;
import com.stzteam.mars.models.singlemodule.ModularSubsystem;
import edu.wpi.first.wpilibj2.command.Command;
import java.util.function.Supplier;
import frc.robot.configuration.KeyManager;
import frc.robot.mechanisms.claw.ClawIO.ClawInputs;
import frc.robot.requests.ClawCommands;
import frc.robot.requests.ClawRequest;
import frc.robot.requests.ClawRequestFactory;

public class Claw extends ModularSubsystem<ClawInputs, ClawIO> implements ClawCommands {

  public Claw(ClawIO io) {
    super(
        SubsystemBuilder.<ClawInputs, ClawIO>setup()
            .key(KeyManager.CLAW_KEY)
            .hardware(io, new ClawInputs())
            .request(ClawRequestFactory.hold())
            .telemetry(new ClawTelemetry()));
  }

  @Override
  public Command setControl(Supplier<ClawRequest> request) {
    return runRequestUntilDone(request);
  }

  public ClawInputs getState() {
    return inputs;
  }

  @Override
  public void absolutePeriodic(ClawInputs inputs) {}

  public static class ClawTelemetry extends Telemetry<ClawInputs> {
    @Override
    public void telemeterize(ClawInputs data) {
      NetworkIO.set(KeyManager.CLAW_KEY, "Angle Deg", data.angleDeg);
      NetworkIO.set(KeyManager.CLAW_KEY, "Applied Volts", data.appliedVolts);
      NetworkIO.set(KeyManager.CLAW_KEY, "Has Cube", ClawRequest.hasCube(data));
    }
  }

  @Override
  public void simulationPeriodic() {}
}