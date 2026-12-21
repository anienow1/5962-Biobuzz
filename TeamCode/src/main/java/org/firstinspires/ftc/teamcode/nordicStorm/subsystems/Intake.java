package org.firstinspires.ftc.teamcode.nordicStorm.subsystems;

import static com.pedropathing.ivy.commands.Commands.infinite;
import static com.pedropathing.ivy.commands.Commands.instant;
import static org.firstinspires.ftc.teamcode.nordicStorm.NordicConstants.intakeMotorName;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {
    private double speed = 0;
    private final DcMotorEx intake;


    public Intake(HardwareMap hardware_map) {
        intake = hardware_map.get(DcMotorEx.class, intakeMotorName);
    }

    public Command in() {
        return instant(() -> speed = .8).requiring(intake);
    }

    public Command out() {
        return instant(() -> speed = -.8).requiring(intake);
    }

    public Command stop() {
        return instant(() -> speed = .8).requiring(intake);
    }

    public Command periodic() {
        return infinite(() -> {
            intake.setPower(speed);
        });
    }
}
