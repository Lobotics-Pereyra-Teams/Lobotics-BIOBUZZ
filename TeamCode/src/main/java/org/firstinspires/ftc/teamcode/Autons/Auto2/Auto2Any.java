package org.firstinspires.ftc.teamcode.Autons.Auto2;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Utilities.AllianceSelector;

@Autonomous
public class Auto2Any extends Auto2 {
    public Auto2Any() {
        super(AllianceSelector.ANY);
    }
}
