package frc.robot.requests;

import static frc.robot.mechanismsConstants.IntakeConstants.*;

import com.stzteam.features.marsprocessor.CreateCommand;
import com.stzteam.features.marsprocessor.RequestFactory;
import com.stzteam.mars.diagnostics.ActionStatus;
import com.stzteam.mars.diagnostics.ModuleColorCode;
import com.stzteam.mars.diagnostics.StatusColorCode.Severity;
import com.stzteam.mars.requests.Request;

import edu.wpi.first.wpilibj.util.Color;
import frc.robot.mechanisms.claw.ClawIO;
import frc.robot.mechanisms.claw.ClawIO.ClawInputs;

@RequestFactory
public interface ClawRequest extends Request<ClawInputs, ClawIO> {

  ModuleColorCode HAS_PIECE = ModuleColorCode.solid("HAS_PIECE", Severity.OK, Color.kForestGreen, "Cubo agarrado.");
  ModuleColorCode EMPTY     = ModuleColorCode.solid("EMPTY", Severity.OK, Color.kGray, "Garra vacía.");
  ModuleColorCode OPENING   = ModuleColorCode.solid("OPENING", Severity.WARNING, Color.kYellow, "Abriendo garra.");
  ModuleColorCode OPENED    = ModuleColorCode.solid("OPENED", Severity.OK, Color.kWhite, "Garra abierta.");
  ModuleColorCode GRIPPING  = ModuleColorCode.solid("GRIPPING", Severity.WARNING, Color.kOrange, "Cerrando garra.");
  ModuleColorCode NO_PIECE  = ModuleColorCode.solid("NO_PIECE", Severity.ERROR, Color.kRed, "No había cubo.");

  static boolean hasCube(ClawInputs data) {
    boolean inRange = data.angleDeg > CLAW_CUBE_MIN_DEG && data.angleDeg < CLAW_CUBE_MAX_DEG;
    boolean stopped = Math.abs(data.velocityDegPerSec) < CLAW_STOPPED_DEG_PER_SEC;
    return inRange && stopped;
  }

  class Hold implements ClawRequest {
    @Override
    public ActionStatus apply(ClawInputs data, ClawIO actor) {
      if (hasCube(data)) {
        actor.applyOutput(CLAW_HOLD_VOLTS);
        return ActionStatus.of(HAS_PIECE);
      }
      actor.stop();
      return ActionStatus.of(EMPTY);
    }
  }

  @CreateCommand(name = "openClaw")
  class Open implements ClawRequest {
    @Override
    public ActionStatus apply(ClawInputs data, ClawIO actor) {
      actor.setAngle(CLAW_OPEN_DEG);
      if (Math.abs(data.angleDeg - CLAW_OPEN_DEG) < CLAW_TOLERANCE_DEG) {
        return ActionStatus.of(OPENED);
      }
      return ActionStatus.of(OPENING);
    }
  }

  @CreateCommand(name = "gripCube")
  class GripCube implements ClawRequest {
    @Override
    public ActionStatus apply(ClawInputs data, ClawIO actor) {
      if (hasCube(data)) {
        actor.applyOutput(CLAW_HOLD_VOLTS);   
        return ActionStatus.of(HAS_PIECE);
      }
      if (data.angleDeg <= CLAW_CUBE_MIN_DEG) {
        actor.stop();                        
        return ActionStatus.of(NO_PIECE);
      }
      actor.applyOutput(CLAW_CLOSE_VOLTS);    
      return ActionStatus.of(GRIPPING);
    }
  }
}
