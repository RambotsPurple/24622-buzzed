package org.firstinspires.ftc.teamcode.opmode.auto.allianceAutos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.config.util.enums.Alliance;
import org.firstinspires.ftc.teamcode.opmode.auto.templateAutos.AltFourPieceAuto;
import org.firstinspires.ftc.teamcode.opmode.auto.templateAutos.FourPieceAuto;

@Autonomous(name = "AltBlue4")
public class AltBlue4 extends AltFourPieceAuto {
    @Override
    protected Alliance alliance() {
        return Alliance.BLUE;
    }
}