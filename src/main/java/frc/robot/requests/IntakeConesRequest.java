package frc.robot.requests;

import com.stzteam.features.marsprocessor.CreateCommand;
import com.stzteam.features.marsprocessor.RequestFactory;
import com.stzteam.mars.diagnostics.ActionStatus;
import com.stzteam.mars.diagnostics.ModuleColorCode;
import com.stzteam.mars.diagnostics.StatusColorCode.Severity;
import com.stzteam.mars.requests.Request;
import edu.wpi.first.wpilibj.util.Color;
import frc.robot.mechanisms.arm.ArmIO;
import frc.robot.mechanisms.arm.ArmIO.ArmInputs;

@RequestFactory
public interface IntakeConesRequest extends Request<ArmInputs, ArmIO> {

  public static final ModuleColorCode IDLE =
      ModuleColorCode.solid("IDLE", Severity.OK, Color.kDarkGreen, "Arm idle");
  public static final ModuleColorCode MOVING_TO_TARGET =
      ModuleColorCode.solid("MOVING_TO_TARGET", Severity.OK, Color.kDarkOrange, "Moving for cones");
  public static final ModuleColorCode IS_A_TARGET =
      ModuleColorCode.solid("IS_A_TARGET", Severity.OK, Color.kCyan, "Target reached");

  @CreateCommand(name = "Cones")
  public static class Cones implements IntakeConesRequest {
    private double current = 0.0;
    private double angleLimit = 0.0;

    public Cones withCurrent(double current) {
      this.current = current;
      return this;
    }

    public Cones angleLimits(double angleLimit) {
      this.angleLimit = angleLimit;
      return this;
    }

    @Override
    public ActionStatus apply(ArmInputs data, ArmIO actor) {
      // Check exact field/method names in your ArmInputs and ArmIO
      if (data.CurrentAngle < angleLimit) {
        actor.setCurrent(current);
        return ActionStatus.of(MOVING_TO_TARGET, "Moving to cone limit"); //Here you can put DONE,C ONTINUE ETC IF NEEDED BUT IT'S BETTER USE THE MODUKLES
      } else {
        actor.stop();
        return ActionStatus.of(IS_A_TARGET, "Reached cone limit");
      }
    }
  }
}