package org.firstinspires.ftc.teamcode.config.util.paths;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import org.firstinspires.ftc.teamcode.config.util.enums.Alliance;
import org.firstinspires.ftc.teamcode.config.util.tools.AlliancePoseFactory;

public class oppPath {
    private final Pose start;          // next to the hive
    private final Pose toStart;        // original start position
    private final Pose toStartControl1;
    private final Pose toStartControl2;
    private final Pose toBalls;
    private final Pose toBallsControl1;
    private final Pose toNextHive;
    private final Pose toNextHiveControl1;
    private final Pose toNextHiveControl2;
    private final Pose toPark;
    private final Pose parkControl1;

    public oppPath(Alliance alliance) {
        PoseFactory poseFactory = AlliancePoseFactory.forAlliance(alliance);

        start = poseFactory.of(61.4383, 131.5, 270);

        // Swings wide around the left side of the Red HIVE (x 46-48.6) on the way down
        toStart = poseFactory.of(56, 8, 90);
        toStartControl1 = poseFactory.of(20, 105, 0);
        toStartControl2 = poseFactory.of(20, 35, 0);

        toBalls = poseFactory.of(9.42, 8.5, 260);
        toBallsControl1 = poseFactory.of(20, 45, 0);

        // Runs up the left side (x ~ 30) clear of the hive
        toNextHive = poseFactory.of(61.4383, 131.5, 270);
        toNextHiveControl1 = poseFactory.of(25, 60, 0);
        toNextHiveControl2 = poseFactory.of(30, 100, 0);

        // Final park spot (same x = 10.6642 as path.pp.json's toPark, lowered to y = 115)
        toPark = poseFactory.of(10.6642, 115, 0);
        parkControl1 = poseFactory.of(74.6438, 106.9615, 0);

    }

    public Pose startPose() {
        return start;
    }

    public Path toStart() {
        return Paths.curve(start, toStartControl1, toStartControl2, toStart).linear(start, toStart);
    }

    public Path toBalls() {
        return Paths.curve(toStart, toBallsControl1, toBalls).linear(toStart, toBalls);
    }

    public Path toNextHive() {
        return Paths.curve(toBalls, toNextHiveControl1, toNextHiveControl2, toNextHive).linear(toBalls, toNextHive);
    }

    public Path toPark() {
        return Paths.line(toNextHive, toPark).linear(toNextHive, toPark);
    }
    public Path park() {
        return Paths.curve(start, parkControl1, toPark).linear(start, toPark);
    }
}
