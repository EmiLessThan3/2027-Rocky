package org.firstinspires.ftc.teamcode.Turret;

import com.bylazar.configurables.annotations.Configurable;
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
    public static double kP = 0.011;
    public static double kI = 0.002;
    public static double kD = 0.0005;
    public static double staticFriction = 0.045;
    public Vector nectarAimVector = new Vector(0.0,0.0);
    public Vector pollenAimVector = new Vector(0.0,0.0);
    public Vector averageAimVector = new Vector(0.0,0.0);
    boolean isRed = false;

    public Turret(TurretIO io, boolean isRed){
        this.io = io;
        turretController = new PIDController(kP, kI, kD, 0.02);
        this.isRed = isRed;
    }

    public void periodic(){
        io.updateInputs(inputs);

        this.error = Math.abs(setPoint - inputs.turretPositionClipped);

        Pose2D pollenTurretCenter = new Pose2D(DistanceUnit.CM,
                PoseEstimator.getPose().getX(DistanceUnit.CM) - ((pollenPoseOffsetMagnitude * Math.cos(pollenPoseOffsetAngle)) * Math.cos(PoseEstimator.getPose().getHeading(AngleUnit.RADIANS))),
                PoseEstimator.getPose().getY(DistanceUnit.CM) - ((pollenPoseOffsetMagnitude * Math.sin(pollenPoseOffsetAngle)) * Math.sin(PoseEstimator.getPose().getHeading(AngleUnit.RADIANS))),
                AngleUnit.RADIANS,
                PoseEstimator.getPose().getHeading(AngleUnit.RADIANS)
        );

        Pose2D nectarTurretCenter = new Pose2D(DistanceUnit.CM,
                PoseEstimator.getPose().getX(DistanceUnit.CM) - ((nectarPoseOffsetMagnitude * Math.cos(nectarPoseOffsetAngle)) * Math.cos(PoseEstimator.getPose().getHeading(AngleUnit.RADIANS))),
                PoseEstimator.getPose().getY(DistanceUnit.CM) - ((nectarPoseOffsetMagnitude * Math.sin(nectarPoseOffsetAngle)) * Math.sin(PoseEstimator.getPose().getHeading(AngleUnit.RADIANS))),
                AngleUnit.RADIANS,
                PoseEstimator.getPose().getHeading(AngleUnit.RADIANS)
        );

        Pose2D averageTurretCenter = new Pose2D(DistanceUnit.CM,
                PoseEstimator.getPose().getX(DistanceUnit.CM) - (averageTurretOffsetMagnitude * Math.cos(PoseEstimator.getPose().getHeading(AngleUnit.RADIANS))),
                PoseEstimator.getPose().getY(DistanceUnit.CM) - (averageTurretOffsetMagnitude * Math.sin(PoseEstimator.getPose().getHeading(AngleUnit.RADIANS))),
                AngleUnit.RADIANS,
                PoseEstimator.getPose().getHeading(AngleUnit.RADIANS)
        );

        if(PoseEstimator.getPose().getX(DistanceUnit.INCH) > 0){

            if(isRed){

                nectarAimVector = new Vector((nectarTurretCenter.getX(DistanceUnit.INCH) - TurretConstants.audienceHive.getX(DistanceUnit.INCH)),
                        (nectarTurretCenter.getY(DistanceUnit.INCH) - TurretConstants.audienceHive.getY(DistanceUnit.INCH)));

                pollenAimVector = new Vector((pollenTurretCenter.getX(DistanceUnit.INCH) - TurretConstants.audienceHive.getX(DistanceUnit.INCH)),
                        (pollenTurretCenter.getY(DistanceUnit.INCH) - TurretConstants.audienceHive.getY(DistanceUnit.INCH)));

                averageAimVector = new Vector((averageTurretCenter.getX(DistanceUnit.INCH) - TurretConstants.audienceHive.getX(DistanceUnit.INCH)),
                        (averageTurretCenter.getY(DistanceUnit.INCH) - TurretConstants.audienceHive.getY(DistanceUnit.INCH)));
            }else{

                nectarAimVector = new Vector((nectarTurretCenter.getX(DistanceUnit.INCH) - TurretConstants.audienceHiveBlue.getX(DistanceUnit.INCH)),
                        (nectarTurretCenter.getY(DistanceUnit.INCH) - TurretConstants.audienceHiveBlue.getY(DistanceUnit.INCH)));

                pollenAimVector = new Vector((pollenTurretCenter.getX(DistanceUnit.INCH) - TurretConstants.audienceHiveBlue.getX(DistanceUnit.INCH)),
                        (pollenTurretCenter.getY(DistanceUnit.INCH) - TurretConstants.audienceHiveBlue.getY(DistanceUnit.INCH)));

                averageAimVector = new Vector((averageTurretCenter.getX(DistanceUnit.INCH) - TurretConstants.audienceHiveBlue.getX(DistanceUnit.INCH)),
                        (averageTurretCenter.getY(DistanceUnit.INCH) - TurretConstants.audienceHiveBlue.getY(DistanceUnit.INCH)));

            }


        }else{

            if(isRed) {
                nectarAimVector = new Vector((nectarTurretCenter.getX(DistanceUnit.INCH) - TurretConstants.scoringHive.getX(DistanceUnit.INCH)),
                        (nectarTurretCenter.getY(DistanceUnit.INCH) - TurretConstants.scoringHive.getY(DistanceUnit.INCH)));

                pollenAimVector = new Vector((pollenTurretCenter.getX(DistanceUnit.INCH) - TurretConstants.scoringHive.getX(DistanceUnit.INCH)),
                        (pollenTurretCenter.getY(DistanceUnit.INCH) - TurretConstants.scoringHive.getY(DistanceUnit.INCH)));

                averageAimVector = new Vector((averageTurretCenter.getX(DistanceUnit.INCH) - TurretConstants.scoringHive.getX(DistanceUnit.INCH)),
                        (averageTurretCenter.getY(DistanceUnit.INCH) - TurretConstants.scoringHive.getY(DistanceUnit.INCH)));
            }else{

                nectarAimVector = new Vector((nectarTurretCenter.getX(DistanceUnit.INCH) - TurretConstants.scoringHiveBlue.getX(DistanceUnit.INCH)),
                        (nectarTurretCenter.getY(DistanceUnit.INCH) - TurretConstants.scoringHiveBlue.getY(DistanceUnit.INCH)));

                pollenAimVector = new Vector((pollenTurretCenter.getX(DistanceUnit.INCH) - TurretConstants.scoringHiveBlue.getX(DistanceUnit.INCH)),
                        (pollenTurretCenter.getY(DistanceUnit.INCH) - TurretConstants.scoringHiveBlue.getY(DistanceUnit.INCH)));

                averageAimVector = new Vector((averageTurretCenter.getX(DistanceUnit.INCH) - TurretConstants.scoringHiveBlue.getX(DistanceUnit.INCH)),
                        (averageTurretCenter.getY(DistanceUnit.INCH) - TurretConstants.scoringHiveBlue.getY(DistanceUnit.INCH)));

            }

        }


        if (this.error < 12.0) {
            turretController.setPID(kP, kI, kD);
        } else {
            turretController.setPID(kP, 0.0, kD);
            turretController.reset();
        }

        double PIDOutput = turretController.calculate(inputs.turretPositionClipped, setPoint);
        double FF = Math.signum(setPoint - inputs.turretPositionClipped) * staticFriction;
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
                        + Math.toRadians(180)
                            );

        double clippedAngle = Range.clip(angle, turretMinAngle, turretMaxAngle);
        setTurretSetpoint(clippedAngle);
    }

    public void setVariableTurretPower(double power){
        io.setTurretPower(power);
    }

    public double getTurretPosition(){
        return inputs.turretPosition;
    }

    public double getRawTurretPosition(){
        return inputs.rawTurretPosition;
    }

    public double getClippedPosition(){
        return inputs.turretPositionClipped;
    }

    public double getTurretPower(){
        return inputs.turretPower;
    }
}
