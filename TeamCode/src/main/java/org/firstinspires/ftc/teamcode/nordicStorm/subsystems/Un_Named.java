package org.firstinspires.ftc.teamcode.nordicStorm.subsystems;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;


public class Un_Named {
    public final Turret turret;
    public final F1 d_Train;
    public final Intake intake;
    public final Shooter shooter;
    public final Transfer mover;
    public final HardwareMap hardware_map;
    public final Telemetry tele;

    public Un_Named(OpMode opmode) {
        hardware_map = opmode.hardwareMap;
        intake = new Intake(hardware_map);
        shooter = new Shooter(hardware_map);
        mover = new Transfer(hardware_map);
        turret = new Turret(hardware_map);
        d_Train = new F1(hardware_map);
        tele = opmode.telemetry;
    }
}
