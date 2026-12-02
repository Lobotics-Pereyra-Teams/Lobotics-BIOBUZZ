package org.firstinspires.ftc.teamcode.Autons.Auto3;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Utilities.AllianceSelector;

@Autonomous
public class Auto3Any extends Auto3 {
    public Auto3Any() {
        super(AllianceSelector.ANY);
    }
}
