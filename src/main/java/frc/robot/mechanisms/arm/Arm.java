package frc.robot.mechanisms.arm;

import com.stzteam.forgemini.io.NetworkIO;
import com.stzteam.mars.models.SubsystemBuilder;
import com.stzteam.mars.models.Telemetry;
import com.stzteam.mars.models.singlemodule.ModularSubsystem;
import edu.wpi.first.wpilibj2.command.Command;
import java.util.function.Supplier;
import frc.robot.configuration.KeyManager;
import frc.robot.mechanisms.arm.ArmIO.ArmInputs;
import frc.robot.requests.ArmCommands;
import frc.robot.requests.ArmRequest;
import frc.robot.requests.ArmRequestFactory;

public class Arm extends ModularSubsystem<ArmInputs, ArmIO> implements ArmCommands {

  public Arm(ArmIO io) {
    super(
        SubsystemBuilder.<ArmInputs, ArmIO>setup()
            .key(KeyManager.ARM_KEY)
            .hardware(io, new ArmInputs())
            .request(ArmRequestFactory.hold())
            .telemetry(new ArmTelemetry()));
  }

  @Override
  public Command setControl(Supplier<ArmRequest> request) {
    return runRequest(request);
  }

  @Override
  public Command armToAngle(double angleDeg) {
    return runRequestUntilDone(() -> new ArmRequest.Position().withAngle(angleDeg));
  }

  @Override
  public void absolutePeriodic(ArmInputs inputs) {}

  public static class ArmTelemetry extends Telemetry<ArmInputs> {
    @Override
    public void telemeterize(ArmInputs data) {
      NetworkIO.set(KeyManager.ARM_KEY, "Angle Deg", data.angleDeg);
      NetworkIO.set(KeyManager.ARM_KEY, "Applied Volts", data.appliedVolts);
    }
  }

  @Override
  public void simulationPeriodic() {}
}
