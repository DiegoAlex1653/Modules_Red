package frc.robot.arm;

import com.stzteam.forgemini.io.NetworkIO;
import com.stzteam.mars.models.SubsystemBuilder;
import com.stzteam.mars.models.Telemetry;
import com.stzteam.mars.models.singlemodule.ModularSubsystem;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.arm.ArmIO.ArmInputs;
import frc.robot.configuration.KeyManager;
import frc.robot.requests.ArmRequest;

public class Arm extends ModularSubsystem<ArmInputs, ArmIO> {

  public Arm(ArmIO io) {
    super(
        SubsystemBuilder.<ArmInputs, ArmIO>setup()
            .key(KeyManager.ARM_KEY)
            .hardware(io, new ArmInputs())
            .request(new ArmRequest.Hold())   
            .telemetry(new ArmTelemetry()));
  }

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