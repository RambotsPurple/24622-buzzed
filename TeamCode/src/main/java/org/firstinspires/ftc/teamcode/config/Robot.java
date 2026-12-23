package org.firstinspires.ftc.teamcode.config;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.Range;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.button.Trigger;
import com.seattlesolvers.solverslib.controller.PDController;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.config.Commands.Command.IntakeCommand;
import org.firstinspires.ftc.teamcode.config.Commands.Command.SetShooterVelocityCommand;
import org.firstinspires.ftc.teamcode.config.Commands.CommandGroups.OutputCommandGroup;
import org.firstinspires.ftc.teamcode.config.Subsystem.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.config.Subsystem.ShooterSubsystem;
import org.firstinspires.ftc.teamcode.config.Subsystem.TransferSubsystem;
import org.firstinspires.ftc.teamcode.config.pedro.Constants;
import org.firstinspires.ftc.teamcode.config.util.telemetryManager;
import org.firstinspires.ftc.teamcode.config.util.tools.constants;
import org.firstinspires.ftc.teamcode.config.util.enums.Alliance;
import org.firstinspires.ftc.teamcode.config.util.enums.statesOLD;
import java.util.List;

@Configurable
public class Robot {
    public static double turnP = 0.032;
    public static double turnD = 0.000;

    public final ShooterSubsystem shooterSubsystem;
    public final IntakeSubsystem intakeSubsystem;
    public final TransferSubsystem transferSubsystem;

    private final Follower follower;
    private final Alliance alliance;
    private final List<LynxModule> allHubs;

    private telemetryManager telemetryManager;
    private final CommandScheduler scheduler = CommandScheduler.getInstance();
    private GamepadEx driver;
    private GamepadEx operator;
    private final PDController turnPD = new PDController(turnP, turnD);
    private  double targTelem =0.0;
    private enum modes{auto,tele};
    private modes mode;
    protected statesOLD state;


    public Robot(HardwareMap hardwareMap, Alliance alliance, Telemetry telemetry) {
        this.alliance = alliance;
        mode = modes.auto;
        allHubs = hardwareMap.getAll(LynxModule.class);
        for (LynxModule hub : allHubs) {
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.MANUAL);
        }

        bulk();

        telemetryManager = new telemetryManager(telemetry);
        follower = Constants.create(hardwareMap);
        shooterSubsystem = new ShooterSubsystem(hardwareMap);
        intakeSubsystem = new IntakeSubsystem(hardwareMap);
        transferSubsystem = new TransferSubsystem(hardwareMap);
        scheduler.registerSubsystem(shooterSubsystem, intakeSubsystem, transferSubsystem);
    }
    public Robot(HardwareMap hardwareMap, Alliance alliance, Gamepad driver,
                 Gamepad operator, Telemetry telemetry) {

        this(hardwareMap, alliance, telemetry);
        this.driver = new GamepadEx(driver);
        this.operator = new GamepadEx(operator);
        this.mode = modes.tele;

        setState(statesOLD.MANUAL);
    }
    private void setState(statesOLD states) {
        this.state = states;
    }
    public Follower getFollower() {
        return follower;
    }

    public Alliance getAlliance() {
        return alliance;
    }

    public void bulk() {
        for (LynxModule hub : allHubs) {
            hub.clearBulkCache();
        }
    }
    public void tStart() {telemetryManager.getLoopTimer().reset();}

    /** Teleop owns its scheduler loop; autonomous uses CommandOpMode's scheduler. */
    public void tPeriodic() {
        bulk();
        drive();
        scheduler.run();
        telemetryManager.updateTelemetry(targTelem,alliance,follower.pose().x(),
                follower.pose().y(), follower.pose().heading(), shooterSubsystem.getVelocity(),  shooterSubsystem.getTarget());
    }//end of tPeriodic

    // adding a auto lock with odom,later will introduce LL EKF fusion
    public void drive(){

        double rot = switch (state) {
            case LOCKED -> turnTo();
            case MANUAL -> -driver.getRightX();
        };

        follower.manual(ManualDrive.fieldCentric(
                driver.getLeftY(), -driver.getLeftX(),rot,
                follower.pose().heading()));
        follower.update();
    }

    public double turnTo(){
        turnPD.setP(turnP);
        turnPD.setD(turnD);
        //fetch odoedemtry
        double targ;
        double heading = Math.toDegrees(follower.pose().heading());
        double x = follower.pose().x() ;
        double y = follower.pose().y();
        boolean middleOver = y>71;
        //error away from the hive
        double eX =0;
        double eY=0;


        if(middleOver){ // handle cases when the robot crosses the field
            //Audiance side
            //if(!alliance.equals(Alliance.BLUE)){
            //    eX = constants.BlueLeft[0] - x;
            //    eY = constants.BlueLeft[1] - y;
            //}else{
                eX = constants.redLeft[0] - x;
                eY = constants.redLeft[1] - y;
            //}
        }else{
            //Opp Audiance side
            //if(alliance.equals(Alliance.BLUE)){
            //    eX = constants.BlueRight[0] - x;
            //    eY = constants.BlueRight[1] - y;
            //}else{
                eX = constants.redRight[0] - x;
                eY = constants.redRight[1] - y;
            //}
        }//end of opp audiance
        targ = Math.toDegrees(Math.atan2(eY,eX));
        targ = (targ < 0)? targ +360: targ; //normalize targeting angle
        targTelem = targ;

        if((heading > targ+1) || (heading < targ-1)){ // +/- 1 degree target tolerence
            double power = turnPD.calculate(heading, targ);
            return Range.clip(power, -1.0, 1.0);// limit power to avoid edge cases
        }//end of if

        return 0;
    }
    public void tele() {

        new Trigger(() -> driver.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER) > 0)
                .whenActive(new IntakeCommand(intakeSubsystem,1))
                .whenInactive(new IntakeCommand(intakeSubsystem, 0));
        new Trigger(() -> driver.getTrigger(GamepadKeys.Trigger.LEFT_TRIGGER) > 0)
                .whenActive(new IntakeCommand(intakeSubsystem, -1))
                .whenInactive(new IntakeCommand(intakeSubsystem, 0));

        operator.getGamepadButton(GamepadKeys.Button.X)
                .whenActive(new SetShooterVelocityCommand(shooterSubsystem, 0));
        new Trigger(() -> operator.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER) > 0)
                .whenActive(new OutputCommandGroup(intakeSubsystem, transferSubsystem, 1))
                .whenInactive(new OutputCommandGroup(intakeSubsystem, transferSubsystem, 0));
        new Trigger(() -> operator.getTrigger(GamepadKeys.Trigger.LEFT_TRIGGER) > 0)
                .whenActive(new OutputCommandGroup(intakeSubsystem, transferSubsystem, -0.8))
                .whenInactive(new OutputCommandGroup(intakeSubsystem, transferSubsystem, 0));

        operator.getGamepadButton(GamepadKeys.Button.A).toggleWhenActive(
                new SetShooterVelocityCommand(shooterSubsystem, 2550),
                new SetShooterVelocityCommand(shooterSubsystem, 0));
        operator.getGamepadButton(GamepadKeys.Button.B).toggleWhenActive(
                new SetShooterVelocityCommand(shooterSubsystem, 2600),
                new SetShooterVelocityCommand(shooterSubsystem, 0));
        // idle speed
        operator.getGamepadButton(GamepadKeys.Button.X).toggleWhenActive(
                new SetShooterVelocityCommand(shooterSubsystem, 1000),
                new SetShooterVelocityCommand(shooterSubsystem, 0));

        driver.getGamepadButton(GamepadKeys.Button.DPAD_UP).whenActive(
                new InstantCommand(() -> follower.setPose(follower.pose().withHeading(0))));
        driver.getGamepadButton(GamepadKeys.Button.DPAD_DOWN).whenActive(
                alliance  == Alliance.BLUE?
                        new ParallelCommandGroup(
                                new InstantCommand(() -> follower.setPose(follower.pose().withHeading(0))),
                                new InstantCommand(() -> follower.setPose(follower.pose().withX(137))),
                                new InstantCommand(() -> follower.setPose(follower.pose().withY(8.17)))
                        ): new ParallelCommandGroup(
                        new InstantCommand(() -> follower.setPose(follower.pose().withHeading(0))),
                        new InstantCommand(() -> follower.setPose(follower.pose().withX(8.17))),
                        new InstantCommand(() -> follower.setPose(follower.pose().withY(8.17))
                        )
                )
        );





        driver.getGamepadButton(GamepadKeys.Button.A).whenActive(
                new InstantCommand(() -> intakeSubsystem.run(-.2)
                ));

        driver.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER).toggleWhenActive(
                new InstantCommand(() -> setState(statesOLD.LOCKED)),
                new InstantCommand(() -> setState(statesOLD.MANUAL))
        );


    }


    /** Call after cancelling commands so interrupted commands cannot restart motors. */
    public void stop() {
        follower.stop();
        shooterSubsystem.setVelocity(0);
        intakeSubsystem.stop();
        transferSubsystem.setPower(0);
        for (LynxModule hub : allHubs) {
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.AUTO);
        }
    }
}
