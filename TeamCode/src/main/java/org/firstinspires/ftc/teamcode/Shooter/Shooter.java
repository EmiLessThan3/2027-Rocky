package org.firstinspires.ftc.teamcode.Shooter;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.math_utils.PIDController;

import java.awt.font.NumericShaper;
@Configurable
public class Shooter implements ShooterConstants, ShooterIO {

    private final ShooterIO io;
    private final ShooterIO.ShooterIOInputs inputs = new ShooterIO.ShooterIOInputs();
    PIDController nectarController;
    PIDController pollenController;
    double scaledOutput;
    double clippedOutput;
    double setPoint = 0.0;
    public static double kPP = 0.03; //TODO: change Pollen P
    public static double kPI = 0.001;
    public static double kPD = 0.01;

    public Shooter(ShooterIO io) {
        this.io = io;
        nectarController = new PIDController(kNP, kNI, kND, controllerPeriod);
        pollenController = new PIDController(kPP, kPI, kPD, controllerPeriod);
    }

    public void periodic() {
        io.updateInputs(inputs);

        double ff = setPoint / pollenShooterMax;
        double PIDOutput = pollenController.calculate(inputs.pollenVelocity, setPoint);
        clippedOutput = Range.clip(PIDOutput + ff, 0.0, 1.0);
        io.setPollenPower(clippedOutput);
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

    public void setPollenSetpoint(double setpoint){
        pollenController.setSetpoint(setpoint);
        double PIDOutput = pollenController.calculate(inputs.pollenVelocity, setpoint);
        scaledOutput = Range.scale(PIDOutput,pollenShooterMin,pollenShooterMax, 0, 1);
        clippedOutput = Range.clip(scaledOutput,0.0, 1.0 );
            setPollenPower(clippedOutput);
    }

    public double getPollenSetpoint(){
        return pollenController.getSetpoint();
    }

    public void setPollenSetpointBetter(double setPoint){
        this.setPoint = setPoint;
    }

    public double getClippedOutput(){
        return clippedOutput;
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
