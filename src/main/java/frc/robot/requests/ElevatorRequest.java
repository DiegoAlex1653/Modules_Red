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
}
