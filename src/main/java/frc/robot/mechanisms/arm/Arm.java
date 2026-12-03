package frc.robot.mechanisms.arm;

import com.stzteam.forgemini.io.NetworkIO;
import com.stzteam.mars.diagnostics.ModuleColorCode;
import com.stzteam.mars.diagnostics.StatusColorCode.Severity;
import com.stzteam.mars.models.SubsystemBuilder;
import com.stzteam.mars.models.Telemetry;
import com.stzteam.mars.models.singlemodule.ModularSubsystem;
import edu.wpi.first.wpilibj.util.Color;
import edu.wpi.first.wpilibj2.command.Command;
import java.util.function.Supplier;
import frc.robot.configuration.KeyManager;
import frc.robot.mechanisms.arm.ArmIO.ArmInputs;
import frc.robot.requests.ArmCommands;
import frc.robot.requests.ArmRequest;
import frc.robot.requests.ArmRequestFactory;

public class Arm extends ModularSubsystem<ArmInputs, ArmIO> implements ArmCommands {

  public static final ModuleColorCode ON_TARGET =
      ModuleColorCode.solid("ON_TARGET", Severity.OK, Color.kDarkGreen, "");

  public Arm(ArmIO io) {

    super(
        SubsystemBuilder.<ArmInputs, ArmIO>setup()
            .key(KeyManager.ARM_KEY)
            .hardware(io, new ArmInputs())
            .request(ArmRequestFactory.idle())
            .telemetry(new ArmTelemetry()));

    this.setDefaultCommand(stop());
  }

  /** Used by the generated ArmCommands (stop, setVoltage, goToAngle). */
  @Override
  public Command setControl(Supplier<ArmRequest> request) {
    return runRequest(request);
  }
    
  @Override
  public void absolutePeriodic(ArmInputs inputs) {}

  public static class ArmTelemetry extends Telemetry<ArmInputs> {

    @Override
    public void telemeterize(ArmInputs data) {
      NetworkIO.set(KeyManager.ARM_KEY, "Timestamp", data.timestamp);
      NetworkIO.set(KeyManager.ARM_KEY, "Angle Deg", data.angleDeg);
      NetworkIO.set(KeyManager.ARM_KEY, "Applied Volts", data.appliedVolts);
      NetworkIO.set(KeyManager.ARM_KEY, "Velocity Deg Per Sec", data.velocityDegPerSec);
    }
  }

  @Override
  public void simulationPeriodic() {}
}
