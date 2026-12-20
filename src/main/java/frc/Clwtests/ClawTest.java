package frc.Clwtests;

import com.stzteam.mars.test.MARSTest;
import com.stzteam.mars.test.TestRoutine;

import frc.robot.mechanisms.claw.Claw;

@MARSTest(name = "Claw system test")
public class ClawTest extends TestRoutine {
    private final Claw c;

    public ClawTest (Claw claw) {
        this.c = claw;
    }
}