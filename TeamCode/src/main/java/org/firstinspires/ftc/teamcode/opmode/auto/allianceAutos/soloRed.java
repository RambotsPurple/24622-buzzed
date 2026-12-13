package org.firstinspires.ftc.teamcode.opmode.auto.allianceAutos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import org.firstinspires.ftc.teamcode.config.util.enums.Alliance;
import org.firstinspires.ftc.teamcode.opmode.auto.templateAutos.StraightAuto;
import org.firstinspires.ftc.teamcode.opmode.auto.templateAutos.soloAuto;

@Autonomous(name = "soloRed")
@Disabled

public class soloRed extends soloAuto {
    @Override
    protected Alliance alliance() {
        return Alliance.RED;
    }
}