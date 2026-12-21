package frc.robot.requests;

import static frc.robot.mechanismsConstants.IntakeConstants.*;

import com.stzteam.features.marsprocessor.CreateCommand;
import com.stzteam.features.marsprocessor.RequestFactory;
import com.stzteam.mars.diagnostics.ActionStatus;
import com.stzteam.mars.diagnostics.GlobalColorCode;
import com.stzteam.mars.diagnostics.ModuleColorCode;
import com.stzteam.mars.diagnostics.StatusColorCode.Severity;
import com.stzteam.mars.requests.Request;
import frc.robot.mechanisms.arm.ArmIO;
import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj.util.Color;
import frc.robot.mechanisms.arm.ArmIO.ArmInputs;

@RequestFactory
public interface ArmRequest extends Request<ArmInputs, ArmIO> {

  ModuleColorCode HOLDING   = ModuleColorCode.solid("HOLDING", Severity.OK, Color.kGray, "Brazo quieto.");
  ModuleColorCode MOVING    = ModuleColorCode.solid("MOVING", Severity.WARNING, Color.kYellow, "Moviendo a %.1f grados.");
  ModuleColorCode ON_TARGET = ModuleColorCode.solid("ON_TARGET", Severity.OK, Color.kDarkGreen, "En el objetivo.");

  class Hold implements ArmRequest {
    @Override
    public ActionStatus apply(ArmInputs data, ArmIO actor) {
      actor.holdPosition();
      return ActionStatus.of(HOLDING);
    }
  }

  @CreateCommand(name = "stop")
  class Idle implements ArmRequest {
    @Override
    public ActionStatus apply(ArmInputs inputs, ArmIO io) {
      io.applyOutput(0);
      return ActionStatus.ok();
    }
  }

  @CreateCommand(name = "setVoltage")
  class VoltageOut implements ArmRequest {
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

  @CreateCommand(name = "armToAngle")
  class Position implements ArmRequest {
    private double angleDeg = ARM_START_DEG;

    public Position withAngle(double angleDeg) {
      this.angleDeg = angleDeg;
      return this;
    }

    @Override
    public ActionStatus apply(ArmInputs data, ArmIO actor) {
      actor.setAngle(angleDeg);
      if (Math.abs(angleDeg - data.angleDeg) < ARM_TOLERANCE_DEG) {
        return ActionStatus.of(ON_TARGET);
      }
      return ActionStatus.of(MOVING, angleDeg);
    }

    @Override
    public boolean isSameRequest(Request<ArmInputs, ArmIO> other) {
      return other instanceof Position p && p.angleDeg == this.angleDeg;
    }
  }

  /** Intake at rest, for driving around. */
  @CreateCommand(name = "restIntake")
  class RestIntake implements ArmRequest {
    @Override
    public ActionStatus apply(ArmInputs data, ArmIO actor) {
      actor.setAngle(INTAKE_REST_DEG);
      if (Math.abs(INTAKE_REST_DEG - data.angleDeg) < ARM_TOLERANCE_DEG) {
        return ActionStatus.of(ON_TARGET);
      }
      return ActionStatus.of(MOVING, INTAKE_REST_DEG);
    }
  }

  /** Intake lowered to the grab angle. */
  @CreateCommand(name = "moveIntake")
  class MoveIntake implements ArmRequest {
    @Override
    public ActionStatus apply(ArmInputs data, ArmIO actor) {
      actor.setAngle(INTAKE_GRAB_DEG);
      if (Math.abs(INTAKE_GRAB_DEG - data.angleDeg) < ARM_TOLERANCE_DEG) {
        return ActionStatus.of(ON_TARGET);
      }
      return ActionStatus.of(MOVING, INTAKE_GRAB_DEG);
    }
  }
}
