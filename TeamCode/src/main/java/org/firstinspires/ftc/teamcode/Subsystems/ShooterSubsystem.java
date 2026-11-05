package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Utilities.Constants;

public class ShooterSubsystem extends SubsystemBase {

    private final PIDFCoefficients shooterPIDF =
            new PIDFCoefficients(
                    Constants.ShooterConstants.shooter_kP,
                    Constants.ShooterConstants.shooter_kI,
                    Constants.ShooterConstants.shooter_kD,
                    Constants.ShooterConstants.shooter_kF);
    private final DcMotorEx m_shooter;

    private final Telemetry telemetry;

    public ShooterSubsystem(HardwareMap hardwareMap, Telemetry telemetry) {
        this.telemetry = telemetry;

        m_shooter = hardwareMap.get(DcMotorEx.class, Constants.ShooterConstants.motorName);
        m_shooter.setDirection(DcMotorSimple.Direction.FORWARD);
        m_shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        m_shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        m_shooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, shooterPIDF);
    }

    public void runVelocity(double ticksPerSecond) {
        m_shooter.setVelocity(ticksPerSecond);
    }

    public void stop() {
        m_shooter.setPower(0);
    }

    public void setPower(double power) {
        m_shooter.setPower(power);
    }

    @Override
    public void periodic(){
        telemetry.addData("Shooter Velocity", m_shooter.getVelocity());
        telemetry.update();
    }
}
