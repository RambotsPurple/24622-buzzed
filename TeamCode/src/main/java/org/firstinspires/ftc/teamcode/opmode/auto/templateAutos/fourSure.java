package org.firstinspires.ftc.teamcode.opmode.auto.templateAutos;

import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;
import com.seattlesolvers.solverslib.pedroCommand.FollowPathCommand;

import org.firstinspires.ftc.teamcode.config.Commands.Command.IntakeCommand;
import org.firstinspires.ftc.teamcode.config.Commands.CommandGroups.ShootSequence;
import org.firstinspires.ftc.teamcode.config.util.enums.Alliance;
import org.firstinspires.ftc.teamcode.config.util.paths.eightAlt;
import org.firstinspires.ftc.teamcode.config.util.paths.resure;
import org.firstinspires.ftc.teamcode.config.util.templates.PedroAuto;

public abstract class fourSure extends PedroAuto {

    @Override
    protected final Command createRoutine(){
        resure path  = new resure(alliance());
        robot.getFollower().setPose(path.startPose());
        return new SequentialCommandGroup(
                new ShootSequence(robot.shooterSubsystem, robot.intakeSubsystem,
                        robot.transferSubsystem, 2675),//shoot intial preload
                new FollowPathCommand(robot.getFollower(), path.toBalls()),
                new IntakeCommand(robot.intakeSubsystem, 1),
                new WaitCommand(1500),
                new IntakeCommand(robot.intakeSubsystem, 0),
                new FollowPathCommand(robot.getFollower(), path.toNextHive()),
                new ShootSequence(robot.shooterSubsystem, robot.intakeSubsystem,
                             robot.transferSubsystem, 2675),//shoot on opposite side
                new FollowPathCommand(robot.getFollower(), path.toPark())

        );
    }
}
