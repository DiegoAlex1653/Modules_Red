package frc.robot.requests;

import com.stzteam.forgemini.io.NetworkIO;
import com.stzteam.mars.diagnostics.ActionStatus;
import com.stzteam.mars.diagnostics.ModuleColorCode;
import com.stzteam.mars.diagnostics.StatusColorCode.Severity;
import com.stzteam.mars.models.singlemodule.ModularSubsystem;
import com.stzteam.mars.requests.Request;
import com.stzteam.mars.diagnostics.GlobalColorCode;
import edu.wpi.first.wpilibj.util.Color;
import frc.robot.arm.ArmIO;
import frc.robot.arm.ArmIO.ArmInputs;

import edu.wpi.first.math.MathUtil;

//Base del brazo request
@RequestFactory
public interface Request extends Request<ArmInputs,ArmIO> {

  public static final ModuleColorCode ON_TARGET =
      ModuleColorCode.solid("ON_TARGET", Severity.OK, Color.kDarkGreen, "");

   public static final ModuleColorCode IDLE =
      ModuleColorCode.solid("IDLE", Severity.OK, Color.kGreen, "");

    public static final ModuleColorCode MOVING =
    ModuleColorCode.solid("MOVING", Severity.OK, Color.kGray, "");

      @CreateCommand(name = "RestIntake")
  
      public static class RestIntake implements Requests {
        @Override
public ActionStatus apply( ArmInputs data, ArmIO actor) {

actor.setTargetAngle(data.targetAngle);
//asumimos que angulo usual: data.targetAngle es 0.0º

return ActionStatus.of(IDLE, "Resting/Travel");
//brazo en reposo mientras se mueve el robot
}
      }



@CreateCommand(name = "MoveIntake")
public static class MoveIntake implements Requests {

    private double voltage;

    public MoveIntake withVoltage (double voltage){
        this.voltage = voltage;
        return this;


 }
 
 @Override
 /**
 * @param data
 * @param actor
 * @return
 */
public ActionStatus apply( ArmInputs data, ArmIO actor) {
    if (Math.abs(data.appliedVolts)>0.1){
        //Duda Math.abs a falta de conocer otro comando SE uso
        private double data.inicialAngle = 0.0;
       

        actor.setPositionVoltage(voltage);
    } else {
        data.scoreAngle = -45; //asumo angulo correcto para agarrar
        actor.setTargetAngle(data.scoreAngle);
    }
    return ActionStatus.of(ON_TARGET, "Ready to score");

 }
 }
}
      }


