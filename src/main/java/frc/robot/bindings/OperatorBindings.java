package frc.robot.bindings;

import com.stzteam.mars.models.containers.Binding;
import com.stzteam.mars.operator.ControllerOI;

import frc.robot.mechanisms.arm.Arm;
import frc.robot.mechanisms.claw.Claw;
import frc.robot.mechanisms.elevator.Elevator;
import frc.robot.requests.IntakeRequest;

public class OperatorBindings implements Binding {

  private final ControllerOI oi;
  private final Arm arm;
  private final Elevator elevator;
  private final Claw claw;

  private OperatorBindings(ControllerOI oi, Arm arm, Elevator elevator, Claw claw) {
    this.oi = oi;
    this.arm = arm;
    this.elevator = elevator;
    this.claw = claw;
  }

  public static OperatorBindings create(ControllerOI oi, Arm arm, Elevator elevator, Claw claw) {
    return new OperatorBindings(oi, arm, elevator, claw);
  }

  @Override
  public void bind() {
    
    oi.getActionButtons().bottom().onTrue(IntakeRequest.grabCube(arm, elevator, claw));
  }
}
