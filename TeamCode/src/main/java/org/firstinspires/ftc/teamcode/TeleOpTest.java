
package org.firstinspires.ftc.teamcode;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.ServoController;
import com.seattlesolvers.solverslib.command.ConditionalCommand;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.button.Button;
import com.seattlesolvers.solverslib.command.button.GamepadButton;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@TeleOp(name="Example TeleOp")
public class TeleOpTest extends LinearOpMode {
    private Follower follower;
    private DrivePowers powers;

    DcMotorEx intake;
    DcMotorEx shooter;

    CRServo conveyor;

    Button downGamepad;
    @Override
    public void runOpMode() {
        follower = Constants.create(hardwareMap);
        intake = hardwareMap.get(DcMotorEx.class, "intake");
        shooter = hardwareMap.get(DcMotorEx.class,"shooter");
        conveyor = hardwareMap.get(CRServo.class, "conveyor");

        // run until the end of the match (driver presses STOP)
        waitForStart();
        while (opModeIsActive()) {
            /*
            powers = ManualDrive.fieldCentric(
                    -gamepad1.left_stick_y,
                    -gamepad1.left_stick_x,
                    -gamepad1.right_stick_x,
                    follower.pose().heading()
            );
             */

            //follower.manual(powers);
            follower.manual(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
            follower.update();

            if (gamepad1.a) {
                shooter.setPower(1);
                conveyor.setPower(0.5);
            } else {
                shooter.setPower(0);
                conveyor.setPower(0);
            }

            if (gamepad1.b) {
                intake.setPower(1);
            } else {
                intake.setPower(0);
            }

            telemetry.addData("velocidad del shooter: ", shooter.getVelocity());
            //telemetry.addData("X", follower.pose().x());
            //telemetry.addData("Y", follower.pose().y());
            //telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
            //telemetry.addData("Follower Mode", follower.mode());
            telemetry.update();

            //Button downGamepad = new GamepadButton(gamepadEx, GamepadKeys.Button.DPAD_DOWN);
            //downGamepad.whenHeld(AutoCommands.autoAlign(follower));
        }
    }}
