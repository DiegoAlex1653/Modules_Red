package frc.robot;

import com.stzteam.mars.models.containers.IRobotContainer;
import com.stzteam.mars.test.TestRoutine;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.mechanisms.arm.Arm;
import frc.robot.bindings.OperatorBindings;
import frc.robot.mechanisms.claw.Claw;
import frc.robot.configuration.Manifest;
import frc.robot.mechanisms.elevator.Elevator;
import frc.tests.EmptyTest;

public class RobotContainer implements IRobotContainer {

  private final Arm arm = Manifest.buildArm();
  private final Elevator elevator = Manifest.buildElevator();
  private final Claw claw = Manifest.buildClaw();

  public RobotContainer() {
    OperatorBindings.create(Manifest.buildOperator(), arm, elevator, claw).bind();
  }

  @Override
  public void updateNodes() {}

  @Override
  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }

  @Override
  public TestRoutine getTestRoutine() {
    return new EmptyTest();
  }
}
