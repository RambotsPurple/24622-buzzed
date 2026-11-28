package org.firstinspires.ftc.teamcode.opmode.auto.allianceAutos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.config.util.enums.Alliance;
import org.firstinspires.ftc.teamcode.opmode.auto.templateAutos.OppositeAudienceAuto;
import org.firstinspires.ftc.teamcode.opmode.auto.templateAutos.StraightAuto;

@Autonomous(name = "oppAudienceBlue")
public class oppAudienceBlue extends OppositeAudienceAuto {
    @Override
    protected Alliance alliance() {
        return Alliance.BLUE;
    }
}