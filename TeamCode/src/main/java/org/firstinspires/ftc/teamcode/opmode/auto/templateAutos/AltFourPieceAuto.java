package org.firstinspires.ftc.teamcode.opmode.auto.templateAutos;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;
import com.seattlesolvers.solverslib.pedroCommand.FollowPathCommand;
import org.firstinspires.ftc.teamcode.config.Commands.Command.IntakeCommand;
import org.firstinspires.ftc.teamcode.config.Commands.CommandGroups.ShootSequence;
import org.firstinspires.ftc.teamcode.config.util.paths.eightAlt;
import org.firstinspires.ftc.teamcode.config.util.templates.PedroAuto;
import org.firstinspires.ftc.teamcode.config.util.paths.eightAlt;
public abstract class AltFourPieceAuto extends PedroAuto{
    @Override

    protected final Command createRoutine(){
        eightAlt path  = new eightAlt(alliance());
        robot.getFollower().setPose(path.startPose());
        return new SequentialCommandGroup(
                new FollowPathCommand(robot.getFollower(), path.toStart()),
                new ShootSequence(robot.shooterSubsystem, robot.intakeSubsystem,
                        robot.transferSubsystem, 2650),
                new FollowPathCommand(robot.getFollower(), path.toBalls()),
                new IntakeCommand(robot.intakeSubsystem, 1),
                new WaitCommand(1500),
                new IntakeCommand(robot.intakeSubsystem, 0),
                new FollowPathCommand(robot.getFollower(), path.toNextHive()),
                new ShootSequence(robot.shooterSubsystem, robot.intakeSubsystem,
                        robot.transferSubsystem, 2650),
                new FollowPathCommand(robot.getFollower(), path.toPark())
        );
    }
}
