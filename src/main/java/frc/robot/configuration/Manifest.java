package frc.robot.configuration;

import com.stzteam.mars.builder.Environment;
import com.stzteam.mars.builder.Environment.RunMode;
import com.stzteam.mars.operator.ControllerOI;
import com.stzteam.mars.operator.XboxOI;

import frc.robot.mechanisms.arm.Arm;
import frc.robot.mechanisms.arm.ArmIOSparkMax;
import frc.robot.mechanisms.claw.Claw;
import frc.robot.mechanisms.claw.ClawIOSparkMax;
import frc.robot.mechanisms.elevator.Elevator;
import frc.robot.mechanisms.elevator.ElevatorIOSparkMax;

public class Manifest {

    public static final RunMode CURRENT_MODE = RunMode.REAL;

    static { Environment.setMode(CURRENT_MODE); }

    public static final int OPERATOR_PORT = 1;

    public static ControllerOI buildOperator() {
        return new XboxOI(OPERATOR_PORT);
    }

    public static Arm buildArm() {
        return new Arm(new ArmIOSparkMax());
    }

    public static Elevator buildElevator() {
        return new Elevator(new ElevatorIOSparkMax());
    }

    public static Claw buildClaw() {
        return new Claw(new ClawIOSparkMax());
    }
}
