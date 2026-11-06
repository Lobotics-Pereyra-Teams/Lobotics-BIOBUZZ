package org.firstinspires.ftc.teamcode.Utilities;

public class Constants {
    public static class ShooterConstants {
        public static final String motorName = "shooter";
        public static final double maxTicksPerSecond = 2500;
        public static final double shootTicksPerSecond = 2000;
        public static final double reposeTicksPerSecond = 1000;
        public static final double shooter_kP = 0.1; //Modificar el valor si la respuesta de correción del shooter es lenta
        public static final double shooter_kI = 0.1; //Si oscila, bajar el valor P y I
        public static final double shooter_kD = 0; //Para shooters, rara vez se usa
        public static final double shooter_kF = 32767 / maxTicksPerSecond;
    }

    public static class ConveyorConstants {
        public static final String servoName = "conveyor";
        public static final double power = 0.5;
        public static final int waitMs = 20;
    }

    public static class IntakeConstants {
        public static final String motorName = "intake";
        public static final String leftFlowerName = "left_flower";
        public static final String rightFlowerName = "right_flower";
        public static final double power = 1.0;
    }
}
