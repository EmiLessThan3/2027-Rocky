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

    double turretMaxAngle = 1.571;
    double turretMinAngle = -1.571;
    //previously 80

    double zeroOffsetRadians = 2.978;
    //169.7625

    double zeroOffsetDegrees = 170.6625;


    double turretThreshold = 0.0100;
    //0.0087
    //1.5

    public Pose2D redAudienceHive = new Pose2D(DistanceUnit.INCH, 13, -13, AngleUnit.DEGREES, 0);
    public Pose2D redScoringHive = new Pose2D(DistanceUnit.INCH, -13, -13, AngleUnit.DEGREES, 0);
    public Pose2D blueAudienceHive = new Pose2D(DistanceUnit.INCH, 13, 13, AngleUnit.DEGREES, 0);
    public Pose2D blueScoringHive = new Pose2D(DistanceUnit.INCH, -13, 13, AngleUnit.DEGREES, 0);

    double pollenPoseOffsetMagnitude = 0.0;
    double nectarPoseOffsetMagnitude = 0.0;
    double pollenPoseOffsetAngle = 0.0;
    double nectarPoseOffsetAngle = 0.0;

    double averageTurretOffsetMagnitude = 7.136086;

}
