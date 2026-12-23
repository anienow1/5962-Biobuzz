package org.firstinspires.ftc.teamcode.nordicStorm.subsystems;

import static com.pedropathing.ivy.commands.Commands.infinite;
import static org.firstinspires.ftc.teamcode.nordicStorm.NordicConstants.TurretMotorName;

import com.pedropathing.controllers.PIDController;
import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;


public class Turret {
    private final DcMotorEx turret;
    private final PIDController joystick = new PIDController(0, 0, 0);
    private double speed = 0;
    private Mode mode = Mode.OFF;
private double target1 = 0;
    //    private final DcMotorEx shooter
    public Turret(HardwareMap hardware_map) {
        this.turret = hardware_map.get(DcMotorEx.class, TurretMotorName);
//        shooter = hardware_map.get(DcMotorEx.class, ShooterMotorName);
        turret.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        turret.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

    }

//    public Command shoot(double power) {
//        return instant(() -> speed = .9).requiring(turret);
//    }
//
//    public Command stop() {
//        return instant(() -> speed = 0).requiring(turret);
//    }

    public Command periodic() {
        return infinite(() -> {
            turret.setPower(speed);
        });
    }

    public enum Mode {
        POSITION,
        OFF,
        HOMING
    }
}




