package org.firstinspires.ftc.teamcode.nordicStorm.subsystems;

import static com.pedropathing.ivy.commands.Commands.infinite;
import static com.pedropathing.ivy.commands.Commands.instant;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.nordicStorm.NordicConstants;
import org.firstinspires.ftc.teamcode.pedro.Constants;

public class F1 {
    private Follower follower;

    public F1(HardwareMap hardware_map) {
        follower = Constants.create(hardware_map);
    }

    public void set_st_pose() {
        if (NordicConstants.Alliance.color == NordicConstants.Alliance.RED) {
            follower.setPose(new Pose(0, 0, 0));

        }
    }

    public Command setPose(Pose pose) {
        return instant(() -> follower.setPose(pose));
    }

    public double getHeading() {
        return follower.pose().heading();
    }
    public void driveOrHold(DrivePowers powers){
        ManualDrive.driveOrHold(follower,powers);
    }

    public Command periodic() {

        return infinite(() -> {
            follower.update();
        });
    }
}

