package org.firstinspires.ftc.teamcode.Shooter;

import com.bylazar.configurables.annotations.Configurable;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;

@Configurable
public interface ShooterConstants {
    // public static double kVP = 400.0, kVI = 60.0, kVD = 30.0, kVF = 50.0;

//    double kNP = 1.0; //TODO: change Nectar P
//    double kNI = 0.0;
//    double kND = 0.0;
    double kNF = 0.0;
//    public static double kPP = 1.0; //TODO: change Pollen P
//    public static double kPI = 0.0;
//    public static double kPD = 0.0;
    double kPF = 0.0;
    double controllerPeriod = 0.02;

    //used for tests where we need a constant velocity
    double nectarConstantVelocity = -100.0;
    double pollenConstantVelocity = 100.0;
    double nectarConstantPower = -0.9;
    double pollenConstantPower = 0.7;

    double pollenStopIn = 0.05; //TODO: change all the mech stop positions
    double pollenStopOut = 0.3;

    double nectarStopIn = 0.5;
    double nectarStopOut = 0.3;

    double nectarThreshold = 6;
    double pollenThreshold = 10;

    double nectarShooterMax = 300.0;
    double nectarShooterMin = 0.0;
    double pollenShooterMax = 300.0;
    double pollenShooterMin = 0.0;

    double pollenBangBangTolerance = 4.0;
    double nectarBangBangTolerance = 4.0;
    double bangBangMult = 0.0;

}
