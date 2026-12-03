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
      double currentDeg = inputs.angleDeg;

      // Close enough: stop the motor, we arrived
      if (Math.abs(targetDeg - currentDeg) < 2) {
        io.applyOutput(0);
        return ActionStatus.of(Arm.ON_TARGET);
      }

      // Arm is below the target: go up
      if (currentDeg < targetDeg) {
        io.applyOutput(3);
      }

      // Arm is above the target: go down
      if (currentDeg > targetDeg) {
        io.applyOutput(-3);
      }

      return ActionStatus.of(GlobalColorCode.WORKING);
    }
  }
}
