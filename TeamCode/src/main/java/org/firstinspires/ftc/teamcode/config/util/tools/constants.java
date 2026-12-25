package org.firstinspires.ftc.teamcode.config.util.tools;

import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.seattlesolvers.solverslib.controller.PDController;


public class constants {
    public static final double TICKS_PER_REV = 28.0;

    public static final double[] redRight= new double[]{58.5,55};
    public static final double[] redLeft= new double[]{57,93};
    public static final double[] BlueRight= new double[]{82,55};
    public static final double[] BlueLeft= new double[]{82,93};
    public static final PIDFCoefficients flyWheelPIDF = new PIDFCoefficients(0.0008200  , 0, 0, .0003050);


    /*
        Turret const
     */
    //    note dont use i term please, could cause integral wind up
    public static final PIDFCoefficients turretPIDF = new PIDFCoefficients(0,0,0,0);
    public static final double turrtMaxDisplacement = 0;



}

