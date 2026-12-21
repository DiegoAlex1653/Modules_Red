package frc.robot.requests;

import static frc.robot.mechanismsConstants.IntakeConstants.*;
import com.stzteam.features.marsprocessor.CreateCommand;
import com.stzteam.features.marsprocessor.RequestFactory;
import com.stzteam.mars.diagnostics.ActionStatus;
import com.stzteam.mars.diagnostics.ModuleColorCode;
import com.stzteam.mars.diagnostics.StatusColorCode.Severity;
import com.stzteam.mars.requests.Request;

import edu.wpi.first.wpilibj.util.Color;
import frc.robot.mechanisms.elevator.ElevatorIO;
import frc.robot.mechanisms.elevator.ElevatorIO.ElevatorInputs;

@RequestFactory
public interface ElevatorRequest extends Request<ElevatorInputs, ElevatorIO> {

  ModuleColorCode HOLDING   = ModuleColorCode.solid("HOLDING", Severity.OK, Color.kGray, "Elevador quieto.");
  ModuleColorCode MOVING    = ModuleColorCode.solid("MOVING", Severity.WARNING, Color.kYellow, "Moviendo a %.2f m.");
  ModuleColorCode ON_TARGET = ModuleColorCode.solid("ON_TARGET", Severity.OK, Color.kDarkGreen, "En el objetivo.");
  ModuleColorCode IDLE = ModuleColorCode.solid("IDLE", Severity.OK, Color.kGreen, "Elevator en reposo");
  ModuleColorCode GOING_UP = ModuleColorCode.solid("GOING_UP", Severity.WARNING, Color.kPeru, "Elevator subiendo");
  ModuleColorCode GOING_DOWN = ModuleColorCode.solid("GOING_DOWN", Severity.WARNING, Color.kAquamarine, "Elevator bajando");
  ModuleColorCode AT_LIMIT = ModuleColorCode.solid("AT_LIMIT", Severity.WARNING, Color.kRed, "Limite del elevator");
  ModuleColorCode AT_MIN = ModuleColorCode.solid("AT_MIN", Severity.WARNING, Color.kViolet, "Limite minimo del elevator");


  class Hold implements ElevatorRequest {
    @Override
    public ActionStatus apply(ElevatorInputs data, ElevatorIO actor) {
      actor.holdPosition();
      return ActionStatus.of(HOLDING);
    }
  }

  @CreateCommand(name = "elevatorTo")
  class Position implements ElevatorRequest {
    private double meters = 0.0;

    public Position withMeters(double meters) {
      this.meters = meters;
      return this;
    }

    @Override
    public ActionStatus apply(ElevatorInputs data, ElevatorIO actor) {
      actor.setExtension(meters);
      if (Math.abs(meters - data.extMeters) < ELEVATOR_TOLERANCE_M) {
        return ActionStatus.of(ON_TARGET);
      }
      return ActionStatus.of(MOVING, meters);
    }

    @Override
    public boolean isSameRequest(Request<ElevatorInputs, ElevatorIO> other) {
      return other instanceof Position p && p.meters == this.meters;
    }
  }
    @CreateCommand(name = "stop")
  class Idle implements ElevatorRequest {
    @Override
    public ActionStatus apply(ElevatorInputs data, ElevatorIO actor) {
      actor.applyOutput(0);
      return ActionStatus.of(IDLE);
    }
  }

  @CreateCommand(name = "goUp")
  class GoUp implements ElevatorRequest {
    @Override
    public ActionStatus apply(ElevatorInputs data, ElevatorIO actor) {
      if (data.extMeters >= MAX_METERS) {
        actor.applyOutput(0);
        return ActionStatus.of(AT_LIMIT);
      }
      actor.applyOutput(1);
      return ActionStatus.of(GOING_UP);
    }
  }

  @CreateCommand(name = "goDown")
  class GoDown implements ElevatorRequest {
    @Override
    public ActionStatus apply(ElevatorInputs data, ElevatorIO actor) {
      if (data.extMeters <= MIN_METERS) {
        actor.applyOutput(0);
        return ActionStatus.of(AT_MIN);
      }
      actor.applyOutput(-1);
      return ActionStatus.of(GOING_DOWN);
    }
  }


 // provisonal metters
  double MAX_METERS = 0.6;
  double MIN_METERS = 0.0;


}
