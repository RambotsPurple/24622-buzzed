package org.firstinspires.ftc.teamcode.opmode.misc;

import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

import java.util.List;

@TeleOp(name = "rpm")
public class RPM extends OpMode {

    private MotorEx sl;
    private DcMotorEx s;
    private List<LynxModule> allHubs;
    private GamepadEx g;

    private double selected = 3000;

    private static final double[] GAIN_STEPS = {
            1000,
            100,
            10
    };

    private int i = 0;

    @Override
    public void init() {
        sl = new MotorEx(hardwareMap, "s", Motor.GoBILDA.BARE);

        sl.stopAndResetEncoder();
        sl.setRunMode(MotorEx.RunMode.VelocityControl);
        sl.setZeroPowerBehavior(MotorEx.ZeroPowerBehavior.FLOAT);

        s = sl.motorEx;

        g = new GamepadEx(gamepad1);

        allHubs = hardwareMap.getAll(LynxModule.class);

        for (LynxModule hub : allHubs) {
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.MANUAL);
        }

        s.setVelocity(0);
    }

    @Override
    public void loop() {

        if (g.wasJustPressed(GamepadKeys.Button.DPAD_UP)) {
            selected += GAIN_STEPS[i];
        }

        if (g.wasJustPressed(GamepadKeys.Button.DPAD_DOWN)) {
            selected -= GAIN_STEPS[i];
        }

        if (g.wasJustPressed(GamepadKeys.Button.DPAD_LEFT)) {
            i = Math.min(i + 1, GAIN_STEPS.length - 1);
        }

        if (g.wasJustPressed(GamepadKeys.Button.DPAD_RIGHT)) {
            i = Math.max(i - 1, 0);
        }

        if (g.wasJustPressed(GamepadKeys.Button.A)) {
            double vel = selected * 28 / 60.0;
            sl.setVelocity(vel);
        }

        if (g.wasJustPressed(GamepadKeys.Button.B)) {
            sl.setVelocity(0);
        }

        // Telemetry
        telemetry.addData("Selected RPM", selected);
        telemetry.addData("Current RPM", (sl.getVelocity() * 60) / 28);
        telemetry.addData("Step Size", GAIN_STEPS[i]);
        telemetry.addData("Motor Power", sl.get());
        telemetry.update();

        for (LynxModule hub : allHubs) {
            hub.clearBulkCache();
        }
    }
}