package org.firstinspires.ftc.teamcode.nordicStorm.subsystems;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.arcrobotics.ftclib.command.SubsystemBase;
import com.pedropathing.api.PoseFactory;


public class Turret extends SubsystemBase {

    private final Follower follower;
    public final PoseFactory factory =PoseFactory.degrees();


    public Turret(Follower follower) {
        this.follower = follower;
    }

    @Override
    public void periodic() {

        Pose robotPose = follower.pose();

        double robotX = robotPose.x();
        double robotY = robotPose.y();
        double robotHeading = robotPose.heading();

        // 1. Target coordinates
        double targetX = 80;
        double targetY = 91;

        // 2. Delta calculations GO HERE
        double deltaX = targetX - robotX;
        double deltaY = targetY - robotY;

        // 3. Calculate target angle
        double targetAngle = Math.atan2(deltaY, deltaX);

        // 4. Telemetry
        telemetry.addData("Robot X", robotX);
        telemetry.addData("Robot Y", robotY);
        telemetry.addData("Robot Heading", robotHeading);
        telemetry.addData("Delta X", deltaX);
        telemetry.addData("Delta Y", deltaY);
        telemetry.addData("Target Angle (Radians)", targetAngle);

        telemetry.update();
    }
}

