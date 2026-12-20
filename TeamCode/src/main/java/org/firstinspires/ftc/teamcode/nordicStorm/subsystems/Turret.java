package org.firstinspires.ftc.teamcode.nordicStorm.subsystems;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;
import static org.firstinspires.ftc.teamcode.nordicStorm.NordicConstants.TurretMotorName;
import static org.firstinspires.ftc.teamcode.nordicStorm.NordicConstants.followerMotorName;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;


public class Turret {
    private final DcMotorEx turret;
    private final Follower follower;
    //private String TurretMotorName;

    public Turret(HardwareMap hardware_map) {
        this.turret = hardwareMap.get(DcMotorEx.class, TurretMotorName);
        follower = (Follower) hardware_map.get(DcMotorEx.class, followerMotorName);
    }
// g
    public void periodic() {

        Pose robotPose = follower.pose();

        double robotX = robotPose.x();
        double robotY = robotPose.y();
        double robotHeading = robotPose.heading();

        double targetX = 80;
        double targetY = 91;

        double deltaX = targetX - robotX;
        double deltaY = targetY - robotY;

        double targetAngle = Math.atan2(deltaY, deltaX);

        telemetry.addData("Robot X", robotX);
        telemetry.addData("Robot Y", robotY);
        telemetry.addData("Robot Heading", robotHeading);
        telemetry.addData("Target Angle (Radians)", targetAngle);

        telemetry.update();
    }
}




