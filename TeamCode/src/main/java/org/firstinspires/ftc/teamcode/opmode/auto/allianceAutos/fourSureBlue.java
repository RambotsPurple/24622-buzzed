package org.firstinspires.ftc.teamcode.opmode.auto.allianceAutos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.config.util.enums.Alliance;
import org.firstinspires.ftc.teamcode.opmode.auto.templateAutos.FourPieceAuto;
import org.firstinspires.ftc.teamcode.opmode.auto.templateAutos.fourSure;

@Autonomous(name = "blue4")
public class fourSureBlue extends fourSure {
    @Override
    protected Alliance alliance() {
        return Alliance.BLUE;
    }
}
