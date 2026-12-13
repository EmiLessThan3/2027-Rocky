package org.firstinspires.ftc.teamcode.Turret;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.math_utils.Angles;
import org.firstinspires.ftc.teamcode.math_utils.PIDController;
import org.firstinspires.ftc.teamcode.math_utils.PoseEstimator;
import org.firstinspires.ftc.teamcode.math_utils.Vector;

@Configurable
public class Turret implements TurretConstants{

    private final TurretIO io;
    private final TurretIO.TurretIOInputs inputs = new TurretIO.TurretIOInputs();
    public PIDController turretController;
    public double setPoint;
    public double error;
    public static double kP = 0.54;
    public static double kI = 0.0;
    public static double kD = 0.013;
    public static double staticFriction = 0.1;
    public Vector nectarAimVector = new Vector(0.0,0.0);
    public Vector pollenAimVector = new Vector(0.0,0.0);
    public Vector averageAimVector = new Vector(0.0,0.0);
    public Pose2D averageTurretCenter = new Pose2D(DistanceUnit.INCH,0.0,0.0, AngleUnit.DEGREES, 0.0);
    boolean isRed = false;

    public Turret(TurretIO io, boolean isRed){
        this.io = io;
        turretController = new PIDController(kP, kI, kD, 0.02);
        this.isRed = isRed;
    }

    public void periodic(){
        io.updateInputs(inputs);

        turretController.setPID(kP, kI, kD);

        this.error = Math.abs(setPoint - inputs.turretPositionRadiansClipped);

//        Pose2D pollenTurretCenter = new Pose2D(DistanceUnit.CM,
//                PoseEstimator.getPose().getX(DistanceUnit.CM) - ((pollenPoseOffsetMagnitude * Math.cos(pollenPoseOffsetAngle)) * Math.cos(PoseEstimator.getPose().getHeading(AngleUnit.RADIANS))),
//                PoseEstimator.getPose().getY(DistanceUnit.CM) - ((pollenPoseOffsetMagnitude * Math.sin(pollenPoseOffsetAngle)) * Math.sin(PoseEstimator.getPose().getHeading(AngleUnit.RADIANS))),
//                AngleUnit.RADIANS,
//                PoseEstimator.getPose().getHeading(AngleUnit.RADIANS)
//        );
//
//        Pose2D nectarTurretCenter = new Pose2D(DistanceUnit.CM,
//                PoseEstimator.getPose().getX(DistanceUnit.CM) - ((nectarPoseOffsetMagnitude * Math.cos(nectarPoseOffsetAngle)) * Math.cos(PoseEstimator.getPose().getHeading(AngleUnit.RADIANS))),
//                PoseEstimator.getPose().getY(DistanceUnit.CM) - ((nectarPoseOffsetMagnitude * Math.sin(nectarPoseOffsetAngle)) * Math.sin(PoseEstimator.getPose().getHeading(AngleUnit.RADIANS))),
//                AngleUnit.RADIANS,
//                PoseEstimator.getPose().getHeading(AngleUnit.RADIANS)
//        );

        averageTurretCenter = new Pose2D(DistanceUnit.CM,
                PoseEstimator.getPose().getX(DistanceUnit.CM) - (averageTurretOffsetMagnitude * Math.cos(PoseEstimator.getPose().getHeading(AngleUnit.RADIANS))),
                PoseEstimator.getPose().getY(DistanceUnit.CM) - (averageTurretOffsetMagnitude * Math.sin(PoseEstimator.getPose().getHeading(AngleUnit.RADIANS))),
                AngleUnit.RADIANS,
                PoseEstimator.getPose().getHeading(AngleUnit.RADIANS)
        );

        if(PoseEstimator.getPose().getX(DistanceUnit.INCH) > 0){

            if(isRed){

//                nectarAimVector = new Vector((nectarTurretCenter.getX(DistanceUnit.INCH) - TurretConstants.redAudienceHive.getX(DistanceUnit.INCH)),
//                        (nectarTurretCenter.getY(DistanceUnit.INCH) - TurretConstants.redAudienceHive.getY(DistanceUnit.INCH)));
//
//                pollenAimVector = new Vector((pollenTurretCenter.getX(DistanceUnit.INCH) - TurretConstants.redAudienceHive.getX(DistanceUnit.INCH)),
//                        (pollenTurretCenter.getY(DistanceUnit.INCH) - TurretConstants.redAudienceHive.getY(DistanceUnit.INCH)));
//
                averageAimVector = new Vector((redAudienceHive.getX(DistanceUnit.INCH) - averageTurretCenter.getX(DistanceUnit.INCH)),
                        (redAudienceHive.getY(DistanceUnit.INCH) - averageTurretCenter.getY(DistanceUnit.INCH)));

            }else{

//                nectarAimVector = new Vector((nectarTurretCenter.getX(DistanceUnit.INCH) - TurretConstants.blueAudienceHive.getX(DistanceUnit.INCH)),
//                        (nectarTurretCenter.getY(DistanceUnit.INCH) - TurretConstants.blueAudienceHive.getY(DistanceUnit.INCH)));
//
//                pollenAimVector = new Vector((pollenTurretCenter.getX(DistanceUnit.INCH) - TurretConstants.blueAudienceHive.getX(DistanceUnit.INCH)),
//                        (pollenTurretCenter.getY(DistanceUnit.INCH) - TurretConstants.blueAudienceHive.getY(DistanceUnit.INCH)));

                averageAimVector = new Vector((blueAudienceHive.getX(DistanceUnit.INCH) - averageTurretCenter.getX(DistanceUnit.INCH)),
                        (blueAudienceHive.getY(DistanceUnit.INCH) - averageTurretCenter.getY(DistanceUnit.INCH)));


            }


        }else{

            if(isRed) {
//                nectarAimVector = new Vector((nectarTurretCenter.getX(DistanceUnit.INCH) - TurretConstants.redScoringHive.getX(DistanceUnit.INCH)),
//                        (nectarTurretCenter.getY(DistanceUnit.INCH) - TurretConstants.redScoringHive.getY(DistanceUnit.INCH)));
//
//                pollenAimVector = new Vector((pollenTurretCenter.getX(DistanceUnit.INCH) - TurretConstants.redScoringHive.getX(DistanceUnit.INCH)),
//                        (pollenTurretCenter.getY(DistanceUnit.INCH) - TurretConstants.redScoringHive.getY(DistanceUnit.INCH)));

                averageAimVector = new Vector((redScoringHive.getX(DistanceUnit.INCH) - averageTurretCenter.getX(DistanceUnit.INCH)),
                        (redScoringHive.getY(DistanceUnit.INCH) - averageTurretCenter.getY(DistanceUnit.INCH)));

            }else{

//                nectarAimVector = new Vector((nectarTurretCenter.getX(DistanceUnit.INCH) - TurretConstants.blueScoringHive.getX(DistanceUnit.INCH)),
//                        (nectarTurretCenter.getY(DistanceUnit.INCH) - TurretConstants.blueScoringHive.getY(DistanceUnit.INCH)));
//
//                pollenAimVector = new Vector((pollenTurretCenter.getX(DistanceUnit.INCH) - TurretConstants.blueScoringHive.getX(DistanceUnit.INCH)),
//                        (pollenTurretCenter.getY(DistanceUnit.INCH) - TurretConstants.blueScoringHive.getY(DistanceUnit.INCH)));

                averageAimVector = new Vector((blueScoringHive.getX(DistanceUnit.INCH) - averageTurretCenter.getX(DistanceUnit.INCH)),
                        (blueScoringHive.getY(DistanceUnit.INCH) - averageTurretCenter.getY(DistanceUnit.INCH)));

            }

        }

        double PIDOutput = turretController.calculate(inputs.turretPositionRadiansClipped, setPoint);
        double FF = Math.signum(setPoint - inputs.turretPositionRadiansClipped) * staticFriction;
        double clippedValue = Range.clip(PIDOutput + FF, turretMin, turretMax);

        if(this.error > turretThreshold) {
            io.setTurretPower(clippedValue);
        }else{
            io.setTurretPower(0.0);
            turretController.reset();
        }

    }

    public void setTurretSetpoint(double setPoint){
        this.setPoint = setPoint;
    }

    public double getTurretSetpoint(){
        return turretController.getSetpoint();
    }

    public double getTurretError(){
        return error;
    }

    public void turretAutoAim() {
        double angle = Angles.clipRadians(
                averageAimVector.angle()
                        - PoseEstimator.getPose().getHeading(AngleUnit.RADIANS)
                            );

        double clippedAngle = Range.clip(-angle, turretMinAngle, turretMaxAngle);
        setTurretSetpoint(clippedAngle);
    }

    public void setVariableTurretPower(double power){
        io.setTurretPower(power);
    }

    public double getTurretPosition(AngleUnit angleUnit){
        if(angleUnit == AngleUnit.DEGREES){
            return inputs.turretPositionDegrees;
        }else{
            return inputs.turretPositionRadians;
        }
    }

    public double getRawTurretPosition(AngleUnit angleUnit){
        if (angleUnit == AngleUnit.DEGREES){
            return inputs.rawTurretPositionDegrees;
        }else{
            return inputs.rawTurretPositionRadians;
        }
    }

    public double getClippedPosition(AngleUnit angleUnit){
        if (angleUnit == AngleUnit.DEGREES) {
            return inputs.turretPositionDegreesClipped;
        }else{
            return inputs.turretPositionRadiansClipped;

        }
    }

    public Pose2D getTurretCenter(){
        return averageTurretCenter;
    }

    public Vector getAverageAimVector(){
        return averageAimVector;
    }

    public double getDistanceFromHive(){
        return averageAimVector.magnitude();
    }

    public double getTurretPower(){
        return inputs.turretPower;
    }

    public Command commandTurretAutoAim () {
        return Command.build()
                .setStart(this::turretAutoAim)
                .setDone(() ->
                        Math.abs(setPoint - inputs.turretPositionRadiansClipped) < turretThreshold
                )
                .requiring(this);
    }

    public Command commandTurretSetpoint (double angleDeg) {
        return Command.build()
                .setStart(() ->
                        setTurretSetpoint(Math.toRadians(angleDeg))
                )
//                .setDone(() ->
//                        Math.abs(setPoint - inputs.turretPositionRadiansClipped) < turretThreshold
//                )
                .requiring(this);
    }


    public void setAlliance(boolean isRed){
        this.isRed = isRed;
    }


}
