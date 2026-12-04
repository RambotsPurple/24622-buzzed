package org.firstinspires.ftc.teamcode.opmode.misc;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.config.Subsystem.DriveSubsystem;
@TeleOp(name = "test drive", group = "test")
public class driveTest extends OpMode {
    protected GamepadEx driver;
    private DriveSubsystem d;


    @Override
    public void init() {
        driver = new GamepadEx(gamepad1);
        d = new DriveSubsystem(hardwareMap);
    }

    @Override
    public void loop() {
        // set motor power based on user input
        d.drive(-driver.getLeftX(), -driver.getLeftY(),driver.getRightX());

        // reset the direction of the robot
        if(driver.getButton(GamepadKeys.Button.B))d.resetAngle();

        // Telemetry to check direction of the robot
        telemetry.addData("heading",d.imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES));
        telemetry.update();
    }

    public double inputsSq(){
        return 0.0;
    }
}

