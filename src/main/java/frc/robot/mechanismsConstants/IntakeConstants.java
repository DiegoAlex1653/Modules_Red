package frc.robot.mechanismsConstants;

// valores provisonales
public final class IntakeConstants {

    private IntakeConstants() {}

    public static final int ARM_LEADER_ID = 21;
    public static final int ARM_FOLLOWER_ID = 22;
    public static final double ARM_GEARING = 100.0;   
    public static final double ARM_LENGTH_M = 0.8;
    public static final double ARM_MASS_KG = 5.0;
    public static final double ARM_MIN_DEG = -40.0;
    public static final double ARM_MAX_DEG = 100.0;
    public static final double ARM_START_DEG = 90.0;  
    public static final double ARM_TOLERANCE_DEG = 3.0;
    public static final double INTAKE_REST_DEG = 0.0;
    public static final double INTAKE_GRAB_DEG = -40.0; // originally -45, but the arm is limited to ARM_MIN_DEG

    public static final int ELEVATOR_LEADER_ID = 23;
    public static final int ELEVATOR_FOLLOWER_ID = 24;
    public static final double ELEVATOR_GEARING = 10.0;
    public static final double ELEVATOR_DRUM_RADIUS_M = 0.02;
    public static final double ELEVATOR_MASS_KG = 2.0;
    public static final double ELEVATOR_MIN_M = 0.0;
    public static final double ELEVATOR_MAX_M = 0.6;
    public static final double ELEVATOR_TOLERANCE_M = 0.02;

    public static final int CLAW_ID = 25;
    public static final double CLAW_GEARING = 40.0;
    public static final double CLAW_FINGER_LENGTH_M = 0.2;
    public static final double CLAW_FINGER_MASS_KG = 0.4;
    public static final double CLAW_MIN_DEG = 0.0;
    public static final double CLAW_MAX_DEG = 90.0;
    public static final double CLAW_OPEN_DEG = 80.0;
    public static final double CLAW_TOLERANCE_DEG = 5.0;
    public static final double CLAW_CUBE_MIN_DEG = 20.0;      
    public static final double CLAW_CUBE_MAX_DEG = 60.0;      
    public static final double CLAW_STOPPED_DEG_PER_SEC = 15.0;
    public static final double CLAW_CLOSE_VOLTS = -4.0;       
    public static final double CLAW_HOLD_VOLTS = -1.5;        
    public static final int CLAW_CURRENT_LIMIT_A = 20;       

 
    public static final double FLOOR_ARM_DEG = -30.0;
    public static final double FLOOR_ELEVATOR_M = 0.25;
    public static final double STOW_ARM_DEG = 90.0;
    public static final double STOW_ELEVATOR_M = 0.0;
    public static final double GRIP_TIMEOUT_S = 1.5;
}