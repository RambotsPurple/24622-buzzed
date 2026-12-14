package org.firstinspires.ftc.teamcode.config.util.paths;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import org.firstinspires.ftc.teamcode.config.util.enums.Alliance;

/** Shared eight route; blue mirrors the red poses and headings. */
public class resure {
    private final Pose start;
    private final Pose toBalls;
    private final Pose toBallsControl1;
    private final Pose toNextHiveStart;
    private final Pose toNextHive;
    private final Pose toNextHiveControl1;
    private final Pose toParkControl1;
    private final Pose toParkStart;
    private final Pose toPark;
    public resure(Alliance alliance) {
        PoseFactory poseFactory = AlliancePoseFactory.forAlliance(alliance);
        start = poseFactory.of(56, 4, 90);
        toBalls = poseFactory.of(12.69, 9, 265  );
        toBallsControl1 = poseFactory.of(36.8846, 33.4442, 0);
        toNextHiveStart =poseFactory.of(12.6947, 13.4, 260);
        toNextHive = poseFactory.of(56, 10, 90);
        toNextHiveControl1 = poseFactory.of(36.8837, 33.44,  0);
        toParkStart = poseFactory.of(61.4383, 131.5, 270);
        toPark = poseFactory.of(15.6642, 105.323, 0);
        toParkControl1 = poseFactory.of(17.7511, 39.7236, 0);

    }

    public Pose startPose() {
        return start;
    }

    public Path toBalls() {
        return Paths.curve(start, toBallsControl1, toBalls).linear(start, toBalls);
    }

    public Path toNextHive() {
        return Paths.curve(toNextHiveStart, toNextHiveControl1, toNextHive).linear(toNextHiveStart, toNextHive);
    }

    public Path toPark() {
        return Paths.curve(toParkStart, toParkControl1, toPark).linear(toParkStart, toPark);
    }
}