package org.firstinspires.ftc.teamcode.opmode.auto.templateAutos;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;
import com.seattlesolvers.solverslib.pedroCommand.FollowPathCommand;

import org.firstinspires.ftc.teamcode.config.Commands.CommandGroups.ShootSequence;
import org.firstinspires.ftc.teamcode.config.util.paths.oppPath;
import org.firstinspires.ftc.teamcode.config.util.templates.PedroAuto;

public abstract class OppositeAudienceAuto extends PedroAuto{
    @Override
    protected final Command createRoutine(){
        oppPath path  = new oppPath(alliance());
        robot.getFollower().setPose(path.startPose());
        return new SequentialCommandGroup(
                new WaitCommand(8000),
                new ShootSequence(robot.shooterSubsystem, robot.intakeSubsystem,
                        robot.transferSubsystem, 2580),
                new WaitCommand(1000),
                new FollowPathCommand(robot.getFollower(), path.park())
        );
    }
}
