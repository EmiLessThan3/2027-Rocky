package org.firstinspires.ftc.teamcode.Shooter;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.teamcode.math_utils.PIDController;

@Configurable
public class Shooter implements ShooterConstants, ShooterIO {

    private final ShooterIO io;
    private final ShooterIO.ShooterIOInputs inputs = new ShooterIO.ShooterIOInputs();
    PIDController nectarController;
    PIDController pollenController;
    double pollenScaledOutput;
    double pollenClippedOutput;
    double nectarScaledOutput;
    double nectarClippedOutput;
    double pollenSetPoint = 0.0;
    double nectarSetPoint = 0.0;

    public static double kPP = 0.03;
    public static double kPI = 0.001;
    public static double kPD = 0.01;

    public static double kNP = 0.09;
    public static double kNI = 0.001;
    public static double kND = 0.0;

    public Shooter(ShooterIO io) {
        this.io = io;
        nectarController = new PIDController(kNP, kNI, kND, controllerPeriod);
        pollenController = new PIDController(kPP, kPI, kPD, controllerPeriod);
    }

    public void periodic() {
        io.updateInputs(inputs);

        double pFF = pollenSetPoint / pollenShooterMax;
        double pollenPIDOutput = pollenController.calculate(inputs.pollenVelocity, pollenSetPoint);
        pollenClippedOutput = Range.clip(pollenPIDOutput + pFF, 0.0, 1.0);
        io.setPollenPower(pollenClippedOutput);

        double nFF = nectarSetPoint / nectarShooterMax;
        double nectarPIDOutput = nectarController.calculate(inputs.nectarVelocity, nectarSetPoint);
        nectarClippedOutput = Range.clip(nectarPIDOutput + nFF, 0.0, 1.0);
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

    /**
     * turns off both shooters
     */
    public void turnOffShooters(){
        io.setNectarVelocity(0.0);
        io.setPollenVelocity(0.0);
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
}
