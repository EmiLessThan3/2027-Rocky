package org.firstinspires.ftc.teamcode.Shooter;

import static com.pedropathing.ivy.commands.Commands.waitMs;

import static org.firstinspires.ftc.teamcode.Turret.TurretConstants.blueAudienceHive;
import static org.firstinspires.ftc.teamcode.Turret.TurretConstants.blueScoringHive;
import static org.firstinspires.ftc.teamcode.Turret.TurretConstants.redAudienceHive;
import static org.firstinspires.ftc.teamcode.Turret.TurretConstants.redScoringHive;

import android.view.View;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.math_utils.BangBangController;
import org.firstinspires.ftc.teamcode.math_utils.PIDController;
import org.firstinspires.ftc.teamcode.math_utils.PoseEstimator;
import org.firstinspires.ftc.teamcode.math_utils.Vector;

@Configurable
public class Shooter implements ShooterConstants, ShooterIO {

    private final ShooterIO io;
    private final ShooterIO.ShooterIOInputs inputs = new ShooterIO.ShooterIOInputs();
    PIDController nectarController;
    PIDController pollenController;
    BangBangController pollenBangBangController;
    BangBangController nectarBangBangController;
    double pollenScaledOutput;
    double pollenClippedOutput;
    double nectarScaledOutput;
    double nectarClippedOutput;
    double pollenSetPoint = 0.0;
    double nectarSetPoint = 0.0;
    Vector  averageAimVector = new Vector(0,0);
    public boolean isRed = true;

    //regression : y=-0.6x+127.8
    //nectar regression : y = -0.6x+156.8

    public static double kPP = 0.13;
    public static double kPI = 0.0;
    public static double kPD = 0.0;

    public static double kNP = 0.051;
    public static double kNI = 0.0;
    public static double kND = 0.0;

    public static double pFF = 0.0045;
    public static double nFF = 0.005;

    public Shooter(ShooterIO io, boolean isRed) {

        this.io = io;
        this.isRed = isRed;
        nectarController = new PIDController(kNP, kNI, kND, controllerPeriod);
        pollenController = new PIDController(kPP, kPI, kPD, controllerPeriod);
        pollenBangBangController = new BangBangController();
        nectarBangBangController = new BangBangController();

    }

    public void periodic() {

        ;
        if(PoseEstimator.getPose().getX(DistanceUnit.INCH) > 0){

            if(isRed){

                averageAimVector = new Vector((redAudienceHive.getX(DistanceUnit.INCH) - PoseEstimator.getPose().getX(DistanceUnit.INCH)),
                        (redAudienceHive.getY(DistanceUnit.INCH) - PoseEstimator.getPose().getY(DistanceUnit.INCH)));

            }else{

//
                averageAimVector = new Vector((blueAudienceHive.getX(DistanceUnit.INCH) - PoseEstimator.getPose().getX(DistanceUnit.INCH)),
                        (blueAudienceHive.getY(DistanceUnit.INCH) - PoseEstimator.getPose().getY(DistanceUnit.INCH)));


            }


        }else{

            if(isRed) {

                averageAimVector = new Vector((redScoringHive.getX(DistanceUnit.INCH) - PoseEstimator.getPose().getX(DistanceUnit.INCH)),
                        (redScoringHive.getY(DistanceUnit.INCH)- PoseEstimator.getPose().getY(DistanceUnit.INCH)));

            }else{

                averageAimVector = new Vector((blueScoringHive.getX(DistanceUnit.INCH) - PoseEstimator.getPose().getX(DistanceUnit.INCH)),
                        (blueScoringHive.getY(DistanceUnit.INCH) - PoseEstimator.getPose().getY(DistanceUnit.INCH)));

            }

        }
        io.updateInputs(inputs);

        nectarController.setPID(kNP, kNI, kND);
        pollenController.setPID(kPP, kPI, kPD);

        double pollenFF = (pollenSetPoint == 0.0) ? 0.0 : (pFF * pollenSetPoint);
        double nectarFF = (nectarSetPoint == 0.0) ? 0.0 : (nFF * nectarSetPoint);

        double pollenPIDOutput = pollenController.calculate(inputs.pollenVelocity, pollenSetPoint);
        pollenClippedOutput = Range.clip(pollenPIDOutput + pollenFF + getBangBangPollen(), 0.0, 1.0);
        io.setPollenPower(pollenClippedOutput);

        double nectarPIDOutput = nectarController.calculate(inputs.nectarVelocity, nectarSetPoint);
        nectarClippedOutput = Range.clip(nectarPIDOutput + nectarFF + getBangBangNectar(), 0.0, 1.0);
        io.setNectarPower(nectarClippedOutput);
    }

    /**
     * Revs both of the shooters based on a power
     */
    public void revShooterWheelsPower(){
        io.setNectarPower(nectarConstantPower);
        io.setPollenPower(pollenConstantPower);
    }

    /**
     * Revs both of the shooters based on a Constant Velocity
     */
    public void revShooterWheelsVelocity(){
        io.setNectarVelocity(nectarConstantVelocity);
        io.setPollenVelocity(pollenConstantVelocity);
    }

    public void autoAimShooter(){
        setPollenSetpoint((-0.6 * averageAimVector.magnitude()) + 127.8);
        //y=-0.6x+127.8
        setNectarSetpoint((-0.6 * averageAimVector.magnitude()) + 156.8);
        //y = -0.6x+156.8

    }

    public void setShooterAlliance(boolean isRed){
        this.isRed = isRed;
    }

    /**
     * turns off both shooters
     */
    public void turnOffShooters(){
        nectarSetPoint = 0.0;
        pollenSetPoint = 0.0;
        io.setNectarVelocity(0.0);
        io.setPollenVelocity(0.0);
    }

    public void LEDOn(){
        setLEDLight(0.555);
    }

    public void LEDWhite(){
        setLEDLight(1.0);
    }

    public double getPollenSetpoint(){
        return pollenController.getSetpoint();
    }

    public void setPollenSetpoint(double setPoint){
        this.pollenSetPoint = setPoint;
    }

    public double getNectarSetpoint() {return nectarController.getSetpoint(); }

    public void setNectarSetpoint(double setPoint) {this.nectarSetPoint = setPoint; }

    public double getClippedOutput(){
        return pollenClippedOutput;
    }

    public double getNectarPower(){
        return inputs.nectarPower;
    }
    public double getPollenPower(){
        return inputs.pollenPower;
    }
    public double getNectarVelocity(){
        return inputs.nectarVelocity;
    }
    public double getPollenVelocity(){
        return inputs.pollenVelocity;
    }

    public void nectarStopIn(){
        io.setNectarStopPosition(nectarStopIn);
    }

    public void nectarStopOut(){
        io.setNectarStopPosition(nectarStopOut);
    }

    public void pollenStopIn(){
        io.setPollenStopPosition(pollenStopIn);
    }

    public void pollenStopOut(){
        io.setPollenStopPosition(pollenStopOut);
    }

    public double getBangBangPollen(){
        pollenBangBangController.setSetpoint(pollenSetPoint);
        if(( Math.abs(inputs.pollenVelocity - pollenSetPoint)) < pollenBangBangTolerance || (pollenSetPoint == 0.0)){
            return 0.0;
        }
        return bangBangMult * pollenBangBangController.calculate(inputs.pollenVelocity);
    }

    public double getBangBangNectar(){

        nectarBangBangController.setSetpoint(nectarSetPoint);
        if(( Math.abs(inputs.nectarVelocity - nectarSetPoint)) < nectarBangBangTolerance || (nectarSetPoint == 0.0)){
            return 0.0;
        }
        return bangBangMult * nectarBangBangController.calculate(inputs.nectarVelocity);
    }

    public Command commandRevShooter() {
        return Command.build()
                .setStart(() -> {
//                    setNectarSetpoint(140.0);
//                    setPollenSetpoint(110.0);
                    nectarStopIn();
                    pollenStopIn();
                }
                )
//                .setDone(() ->
//                        Math.abs(getNectarVelocity() - nectarSetPoint) < nectarThreshold && Math.abs(getPollenVelocity() - pollenSetPoint) < pollenThreshold
//                )
                .setEnd(endCondition -> {
                    nectarStopOut();
                    pollenStopOut();
                })
                .requiring(this);
    }

    public Command commandRevShooterRealTheOtherOneIsMechStop (){
        return Command.build()
                .setStart(() -> {
                    setNectarSetpoint(135.0);
                    setPollenSetpoint(99.3);
                })
                .requiring(this);

    }

    public Command commandJustMechStopIn (){
        return Command.build()
                .setStart(() -> {
                    nectarStopIn();
                    pollenStopIn();
                })
                .requiring(this);

    }

    public Command commandJustMechStopOut (){
        return Command.build()
                .setStart(() -> {
                    nectarStopOut();
                    pollenStopOut();
                })
                .requiring(this);

    }


    public Command commandStopShooter () {
        return Command.build()
                .setStart(() -> {
                    setNectarSetpoint(0.0);
                    setPollenSetpoint(0.0);
                    nectarStopIn();
                    pollenStopIn();
                })
//                .setDone(() ->
//                        Math.abs(getNectarVelocity() - nectarSetPoint) < nectarThreshold && Math.abs(getPollenVelocity() - pollenSetPoint) < pollenThreshold
//                )
                .requiring(this);
    }

}
