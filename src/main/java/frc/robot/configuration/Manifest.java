package frc.robot.configuration;

import com.stzteam.mars.builder.Environment;
import com.stzteam.mars.builder.Environment.RunMode;
import com.stzteam.mars.builder.Injector;
import com.stzteam.mars.operator.ControllerOI;
import com.stzteam.mars.operator.XboxOI;

import edu.wpi.first.wpilibj.RobotBase;
import frc.robot.arm.Arm;
import frc.robot.arm.ArmIO;
import frc.robot.arm.ArmIOFallback;
import frc.robot.arm.ArmIOSparkMax;
import frc.robot.claw.Claw;
import frc.robot.claw.ClawIO;
import frc.robot.claw.ClawIOFallback;
import frc.robot.claw.ClawIOSparkMax;
import frc.robot.elevator.Elevator;
import frc.robot.elevator.ElevatorIO;
import frc.robot.elevator.ElevatorIOFallback;
import frc.robot.elevator.ElevatorIOSparkMax;

public class Manifest {

    public static final RunMode CURRENT_MODE = RobotBase.isReal() ? RunMode.REAL : RunMode.SIM;

    static { Environment.setMode(CURRENT_MODE); }

    public static final boolean HAS_ARM = true;
    public static final boolean HAS_ELEVATOR = true;
    public static final boolean HAS_CLAW = true;

    public static final int OPERATOR_PORT = 1;

    public static ControllerOI buildOperator() {
        return new XboxOI(OPERATOR_PORT);
    }
    public static Arm buildArm() {
        ArmIO io = Injector.createIO(
            HAS_ARM, ArmIOFallback::new, ArmIOSparkMax::new, ArmIOFallback::new);
        return new Arm(io);
    }

    public static Elevator buildElevator() {
        ElevatorIO io = Injector.createIO(
            HAS_ELEVATOR, ElevatorIOFallback::new, ElevatorIOSparkMax::new, ElevatorIOFallback::new);
        return new Elevator(io);
    }

    public static Claw buildClaw() {
        ClawIO io = Injector.createIO(
            HAS_CLAW, ClawIOFallback::new, ClawIOSparkMax::new, ClawIOFallback::new);
        return new Claw(io);
    }
}