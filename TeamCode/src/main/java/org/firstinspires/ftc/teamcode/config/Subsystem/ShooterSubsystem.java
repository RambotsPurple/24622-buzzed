package org.firstinspires.ftc.teamcode.config.Subsystem;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.Range;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDFController;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.config.util.tools.constants;

public class ShooterSubsystem extends SubsystemBase {

    // Motor RPM; matches the 28 ticks/revolution used in rpmIncra.
    public static final double TICKS_PER_REV = 28.0;
    private double target;
    private VoltageSensor voltSensor;
    private volatile double volts;
    private ElapsedTime voltageTimer = new ElapsedTime();

    private boolean powThresh = false;
    private final DcMotorEx shooter1;
    // Tune these gains for RPM feedback and a normalized power output.
    private  PIDFController pidf = new PIDFController(constants.flyWheelPIDF);
    private boolean velocityControl = true;
    private double momentPow;
    private ElapsedTime powerTimer;
    private double lastTicks;

    public ShooterSubsystem(HardwareMap hw) {
        shooter1 = hw.get(DcMotorEx.class, "s");
        voltSensor  = hw.voltageSensor.iterator().next();
        volts = voltSensor.getVoltage();

        // Orientation for shooter
        shooter1.setDirection(DcMotor.Direction.REVERSE);
        shooter1.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

    }

    public void setPower(double power) {
        velocityControl = false;
        target = 0;
        pidf.reset();
        shooter1.setPower(power);
    }

    public void setVelocity(double rpm) {
        if (!Double.isFinite(rpm) || rpm < 0) {
            throw new IllegalArgumentException("Shooter RPM must be finite and nonnegative");
        }
        if (!velocityControl || target <= rpm) {
            pidf.reset();
        }
        target = rpm;
        velocityControl = true;
        if (rpm == 0) {
            shooter1.setPower(0);
        }
    }
    public double volCheck(){
        return volts;
    }
    public boolean thresh(){
        return powThresh;
    }
    public double getAmperage(){
        return shooter1.getCurrent(CurrentUnit.AMPS);
    }


    public double getVelocity() {
        double currentTicks = shooter1.getTargetPosition();
        long dt = powerTimer.nanoseconds();
        double vel =(dt > 0) ?((currentTicks - lastTicks) / dt)* (60.0 / TICKS_PER_REV): 0.0;
        lastTicks = currentTicks;
        return vel;
    }

    @Override
    public void periodic() {
        if (voltageTimer.nanoseconds() >= 2e+8) {
            volts = voltSensor.getVoltage();
            voltageTimer.reset();
        }

        //if(!powThresh && 12.5>=volts){
        //    pidf.setF(constants.flyWheelPIDF.f*12.9/volts);
        //    powThresh = true;
        //}
        if (!velocityControl) {
            return;
        }
        if (target <= 0) {
            powThresh = false;
            pidf.reset();
            shooter1.setPower(0);
            powerTimer.reset();
            return;
        }
        double power = pidf.calculate(getVelocity(), target);
        shooter1.setPower(Range.clip(power, 0.0, 1.0));
        powerTimer.reset();
    }

    public double getTarget() {
        return target;
    }

}
