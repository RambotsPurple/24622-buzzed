package org.firstinspires.ftc.teamcode.config.util;

import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.config.Robot;
import org.firstinspires.ftc.teamcode.config.util.enums.Alliance;

public class telemetryManager {
    private final Telemetry telemetry;
    private final ElapsedTime loopTimer = new ElapsedTime();

    private final TelemetryManager panels;

    public telemetryManager(Telemetry telemetry){
        panels = PanelsTelemetry.INSTANCE.getTelemetry();
        this.telemetry = telemetry;
    }
    public void panelsTelem(double targTelem,double heading){
        panels.addData("heading", heading);
        panels.addData("target",targTelem );
    }

    public void hubTelem(double targTelem, Alliance alliance,double X, double Y,double heading,
    double vel, double target){
        telemetry.addLine("--------------------DriveTrain--------------------");
        telemetry.addData("target", targTelem);
        telemetry.addData("target", targTelem);
        telemetry.addData("Alliance", alliance);
        telemetry.addData("x", X);
        telemetry.addData("y", Y);
        telemetry.addData("heading", heading);
        telemetry.addLine("--------------------Subsystem--------------------");
        telemetry.addData("Shooter RPM (actual / target)", "%.0f / %.0f",
                vel, target);
        //telemetry.addLine("--------------------Electrical and Timing--------------------");
        //telemetry.addData("Fly-wheel-Amperage", "%.2f A",shooterSubsystem.getAmperage());
        //telemetry.addData("Transfer-Amperage", "%.2f A",transferSubsystem.getAmperage());
        ////telemetry.addData("Intake-Amperage", "%.2f A",intakeSubsystem.getAmperage());
        //telemetry.addData("flywheel-volts", "%.2f A",shooterSubsystem.volCheck());
        //telemetry.addData("thresh?: " ,shooterSubsystem.thresh());

        telemetry.addData("Loop (ms)", "%.1f", loopTimer.milliseconds());

    }
    public ElapsedTime getLoopTimer(){
        return loopTimer;
    }


    public void   updateTelemetry(double targTelem, Alliance alliance, double X, double Y,double heading, double vel, double target) {
        hubTelem(targTelem,alliance,X,Y,heading,vel,target);
        panelsTelem(targTelem,heading);
        loopTimer.reset();
        panels.update(telemetry);
        telemetry.update();
    }
}
