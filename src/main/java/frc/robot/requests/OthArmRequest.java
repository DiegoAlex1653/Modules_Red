package frc.robot.requests;

import com.stzteam.forgemini.io.NetworkIO;
import com.stzteam.mars.diagnostics.ActionStatus;
import com.stzteam.mars.diagnostics.ModuleColorCode;
import com.stzteam.mars.diagnostics.StatusColorCode.Severity;
import com.stzteam.mars.models.singlemodule.ModularSubsystem;
import com.stzteam.mars.diagnostics.GlobalColorCode;
import edu.wpi.first.wpilibj.util.Color;
import frc.robot.arm.ArmConstants;
import frc.robot.arm.IntakeIO;
import frc.robot.arm.IntakeIO.IntakeInputs;

import frc.robot.requests.OthArmRequest.MoveIntake.SetRollers;

import edu.wpi.first.math.MathUtil;


//Base del brazo request
@RequestFactory
public interface OthArmRequest extends Request<IntakeIO.ArmInputs,IntakeIO> {

  public static final ModuleColorCode ON_TARGET =
      ModuleColorCode.solid("ON_TARGET", Severity.OK, Color.kDarkGreen, "Arm at final position"); 

   public static final ModuleColorCode IDLE =
      ModuleColorCode.solid("IDLE", Severity.OK, Color.kGreen, "");

    public static final ModuleColorCode MOVING =
    ModuleColorCode.solid("MOVING", Severity.OK, Color.kGray, "");

//CAMBIE algunas variables del IntakeIO, y agregue en constants

@CreateCommand(name = "stopArm")
public static class StopArm implements OthArmRequest {
    @Override
    public ActionStatus apply(ArmInputs data, IntakeIO actor) {
        actor.stopAll();
        return ActionStatus.of(STOP, "Arm is idle");
    }
}


//Brazo ángulo reposo (viaje robot)
@CreateCommand(name = "RestIntake")
  public static class RestIntake implements OthArmRequest {

    @Override
public ActionStatus apply( ArmInputs data, IntakeIO actor) {
    actor.setAngulatorPosition(ArmConstants.REST_ANGLE_DEG);  

    boolean atRest = MathUtil.isNear( //si el brazo ya está cerca del ángulo de reposo
        ArmConstants.REST_ANGLE_DEG, data.angulatorPosition, ArmConstants.TOLERANCE_DEG);


    return ActionStatus.of(MOVING, "Resting/Travel");
//brazo en reposo mientras se mueve el robot
}
      }


@CreateCommand(name = "MoveIntake")
public static class MoveIntake implements OthArmRequest {

    private double volts;

    public MoveIntake withVoltage (double volts){
        this.volts = volts;
        return this;
//necesario poner un valor al voltaje?

 }
 
 @Override
 /**
 * @param data
 * @param actor
 * @return
 */
public ActionStatus apply( ArmInputs data, IntakeIO actor) {
    if (volts != 0.0) {
        actor.setAngulatorVoltage(volts);
        return ActionStatus.of(MANUAL, "Arm manual volts");
    }

    actor.setAngulatorPosition(ArmConstants.GRAB_ANGLE_DEG);

    boolean atGrab = MathUtil.isNear(
        ArmConstants.GRAB_ANGLE_DEG, data.angulatorPosition, ArmConstants.TOLERANCE_DEG);

    return atGrab
        ? ActionStatus.of(ON_TARGET, "Ready to grab")
        : ActionStatus.of(MOVING, "Going to grab angle");
}

    @CreateCommand(name = "setRollers")
    public static class SetRollers implements OthArmRequest {

        private double volts = 0.0;

        public SetRollers withVoltage(double volts) {
            this.volts = volts;
            return this;
        }

        @Override
        public ActionStatus apply(ArmInputs data, IntakeIO actor) {
            if (volts != 0.0) {
                actor.setRollersVoltage(volts);
                return ActionStatus.of(ROLLING, "Rollers running");
            }
            actor.stopRollers();
            return ActionStatus.of(STOP, "Rollers idle");

 }
 }
}
