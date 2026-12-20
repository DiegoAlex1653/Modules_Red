package frc.robot.requests;

import com.stzteam.features.marsprocessor.CreateCommand;
import com.stzteam.features.marsprocessor.RequestFactory;
import com.stzteam.mars.diagnostics.ActionStatus;
import com.stzteam.mars.diagnostics.GlobalColorCode;
import com.stzteam.mars.requests.Request;

import edu.wpi.first.math.MathUtil;
import frc.robot.mechanisms.arm.Arm;
import frc.robot.mechanisms.arm.ArmIO;
import frc.robot.mechanisms.arm.ArmIO.ArmInputs;

/**
 * Requests for the arm. On build, MarsProcessor generates:
 *   - ArmRequestFactory: idle(), voltageOut(), position()
 *   (the "idle" command is named stop() because Subsystem already has idle())
 *   - a commands interface with one method per @CreateCommand
 */
@RequestFactory
public interface ArmRequest extends Request<ArmInputs, ArmIO> {

  /** Motor off. */
  @CreateCommand(name = "stop")
  public static class Idle implements ArmRequest {
    @Override
    public ActionStatus apply(ArmInputs inputs, ArmIO io) {
      io.applyOutput(0);
      return ActionStatus.ok();
    }
  }

  /** Raw voltage, for manual control and testing. */
  @CreateCommand(name = "setVoltage")
  public static class VoltageOut implements ArmRequest {
    private double volts = 0;

    public VoltageOut withVolts(double volts) {
      this.volts = volts;
      return this;
    }

    @Override
    public ActionStatus apply(ArmInputs inputs, ArmIO io) {
      io.applyOutput(MathUtil.clamp(volts, -12, 12));
      return ActionStatus.of(GlobalColorCode.WORKING);
    }
  }


  @CreateCommand(name = "goToAngle")
  public static class Position implements ArmRequest {

    private double targetDeg = 0;

    public Position withTargetDeg(double targetDeg) {
      this.targetDeg = targetDeg;
      return this;
    }

    @Override
    public ActionStatus apply(ArmInputs inputs, ArmIO io) {
      return moveToAngle(targetDeg, inputs, io);
    }
  }

  /** Intake at rest (0°), for driving around. */
  @CreateCommand(name = "restIntake")
  public static class RestIntake implements ArmRequest {
    public static final double REST_DEG = 0.0;

    @Override
    public ActionStatus apply(ArmInputs inputs, ArmIO io) {
      return moveToAngle(REST_DEG, inputs, io);
    }
  }

  /** Intake lowered to the grab/score angle (-45°, to be confirmed on the robot). */
  @CreateCommand(name = "moveIntake")
  public static class MoveIntake implements ArmRequest {
    public static final double SCORE_DEG = -45.0;

    @Override
    public ActionStatus apply(ArmInputs inputs, ArmIO io) {
      return moveToAngle(SCORE_DEG, inputs, io);
    }
  }

  /** Simple bang-bang move: ±3 V toward the target, stop within 2°. */
  private static ActionStatus moveToAngle(double targetDeg, ArmInputs inputs, ArmIO io) {
    double currentDeg = inputs.angleDeg;

    // Close enough: stop the motor, we arrived
    if (Math.abs(targetDeg - currentDeg) < 2) {
      io.applyOutput(0);
      return ActionStatus.of(Arm.ON_TARGET);
    }

    // Below the target: go up. Above the target: go down.
    io.applyOutput(currentDeg < targetDeg ? 3 : -3);
    return ActionStatus.of(GlobalColorCode.WORKING);
  }
}
