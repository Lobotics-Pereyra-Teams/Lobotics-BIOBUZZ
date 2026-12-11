package org.firstinspires.ftc.teamcode.Utilities;

import com.pedropathing.api.PoseFactory;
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
        public static final double conveyorPower = 0.45;
        public static final double timeToConveyor = 0.2;
        public static final double maxTicksPerSecond = 2400;
        public static final double maxDegreesRate = 310;
        public static final double shootTicksPerSecond = 1210;
        public static final double reposeTicksPerSecond = 500;
        public static final double shooter_kP = 100; //Modificar el valor si la respuesta de correción del shooter es lenta
        public static final double shooter_kI = 0.01; //Si oscila, bajar el valor P y I
        public static final double shooter_kD = 10.0; //Para shooters, rara vez se usa
        public static final double shooter_kF = 32767.0 / maxTicksPerSecond;
    }

    public static class PosesConstants {

        private static final PoseFactory p = PoseFactory.degrees();
        public static final Pose pointToShootB = p.of(57.25, 9.7, 90);
        public static final Pose pointToShootBS = p.of(28.5, 13.0, 59.5);
        public static final Pose pointToShootA = p.of(57.25, 131.0,270);
        public static final Pose pointToShootAS = p.mirrorY(70.5).of(28.5, 13.0,59.5);
        public static final Pose initialPose = p.of(56.0, 9.4, 90);
        public static final Pose initialPoseMirrorY = p.mirrorY(70.5).of(9.4, 9.4, 270);
        public static final double midField = 70.5;
        public static final double pointToControlAY = midField + 30.5;
        public static final double pointToControlBY = midField - 30.5;
        public static final double pointToControlRX = midField - 24.5;
        public static final double pointToControlBX = midField + 24.5;
        public static final Pose controlPointRB = p.of(pointToShootB.x() - 30.0, pointToShootB.y() + 20.5, 90);
        public static final Pose controlPointBB = p.of(pointToShootB.x() + 50.0, pointToShootB.y(), 90);
        public static final Pose controlPointRA = p.of(pointToShootA.x() - 30.0, pointToShootA.y() + 20.5,270);
        public static final Pose controlPointBA = p.of(pointToShootA.x() + 50.0, pointToShootA.y(),270);
    }

    public static class IntakeConstants {
        public static final String motorName = "intake";
        public static final String leftFlowerName = "left_flower";
        public static final String rightFlowerName = "right_flower";
        public static final double power = 1.0;
    }
}
