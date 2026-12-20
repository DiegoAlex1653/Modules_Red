package frc.tests;

import static frc.robot.mechanismsConstants.IntakeConstants.*;

import com.stzteam.mars.test.MARSTest;
import com.stzteam.mars.test.TestRoutine;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.mechanisms.claw.Claw;
import frc.robot.requests.ClawRequest;

@MARSTest(name = "ClawCubesTest")
public class ClawCubesTest extends TestRoutine {
  private final Claw claw;

  public ClawCubesTest(Claw claw) {
    this.claw = claw;
  }

  @Override
  public Command getRoutineCommand() {
    return Commands.sequence(
        // Abrir la garra y esperar a que llegue cerca de el angle y Claw
        claw.openClaw().withTimeout(GRIP_TIMEOUT_S),
        waitFor(
            () -> Math.abs(claw.getState().angleDeg - CLAW_OPEN_DEG) < CLAW_TOLERANCE_DEG,
            GRIP_TIMEOUT_S),

        // Cerrar garra para agarrar el cubo hasta que detecte cubo o toque límite algun límitew
        claw.gripCube().withTimeout(GRIP_TIMEOUT_S),
        waitFor(
            () ->
                ClawRequest.hasCube(claw.getState())
                    || claw.getState().angleDeg <= CLAW_CUBE_MIN_DEG,
            GRIP_TIMEOUT_S),

        //Verificar que el ángulo quedó dentro del rango de cubo 
        assertGreaterThan(
            claw.getState().angleDeg,
            CLAW_CUBE_MIN_DEG,
            "La garra no se cerró hasta CLAW_CUBE_MIN_DEG sin cubo"),
        assertLessThan(
            claw.getState().angleDeg,
            CLAW_CUBE_MAX_DEG,
            "La garra quedó dentro de CLAW_CUBE_MAX_DEG"),

        // Verificar que la velocidad esté por debajo de la constante de detenerse
        assertLessThan(
            Math.abs(claw.getState().velocityDegPerSec),
            CLAW_STOPPED_DEG_PER_SEC,
            "La garra está detenida sosteniendo el cubo")
    );
  }
}