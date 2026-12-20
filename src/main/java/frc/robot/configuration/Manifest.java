package frc.robot.configuration;

import frc.robot.mechanisms.arm.Arm;
import frc.robot.mechanisms.arm.ArmIO;
import frc.robot.mechanisms.claw.Claw;
import frc.robot.mechanisms.claw.ClawIO;
import frc.robot.mechanisms.elevator.Elevator;
import frc.robot.mechanisms.elevator.ElevatorIO;
import com.stzteam.mars.builder.Environment;
import com.stzteam.mars.builder.Injector;
import com.stzteam.mars.builder.Environment.RunMode;
import com.stzteam.mars.models.SubsystemBuilder;
import com.stzteam.mars.operator.ControllerOI;
import com.stzteam.mars.operator.PS5OI;
import com.stzteam.mars.operator.XboxOI;

public class Manifest{

  public static final RunMode CURRENT_MODE = RunMode.REAL;
    public enum ControllerType{
        //CONTROLS
        PS5,
        XBOX
    }

    private static final int DRIVER_PORT = 0;
    private static final int OPERATOR_PORT = 1;


    static { Environment.setMode(CURRENT_MODE);}



    public static final ControllerType DRIVER_CONTROLLER = ControllerType.XBOX;
    public static final ControllerType OPERATOR_CONTROLLER = ControllerType.XBOX;

        public static final boolean HAS_DRIVERTRAIN = true;

        public static final boolean HAS_ARM = true;
        public static final boolean HAS_CLAW = true;
        public static final boolean HAS_ELEVATOR = true;



 public static class Superstructure{
        public static Superstructure superBuild(
            Arm arm,
            Claw claw,
            Elevator elevator)


        
     Superstructurebuilder io =  new SuperstructureIO(arm, claw, elevator);
     return new Superstructure(SubsystemBuilder.<Superstructure, Superstructure>setup()
    .key(KeyManager.SUPERSTRUCTURE_KEY).hardware(io, new Superstructure()));} 
    

//controllers
public static class ControlsBuilder {
    
 public static ControllerOI buildDriver(){
    return DRIVER_CONTROLLER == ControllerType.PS5
        ? new PS5OI(DRIVER_PORT)
        : new XboxOI(DRIVER_PORT);
   }

 public static ControllerOI buildOperator(){
    return OPERATOR_CONTROLLER == ControllerType.PS5
         ? new PS5OI(OPERATOR_PORT)
         :new XboxOI(OPERATOR_PORT);
                
    }

}


public static Arm builArm() {
    ArmIO io =
    Injector.createIO(HAS_ARM, null, null, null);
    return new Arm (io);
}

 public static Claw buildClaw() {
    ClawIO io =
    Injector.createIO(HAS_CLAW, null, null, null);
 }
 
 public static Elevator buildElevator() {
    ElevatorIO io =
    Injector.createIO (HAS_ELEVATOR, null, null, null);

 }









}
    






 







