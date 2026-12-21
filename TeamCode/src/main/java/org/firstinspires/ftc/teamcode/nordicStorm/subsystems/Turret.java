package org.firstinspires.ftc.teamcode.nordicStorm.subsystems;

import static com.pedropathing.ivy.commands.Commands.infinite;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;
import static org.firstinspires.ftc.teamcode.nordicStorm.NordicConstants.ShooterMotorName;
import static org.firstinspires.ftc.teamcode.nordicStorm.NordicConstants.TurretMotorName;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;


public class Turret {
    private double speed = 0;
    private final DcMotorEx turret;
    private final DcMotorEx shooter;

    //private String TurretMotorName;

    public Turret(HardwareMap hardware_map) {
        this.turret = hardwareMap.get(DcMotorEx.class, TurretMotorName);
        shooter = hardware_map.get(DcMotorEx.class, ShooterMotorName);

    }

    public void shoot_power(double power) {
        speed = .5;

    }

    public void shoot_stop() {
        speed = 0;
    }

    public Command periodic() {
        return infinite(() -> {
            turret.setPower(speed);
        });
    }
}




