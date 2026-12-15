package frc.robot.requests;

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

  public static final ModuleColorCode IDLE =
      ModuleColorCode.solid("IDLE", Severity.OK, Color.kLightPink, "Claw en reposo");
    
      public static final ModuleColorCode GRABBING  =
        ModuleColorCode.solid("GRABBING", Severity.WARNING, Color.kYellow, "Claw agarrando");

        public static final ModuleColorCode HAS_PIECE =
        ModuleColorCode.solid("HAS_PIECE", Severity.OK, Color.kGreen, "Claw tiene pieza");

        public static final ModuleColorCode RELEASING =
        ModuleColorCode.solid("RELEASING", Severity.WARNING, Color.kRed, "Claw soltando");

        public static final ModuleColorCode ERROR =
        ModuleColorCode.solid("ERROR", Severity.ERROR, Color.kRed, "ERROR AL AGARRAR PIEZA");
        
    

@CreateCommand(name = "stop")                  
public static class Idle implements ClawRequest {

  @Override
  public ActionStatus apply(ClawInputs inputs, ClawIO io) {
    io.applyOutput(0);
    return ActionStatus.of(IDLE);

  }
}
@CreateCommand(name = "grab")
public static class Grab implements ClawRequest {

  @Override
  public ActionStatus apply(ClawInputs inputs, ClawIO io) {
    io.applyOutput(-1);
    return ActionStatus.of(GRABBING);
  }
}
@CreateCommand(name = "holdPiece")
public static class HoldPiece implements ClawRequest {

  @Override
  public ActionStatus apply(ClawInputs inputs, ClawIO io) {
    io.applyOutput(-1.5);           
    return ActionStatus.of(HAS_PIECE);    
  }
}

@CreateCommand(name = "release")
public static class Release implements ClawRequest {
  
  @Override
  public ActionStatus apply(ClawInputs inputs, ClawIO io) {
    io.applyOutput(1);
    return ActionStatus.of(RELEASING);
  }

}


  
 

}









