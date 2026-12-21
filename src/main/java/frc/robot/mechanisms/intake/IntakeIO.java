package frc.robot.mechanisms.intake;

import com.stzteam.features.unitprocessor.Unit;
import com.stzteam.mars.models.singlemodule.Data;
import com.stzteam.mars.models.singlemodule.IO;

public interface IntakeIO extends IO<IntakeIO.IntakeInputs> {

  public static class IntakeInputs extends Data<IntakeInputs> {

    // Inputs angulador (rescatados de ArmIO)
    @Unit(value = "Volts", group = "Intake")
    public double angulatorAppliedVolts = 0.0;

    @Unit(value = "Degrees", group = "Intake")
    public double angulatorTargetAngle = 0.0;

    @Unit(value = "Degrees", group = "Intake")
    public double angulatorPosition = 0.0;

    // Inputs rolls (rescatados de ClawIO)
    @Unit(value = "Volts", group = "Intake")
    public double rollsAppliedVolts = 0.0;

    @Unit(value = "RPS", group = "Intake")
    public double rollsRPS = 0.0;
  }

  public void applyOutput(@Unit(value = "Volts", group = "Intake") double volts);

  default void setPositionVoltage(@Unit(value = "Volts", group = "Intake") double voltage) {
    applyOutput(voltage);
  }

  default void stop() {
    applyOutput(0);
  }
}
