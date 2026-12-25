package org.firstinspires.ftc.teamcode.config.Subsystem;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.Range;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDFController;

import org.firstinspires.ftc.teamcode.config.util.tools.constants;

public class TurretSubsystem extends SubsystemBase {
    private final DcMotorEx turret;
    private double pos;
    private boolean normalizng; // spin when over safety
    private boolean OTM;

    private PIDFController pidf = new PIDFController(constants.turretPIDF);



    public TurretSubsystem(HardwareMap hw) {
        turret = hw.get(DcMotorEx.class, "turret");
        turret.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        turret.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        normalizng = false;
    }
    public void resetPos(){

    }
    public void trackTo(double targ){

    }


    @Override
    public void periodic() {
        double target;
        if(!normalizng){

        }else{

        }
        double power = pidf.calculate(turret.getCurrentPosition(), target);
        turret.setPower(Range.clip(power, -1.0, 1.0));
    }

}
