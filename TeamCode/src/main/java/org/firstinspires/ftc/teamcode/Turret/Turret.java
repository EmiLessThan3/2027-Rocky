package org.firstinspires.ftc.teamcode.Turret;

public class Turret implements TurretConstants{

    private final TurretIO io;
    private final TurretIO.TurretIOInputs inputs = new TurretIO.TurretIOInputs();
    public Turret(TurretIO io){this.io = io;}

    public void periodic(){
        io.updateInputs(inputs);
    }

    public void setVariableTurretPower(double power){
        io.setTurretPower(power);
    }

    public double getTurretPosition(){
        return inputs.turretPosition;
    }

    public double getTurretPower(){
        return inputs.turretPower;
    }
}
