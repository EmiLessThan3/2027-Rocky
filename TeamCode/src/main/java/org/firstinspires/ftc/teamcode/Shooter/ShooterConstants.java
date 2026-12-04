package org.firstinspires.ftc.teamcode.Shooter;

public interface ShooterConstants {
    // public static double kVP = 400.0, kVI = 60.0, kVD = 30.0, kVF = 50.0;

    double kNP = 100.0; //TODO: change Nectar P
    double kNI = 0.0;
    double kND = 0.0;
    double kNF = 0.0;
    double kPP = 100.0; //TODO: change Pollen P
    double kPI = 0.0;
    double kPD = 0.0;
    double kPF = 0.0;
    double controllerPeriod = 0.1;

    double nectarConstantVelocity = -100.0; //TODO: change Nectar constant velocity
    double pollenConstantVelocity = 10000.0; //TODO: Change Pollen constant velocity
    double nectarConstantPower = -0.9; //TODO: change Nectar constant Power
    double pollenConstantPower = 0.7; //TODO: Change Pollen constant Power

    double pollenStopIn = 0.05; //TODO: change all the mech stop positions
    double pollenStopOut = 0.3;

    double nectarStopIn = 0.5;
    double nectarStopOut = 0.3;

    double nectarThreshold = 10;
    double pollenThreshold = 10;

    double nectarShooterMax = 300.0;
    double nectarShooterMin = 0.0;
    double pollenShooterMax = 300.0;
    double pollenShooterMin = 0.0;

}
