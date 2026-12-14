package frc.robot.arm;

import com.stzteam.features.unitprocessor.Unit;
import com.stzteam.mars.models.singlemodule.Data;
import com.stzteam.mars.models.singlemodule.IO;

public interface ArmIO extends IO<ArmIO.ArmInputs> {

  public static class ArmInputs extends Data<ArmInputs> {
    /*ali/ Faltan métodos para detener motores, y uno para resetear el angulador. 
           Explora con posiciones (setPosition, resetPosition) */
    @Unit(value = "Degrees", group = "Arm")
    public double angleDeg = 0;

    @Unit(value = "Volts", group = "Arm")
    public double appliedVolts = 0;

    @Unit(value = "DegreesPerSecond", group = "Arm") /*ali/RPM es mejor para rollers, no sé si aplique */
    public double velocityDegPerSec = 0;

    @Unit(value = "Degrees", group = "Arm")
    public double targetAngle = 0;
/*ali/ no entiendo la diferencia entre los dos. Cambia nombres para mejor legibilidad */
    @Unit(value = "Degrees", group = "Arm")
    public double scoreAngle = 0;

    @Unit(value = "Degrees", group = "Arm")
    public double inicialAngle = 0; /*ali/ Cambiar a initialAngle (Inglés), y no es clara su función:
                                           Siempre va a ser 0? Qué significa cambiarlo? Para qué lo uso?*/

  }

  public void applyOutput(@Unit(value = "Volts", group = "Arm") double volts);

  public void setPositionVoltage(double voltage);

public void setTargetAngle(double targetAngle);
/*ali/ Es necesario seccionar los nombres de rollers del angulador. Puedes ver el ejemplo en las ramas del repositorio de Roly (Index o Intake) 
 *     Pero puedes solo empezar con: rollersVelocity, rollersStop, rollers______, e intakeTargetAngle, intakeStop, intake______, etc
*/
// AÑADIR? public void resetPositionVoltage(double voltage);

    // TODO -> add the specific hardware methods for this IO here
    // (e.g., setPosition, resetPosition, stopAll...). The wizard only generates
    // the minimum contract (inputs + applyOutput).
}
