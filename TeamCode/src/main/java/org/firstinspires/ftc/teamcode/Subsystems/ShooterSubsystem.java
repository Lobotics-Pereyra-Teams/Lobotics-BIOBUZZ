package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.teamcode.Utilities.Constants;

public class ShooterSubsystem extends SubsystemBase {

    private final PIDFCoefficients shooterPIDF =
            new PIDFCoefficients(
                    Constants.ShooterConstants.shooter_kP,
                    Constants.ShooterConstants.shooter_kI,
                    Constants.ShooterConstants.shooter_kD,
                    Constants.ShooterConstants.shooter_kF);
    private final DcMotorEx m_shooter;
    private final CRServo m_conveyor;

    public ShooterSubsystem(HardwareMap hardwareMap) {

        m_shooter = hardwareMap.get(DcMotorEx.class, Constants.ShooterConstants.shooterName);
        m_shooter.setDirection(DcMotorSimple.Direction.FORWARD);
        m_shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        m_shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        m_shooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, shooterPIDF);

        m_conveyor = hardwareMap.get(CRServo.class, Constants.ShooterConstants.servoName);
        m_conveyor.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    public void runShooter() {
        m_shooter.setVelocity(Constants.ShooterConstants.shootTicksPerSecond);
    }

    public void runConveyor() {
        m_conveyor.setPower(Constants.ShooterConstants.conveyorPower);
    }
    public void reverseConveyor() {
        m_conveyor.setPower(-Constants.ShooterConstants.conveyorPower);
    }

    public void reverseShooter() {
        m_conveyor.setPower(-Constants.ShooterConstants.conveyorPower);
        m_shooter.setPower(-Constants.ShooterConstants.conveyorPower);
    }

    public void reposeShooter() {
        m_shooter.setVelocity(Constants.ShooterConstants.reposeTicksPerSecond);
    }

    public void stopShooter() {
        m_shooter.setPower(0);
    }

    public void stopConveyor() {
        m_conveyor.setPower(0);
    }

    public void setPowerShooter(double power) {
        m_shooter.setPower(power);
    }

    public double getVelocity() { return m_shooter.getVelocity(); }

    @Override
    public void periodic(){
        //set periodic
    }
}
