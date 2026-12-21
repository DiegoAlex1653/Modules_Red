package frc.tests;

import com.stzteam.mars.test.MARSTest;
import com.stzteam.mars.test.TestRoutine;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.mechanisms.arm.Arm;
import frc.robot.requests.IntakeConesRequest;

@MARSTest(name = "ArmConesTest")
public class IntakeConesTest extends TestRoutine {
  private final Arm arm;
  private final double testCurrent = 6.0;
  private final double testAngleLimit = 45.0;
  private final double maxSafeAngle = 50.0;
  private final double allowedError = 5.0;

  public IntakeConesTest(Arm arm) {
    this.arm = arm;
  }

  @Override
  public Command getRoutineCommand() {
    return Commands.sequence(
        run(() ->
            arm.setControl(
                new IntakeConesRequest.Cones()
                    .withCurrent(testCurrent)
                    .angleLimits(testAngleLimit))),
        waitFor(() -> arm.getState().CurrentAngle >= testAngleLimit, 2.0),
        assertLessThan(
            arm.getState().CurrentAngle,
            maxSafeAngle,
            "Arm stayed within safe angle limit without over-travel"),
        assertTrue(
            calculateError(testAngleLimit, arm.getState().CurrentAngle) < allowedError,
            "Arm stopped close to target cone angle limit")
    );
  }
} 
