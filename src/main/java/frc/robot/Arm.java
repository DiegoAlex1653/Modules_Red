package frc.robot;

import com.stzteam.forgemini.io.NetworkIO;
import com.stzteam.mars.diagnostics.ModuleColorCode;
import com.stzteam.mars.diagnostics.StatusColorCode.Severity;
import com.stzteam.mars.models.SubsystemBuilder;
import com.stzteam.mars.models.Telemetry;
import com.stzteam.mars.models.singlemodule.ModularSubsystem;
import edu.wpi.first.wpilibj.util.Color;
import frc.robot.arm.ArmIO;
import frc.robot.arm.ArmIO.ArmInputs;
import frc.robot.configuration.KeyManager;

public class Arm extends ModularSubsystem<ArmInputs, ArmIO> {

  public static final ModuleColorCode ON_TARGET =
      ModuleColorCode.solid("ON_TARGET", Severity.OK, Color.kDarkGreen, "");

  public Arm(ArmIO io) {

    super(
        SubsystemBuilder.<ArmInputs, ArmIO>setup()
            .key(null) //TODO -> KeyManager.ARM_KEY
            .hardware(io, new ArmInputs())
            // TODO -> ArmRequestFactory is generated with JavaPoet when building the project.
            // Replace this null with ArmRequestFactory.idle() once it exists.
            .request(null)
            .telemetry(new ArmTelemetry()));

    this.setDefaultCommand(runRequest(() -> null));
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

