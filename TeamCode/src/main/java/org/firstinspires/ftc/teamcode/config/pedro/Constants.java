package org.firstinspires.ftc.teamcode.config.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {
    public static Follower create(HardwareMap h) {
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }

    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("lf");
        c.frontRightName.set("rf");
        c.backLeftName.set("lb");
        c.backRightName.set("rb");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });

    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(-4.4008242990088275);
        c.yPodOffset.set(-2.531744589017132);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.27071768130781165);
                Controller secondaryTranslationalForward = Controller.proportional(0.10002294953356672);
                Controller primaryTranslationalLateral = Controller.proportional(0.3930602905014003);
                Controller secondaryTranslationalLateral = Controller.proportional(0.14522527457587306);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.01679086647348607));
                c.brake.set(Controller.proportionalFeedforward(0.01427223650246316));

                c.headingFeedback.set(Controller.proportional(3.5246432549552));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.052171234311430024, 0.0031363854018018485));

                c.linearBrakeCoefficients.set(Matrix.diag(0.0050186971705722064, 0.027264272523589133));
                c.quadraticBrakeCoefficients.set(Matrix.diag(3.419858969130457E-4, -2.4979519133643495E-4));

                c.maxAchievableForwardVelocity.set(62.90337432677286);
                c.maxAchievableStrafeVelocity.set(53.14881003778193);
                c.naturalForwardDeceleration.set(32.42581600356909);
                c.naturalStrafeDeceleration.set(64.05330211415423);
            });
}