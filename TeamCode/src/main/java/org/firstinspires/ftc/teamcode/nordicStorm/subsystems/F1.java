package org.firstinspires.ftc.teamcode.nordicStorm.subsystems;

import static com.pedropathing.ivy.commands.Commands.infinite;

import com.pedropathing.follower.Follower;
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
//p
    public void set_st_pose() {
        if (NordicConstants.Alliance.color == NordicConstants.Alliance.RED) {
follower.setPose(new Pose(0,0,0));
        }
    }
public void setPose(Pose pose){
        follower.setPose(pose);
    }


    public Command periodic() {

        return infinite(() -> {
            follower.update();
        });
    }
}

