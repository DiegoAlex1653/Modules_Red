package frc.robot.arm;


public final class ArmConstants {
    public static final double REST_ANGLE_DEG = 0.0;    // brazo arriba (viaje robot)
    public static final double GRAB_ANGLE_DEG = -45.0;  // ángulo para agarrar (valor teórico; confirmar)
    public static final double TOLERANCE_DEG = 2.0;     // qué tan cerca cuenta como "llegó" al reposo (valor de prueba)

    private ArmConstants() {}
}

