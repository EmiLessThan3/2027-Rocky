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
    public double clippedValue;
    public static double kP = 0.01;
    public static double kI = 0.0;
    public static double kD = 0.0;


    public Turret(TurretIO io){
        this.io = io;
        turretController = new PIDController(kP, kI, kD, 0.1);
    }

    public void periodic(){
        io.updateInputs(inputs);

        double FF = 0.0;
        double PIDOutput = turretController.calculate(inputs.turretPositionClipped, setPoint);
        double clippedValue = Range.clip(PIDOutput + FF, turretMin, turretMax);

        io.setTurretPower(clippedValue);
    }

    public void setTurretSetpoint(double setPoint){
        this.setPoint = setPoint;
    }

    public double getTurretSetpoint(){
        return turretController.getSetpoint();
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
