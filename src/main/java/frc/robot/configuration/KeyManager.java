package frc.robot.configuration;

import com.stzteam.mars.blackboard.BlackboardKey;

public class KeyManager {

    public static String SUPERSTRUCTURE_KEY;
    private KeyManager() {}

    public static final String ARM_KEY = "Arm";
    public static final String CLAW_KEY = "Claw";
    public static final String ELEVATOR_KEY = "Elevator";

    public static final String myKey = "TestKey";
    public static final BlackboardKey<String> myBlackboardKey = new BlackboardKey<>(myKey, String.class);
    public static final BlackboardKey<Double> myBlackBoardKeyDouble = new BlackboardKey<>(myKey, Double.class);
    public static final BlackboardKey<Boolean> myBlackBoardKeyBoolean = new BlackboardKey<>(myKey, Boolean.class);
    
}
