package org.firstinspires.ftc.teamcode.Turret;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;

public interface TurretConstants {

    double encoderTicksToDegrees = 1.0; //TODO: change turret encoder ticks conversion
//    double kP = 1.0;
//    double kI = 0.0;
//    double kD = 0.0;

    double turretMax = 0.5;
    double turretMin = -0.5;

    double turretMaxAngle = 80.0;
    double turretMinAngle = -80.0;

    double zeroOffset = 169.7625;

    double turretThreshold = 1.5;

    public Pose2D audienceHive = new Pose2D(DistanceUnit.CM, 35, -30, AngleUnit.DEGREES, 0);
    public Pose2D scoringHive = new Pose2D(DistanceUnit.CM, -35, -30, AngleUnit.DEGREES, 0);
    public Pose2D audienceHiveBlue = new Pose2D(DistanceUnit.CM, 35, -30, AngleUnit.DEGREES, 0);
    public Pose2D scoringHiveBlue = new Pose2D(DistanceUnit.CM, -35, -30, AngleUnit.DEGREES, 0);

    double pollenPoseOffsetMagnitude = 0.0;
    double nectarPoseOffsetMagnitude = 0.0;
    double pollenPoseOffsetAngle = 0.0;
    double nectarPoseOffsetAngle = 0.0;

    double averageTurretOffsetMagnitude = 7.136086;

}
