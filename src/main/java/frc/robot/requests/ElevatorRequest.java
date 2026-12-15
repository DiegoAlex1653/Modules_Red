package frc.robot.requests;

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

  public static final ModuleColorCode IDLE =
      ModuleColorCode.solid("IDLE", Severity.OK, Color.kGreen, "Elevator en reposo");

  public static final ModuleColorCode GOING_UP =
      ModuleColorCode.solid("GOING_UP", Severity.WARNING, Color.kPeru, "Elevator subiendo");

   public static final ModuleColorCode GOING_DOWN =
      ModuleColorCode.solid("GOING_DOWN", Severity.WARNING, Color.kAquamarine, "Elevator bajando");
    
  public static final ModuleColorCode AT_LIMIT =
      ModuleColorCode.solid("AT_LIMIT", Severity.WARNING, Color.kRed, "Limite del elevator");
  
      public static final ModuleColorCode AT_MIN =
      ModuleColorCode.solid("AT_MIN", Severity.WARNING, Color.kViolet, "Limite minimo del elevator");

    //PROVISIONAL HEIGHTS
    double MAX_METERS = 0.6; //ejemplo
    double  MIN_METERS = 0.0;



  @CreateCommand(name = "stop")
  public static class Idle implements ElevatorRequest {

    @Override
    public ActionStatus apply(ElevatorInputs inputs, ElevatorIO io) {
      io.applyOutput(0);
      return ActionStatus.of(IDLE);
    }
  }

  //Conditional ELEVATOR_LIMIT
  @CreateCommand(name = "goUp")
  public static class GoUp implements ElevatorRequest {
    
    @Override
    public ActionStatus apply(ElevatorInputs inputs, ElevatorIO io) {
      if (inputs.extMeters>= MAX_METERS) {
        io.applyOutput(0);
        return ActionStatus.of(AT_LIMIT);
        
      }
      io.applyOutput(1);
      return ActionStatus.of(GOING_UP);
    }
  }

  //Conditional ELEVATOR_MIN
  @CreateCommand(name = "goDown")
  public static class GoDown implements ElevatorRequest {

    @Override
    public ActionStatus apply(ElevatorInputs inputs, ElevatorIO io) {
      if (inputs.extMeters <= MIN_METERS) {
        io.applyOutput(0);
        return ActionStatus.of(AT_MIN);
      }
      io.applyOutput(-1);
      return ActionStatus.of(GOING_DOWN);
    }
  }



}