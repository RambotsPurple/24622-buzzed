package org.firstinspires.ftc.teamcode.opmode.auto.allianceAutos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.config.util.enums.Alliance;
import org.firstinspires.ftc.teamcode.opmode.auto.templateAutos.OppositeAudienceAuto;
import org.firstinspires.ftc.teamcode.opmode.auto.templateAutos.StraightAuto;

@Autonomous(name = "oppAudienceRed")
public class oppAudienceRed extends OppositeAudienceAuto {
    @Override
    protected Alliance alliance() {
        return Alliance.RED;
    }
}