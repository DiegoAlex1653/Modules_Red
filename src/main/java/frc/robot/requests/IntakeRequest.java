package frc.robot.requests;

import static frc.robot.mechanismsConstants.IntakeConstants.*;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.mechanisms.arm.Arm;
import frc.robot.mechanisms.claw.Claw;
import frc.robot.mechanisms.elevator.Elevator;

public final class IntakeRequest {

  private IntakeRequest() {}

  public static Command grabCube(Arm arm, Elevator elevator, Claw claw) {
    return Commands.sequence(
        Commands.parallel(claw.openClaw(), elevator.elevatorTo(STOW_ELEVATOR_M)),
        arm.armToAngle(FLOOR_ARM_DEG),
        elevator.elevatorTo(FLOOR_ELEVATOR_M),
        claw.gripCube().withTimeout(GRIP_TIMEOUT_S),
        elevator.elevatorTo(STOW_ELEVATOR_M),
        arm.armToAngle(STOW_ARM_DEG)
    );
  }
}
