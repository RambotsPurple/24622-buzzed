package org.firstinspires.ftc.teamcode.opmode.auto.templateAutos;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;
import com.seattlesolvers.solverslib.pedroCommand.FollowPathCommand;
import org.firstinspires.ftc.teamcode.config.Commands.Command.IntakeCommand;
import org.firstinspires.ftc.teamcode.config.Commands.CommandGroups.ShootSequence;
import org.firstinspires.ftc.teamcode.config.util.paths.eightAlt;
import org.firstinspires.ftc.teamcode.config.util.templates.PedroAuto;
import org.firstinspires.ftc.teamcode.config.util.paths.eightAlt;

public abstract class OppositeAudienceAuto extends PedroAuto{
    @Override
    protected final Command createRoutine(){
        eightAlt path  = new eightAlt(alliance());
        robot.getFollower().setPose(path.startPose());
        return new SequentialCommandGroup(
                new WaitCommand(10000),
                new ShootSequence(robot.shooterSubsystem, robot.intakeSubsystem,
                        robot.transferSubsystem, 2600),
                new WaitCommand(1000),
                new FollowPathCommand(robot.getFollower(), path.park())
        );
    }
}
