package frc.robot.mechanisms.claw;

import java.util.function.Supplier;

import com.stzteam.forgemini.io.NetworkIO;
import com.stzteam.mars.diagnostics.ModuleColorCode;
import com.stzteam.mars.diagnostics.StatusColorCode.Severity;
import com.stzteam.mars.models.SubsystemBuilder;
import com.stzteam.mars.models.Telemetry;
import com.stzteam.mars.models.singlemodule.ModularSubsystem;
import edu.wpi.first.wpilibj.util.Color;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.configuration.KeyManager;
import frc.robot.mechanisms.claw.ClawIO.ClawInputs;
import frc.robot.requests.ClawCommands;
import frc.robot.requests.ClawRequest;
import frc.robot.requests.ClawRequestFactory;

public class Claw extends ModularSubsystem<ClawInputs, ClawIO> implements ClawCommands {

  public static final ModuleColorCode HAS_PIECE =
      ModuleColorCode.solid("HAS_PIECE", Severity.OK, Color.kForestGreen, "");
  public static final ModuleColorCode EMPTY =
      ModuleColorCode.solid("EMPTY", Severity.OK, Color.kGray, "");

  public Claw(ClawIO io) {

    super(
        SubsystemBuilder.<ClawInputs, ClawIO>setup()
            .key(KeyManager.CLAW_KEY)
            .hardware(io, new ClawInputs())
            .request(ClawRequestFactory.idle())
            .telemetry(new ClawTelemetry()));

    this.setDefaultCommand(Stop());
  }

  @Override
  public Command setControl(Supplier<ClawRequest> request) {
    return runRequest(request);
  }

  @Override
  public void absolutePeriodic(ClawInputs inputs) {}

  public static class ClawTelemetry extends Telemetry<ClawInputs> {

    @Override
    public void telemeterize(ClawInputs data) {
      NetworkIO.set(KeyManager.CLAW_KEY, "Timestamp", data.timestamp);
      NetworkIO.set(KeyManager.CLAW_KEY, "Applied Volts", data.appliedVolts);
    }
  }

  @Override
  public void simulationPeriodic() {}
}