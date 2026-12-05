package org.firstinspires.ftc.teamcode.opmode.auto.templateAutos;

import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.LambdaCommand;
import com.seattlesolvers.solverslib.command.ParallelRaceGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;
import com.seattlesolvers.solverslib.pedroCommand.FollowPathCommand;
import org.firstinspires.ftc.teamcode.config.Commands.Command.IntakeCommand;
import org.firstinspires.ftc.teamcode.config.Commands.CommandGroups.ShootSequence;
import org.firstinspires.ftc.teamcode.config.util.paths.solo;
import org.firstinspires.ftc.teamcode.config.util.templates.PedroAuto;
import org.firstinspires.ftc.teamcode.config.util.paths.eight;

import java.util.concurrent.TimeUnit;

/** Both alliances share the red routine's timing and shooter speeds. */
public abstract class soloAuto extends PedroAuto {
    @Override
    protected final Command createRoutine() {
        solo path = new solo(alliance());
        //robot.getFollower().setPose(solo.startPose().);
        return new SequentialCommandGroup(
                //new ShootSequence(robot.shooterSubsystem, robot.intakeSubsystem,
                //        robot.transferSubsystem, 2550),
                //new ParallelRaceGroup(
                new FollowPathCommand(robot.getFollower(), path.toBalls()),
                //new WaitCommand(3000)),
                //new FollowPathCommandRedundancy(robot.getFollower(), path.toBalls()),
                //new IntakeCommand(robot.intakeSubsystem, 1),
                //new WaitCommand(1500),
                //new IntakeCommand(robot.intakeSubsystem, 0),
                new FollowPathCommand(robot.getFollower(), path.toNextHive()),
                //new ShootSequence(robot.shooterSubsystem, robot.intakeSubsystem,
                //        robot.transferSubsystem, 2550),
                new FollowPathCommand(robot.getFollower(),path.toBalls2()),
                new FollowPathCommand(robot.getFollower(),path.backToHive()),
                new FollowPathCommand(robot.getFollower(), path.toPark())
        );
    }

}