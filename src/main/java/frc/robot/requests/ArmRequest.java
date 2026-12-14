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
@RequestFactory /*Ali// All type annotations are okay, error is caused by the /build/generated */
public interface ArmRequest extends Request<ArmInputs,ArmIO> {

  public static final ModuleColorCode ON_TARGET =
    ModuleColorCode.solid("ON_TARGET", Severity.OK, Color.kDarkGreen, "");
  public static final ModuleColorCode IDLE =
    ModuleColorCode.solid("IDLE", Severity.OK, Color.kGreen, "");
  public static final ModuleColorCode MOVING =
    ModuleColorCode.solid("MOVING", Severity.OK, Color.kGray, "");

  ///////////////////////////////////////////////////
  /// 
  /// 
  @CreateCommand(name = "RestIntake")
  public static class RestIntake implements ArmRequest{
      @Override
      public ActionStatus apply(ArmInputs data, ArmIO actor) {
      actor.setTargetAngle(data.targetAngle);
      //asumimos que angulo usual: data.targetAngle es 0.0º

      /*Ali/ 
      Asumir que targetAngle SIEMPRE va a ser 0, es erroneo. Al final el targetAngle de tu brazo, va a cambiar.
      Si requieres un 0 constante, puedes escribir 0. 
      Si requieres parar el brazo haz la función (muy necesaria) de stopArm() en ArmIO
        */
      return ActionStatus.of(IDLE, "Resting/Travel");
      //brazo en reposo mientras se mueve el robot
      }
      }



@CreateCommand(name = "MoveIntake") /*ali/ Este comando quiere hacer todo, no es malo inherentemente. Pero repasa la lógica */
public static class MoveIntake implements ArmRequest {
    private double m_voltage = 0.0; /*ali/ Por default, no moveremos el brazo */

    public MoveIntake withVoltage (double voltage){
        this.m_voltage = voltage;
        return this;
      }
 
  @Override
public ActionStatus apply( ArmInputs data, ArmIO actor) {
  /*ali/ Si le pongo voltaje, se va a mover hacia algún lado. Si _no_ le pongo voltaje, va a ir a -45°
   *     
  */
    if (Math.abs(data.appliedVolts)>0.1){
        //Duda Math.abs a falta de conocer otro comando SE uso
        /*Ali/ Te propongo if(appliedVolts != 0)
         *     Así incluyes 0.1, -0.1, 0.0001, etc.
         */
        private double data.inicialAngle = 0.0;
        actor.setPositionVoltage(m_voltage);

    } else {
        data.scoreAngle = -45; //asumo angulo correcto para agarrar
                              /*ali/ No asumas el ángulo de esta manera.
                                      Si quieres un ángulo constante, escribelo como una constante en la clase*/
        actor.setTargetAngle(data.scoreAngle);
    }
    return ActionStatus.of(ON_TARGET, "Ready to score");
 }
 }
}


