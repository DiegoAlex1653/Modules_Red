package frc.robot.mechanisms.claw;

import com.stzteam.forgemini.io.NetworkIO;
import com.stzteam.mars.diagnostics.ModuleColorCode;
import com.stzteam.mars.diagnostics.StatusColorCode.Severity;
import com.stzteam.mars.models.SubsystemBuilder;
import com.stzteam.mars.models.Telemetry;
import com.stzteam.mars.models.singlemodule.ModularSubsystem;
import edu.wpi.first.wpilibj.util.Color;
import frc.robot.configuration.KeyManager;
import frc.robot.mechanisms.claw.ClawIO.ClawInputs;

public class Claw extends ModularSubsystem<ClawInputs, ClawIO> {

  public static final ModuleColorCode HAS_PIECE =
      ModuleColorCode.solid("HAS_PIECE", Severity.OK, Color.kForestGreen, "");
  public static final ModuleColorCode EMPTY =
      ModuleColorCode.solid("EMPTY", Severity.OK, Color.kGray, "");

  public Claw(ClawIO io) {

    super(
        SubsystemBuilder.<ClawInputs, ClawIO>setup()
            .key(KeyManager.CLAW_KEY)
            .hardware(io, new ClawInputs())
            // TODO -> ClawRequestFactory is generated with JavaPoet when building the project.
            // Replace this null with ClawRequestFactory.idle() once it exists.
            .request(null)
            .telemetry(new ClawTelemetry()));

    this.setDefaultCommand(runRequest(() -> null));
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
