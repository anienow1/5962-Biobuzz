import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;

public class turret extends SubsystemBase {
    public final Follower follower;
    private final PoseFactory p = PoseFactory.degrees();
    private final Pose shootingPose;
Pose robotPose = follower.pose();

        telemetry.addData("position x",robotPose.x());
        telemetry.addData("position y",robotPose.y());
        telemetry.addData("position heading",robotPose.heading());
    }