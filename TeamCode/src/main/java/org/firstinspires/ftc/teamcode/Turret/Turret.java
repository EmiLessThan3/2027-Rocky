package org.firstinspires.ftc.teamcode.Turret;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.teamcode.math_utils.PIDController;

@Configurable
public class Turret implements TurretConstants{

    private final TurretIO io;
    private final TurretIO.TurretIOInputs inputs = new TurretIO.TurretIOInputs();
    public PIDController turretController;
    public double setPoint;
    private double profiledSetpoint = 0.0;
    public double error;
    public static double kP = 0.011;
    public static double kI = 0.002;
    public static double kD = 0.0005;
    public static double staticFriction = 0.045;


    public Turret(TurretIO io){
        this.io = io;
        turretController = new PIDController(kP, kI, kD, 0.02);
    }

    public void periodic(){
        io.updateInputs(inputs);

        this.error = Math.abs(setPoint - inputs.turretPositionClipped);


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
