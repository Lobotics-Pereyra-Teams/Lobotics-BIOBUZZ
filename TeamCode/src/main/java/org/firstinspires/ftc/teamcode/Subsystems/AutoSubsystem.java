package org.firstinspires.ftc.teamcode.Subsystems;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Utilities.AllianceSelector;
import org.firstinspires.ftc.teamcode.Utilities.Constants;


public class AutoSubsystem extends SubsystemBase {
    private final Follower follower;
    private final Telemetry telemetry;
    private AllianceSelector allianceSelector;
    private DrivePowers powers;
    private double driveMultiplier;

    public static Pose currentPose = new Pose(0,0,0);
    public AutoSubsystem(Follower follower, AllianceSelector allianceSelector, Telemetry telemetry) {
        this.follower = follower;
        this.telemetry = telemetry;
        this.allianceSelector = allianceSelector;
    }

    public void driveFollower(Gamepad gamepad) {
        if (gamepad.left_bumper) {
            driveMultiplier = Constants.DriveConstants.slowDrive;
        } else {
            driveMultiplier = 1;
        }

        powers = ManualDrive.fieldCentric(
                -gamepad.left_stick_y * driveMultiplier,
                gamepad.left_stick_x * driveMultiplier,
                -gamepad.right_stick_x * driveMultiplier,
                -follower.pose().heading()
        );

        follower.manual(powers);
    }

    @Override
    public void periodic() {
        //set periodic
    }

}
