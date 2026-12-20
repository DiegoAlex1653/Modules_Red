package frc.robot.mechanisms.claw;

import com.stzteam.forgemini.io.NetworkIO;
import com.stzteam.mars.models.SubsystemBuilder;
import com.stzteam.mars.models.Telemetry;
import com.stzteam.mars.models.singlemodule.ModularSubsystem;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.mechanisms.claw.ClawIO.ClawInputs;
import frc.robot.configuration.KeyManager;
import frc.robot.requests.ClawRequest;

public class Claw extends ModularSubsystem<ClawInputs, ClawIO> {

  public Claw(ClawIO io) {
    super(
        SubsystemBuilder.<ClawInputs, ClawIO>setup()
            .key(KeyManager.CLAW_KEY)
            .hardware(io, new ClawInputs())
            .request(new ClawRequest.Hold())   
            .telemetry(new ClawTelemetry()));
  }

  public Command openClaw() {
    return runRequestUntilDone(() -> new ClawRequest.Open());
  }

  public Command gripCube() {
    return runRequestUntilDone(() -> new ClawRequest.GripCube());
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
