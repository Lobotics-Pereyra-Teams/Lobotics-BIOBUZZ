package org.firstinspires.ftc.teamcode.Utilities;

import com.pedropathing.math.Pose;
import com.seattlesolvers.solverslib.geometry.Pose2d;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;

public class Constants {
    public static class DriveConstants {
        public static final double slowDrive = 0.5;
    }
    public static class ShooterConstants {
        public static final String shooterName = "shooter";
        public static final String servoName = "conveyor";
        public static final double conveyorPower = 1.0;
        public static final double waitSeconds = 1.0;
        public static final int tickToConveyor = 1250;
        public static final double maxTicksPerSecond = 2400;
        public static final double maxDegreesRate = 310;
        public static final double shootTicksPerSecond = 1300;
        public static final double reposeTicksPerSecond = 500;
        public static final double shooter_kP = 110; //Modificar el valor si la respuesta de correción del shooter es lenta
        public static final double shooter_kI = 1.0; //Si oscila, bajar el valor P y I
        public static final double shooter_kD = 0; //Para shooters, rara vez se usa
        public static final double shooter_kF = 32767 / maxTicksPerSecond;
    }

    public static class PosesConstants {

        public static final Pose2d pointToShootRedB = new Pose2d(57.5, 11.0, 90);

        public static final Pose2d pointToShootRedA = new Pose2d(57.5, 130.0,270);

        public static final Pose2d pointToShootBlueA = new Pose2d(83.5, 130.0, 90);

        public static final Pose2d pointToShootBlueB = new Pose2d(83.5, 11.0, 270);

        public static final Pose2d initialPose = new Pose2d(0, 0, 0);

        public static final double midField = 70.75;
    }

    public static class IntakeConstants {
        public static final String motorName = "intake";
        public static final String leftFlowerName = "left_flower";
        public static final String rightFlowerName = "right_flower";
        public static final double power = 1.0;
    }
}
