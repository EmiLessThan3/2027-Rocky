package org.firstinspires.ftc.teamcode.Turret;

import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class TurretIOReal implements TurretIO{

    public CRServo turret;
    AnalogInput turretEncoder;

    public TurretIOReal(HardwareMap hwMap){

        //Servo 2 on Control Hub
        turret = hwMap.get(CRServo.class, "turret");
        //Plugged into the Transfer's encoder port
        turretEncoder = hwMap.get(AnalogInput.class, "encoder");

// Position return with adjustable offset
// Offset must be positive, otherwise the modulo (%) operation breaks
//
// If you want to use a negative offset, just add some multiple of 360 so
// that the offset evaluates to be positive.
//        double offset = -123.4 + 360;
//        double offsetPosition = (encoder.getVoltage() / 3.2 * 360 + offset) % 360;
    }

    @Override
    public void updateInputs (TurretIO.TurretIOInputs inputs) {
        inputs.turretPower = turret.getPower();
        inputs.turretPosition = turretEncoder.getVoltage() / 3.2 * 360;
    }

    @Override
    public void setTurretPower(double power){
        turret.setPower(power);
    }

    @Override
    public void setTurretPosition(double position){
        turret.setPower(0.0);//TODO: fill in the regression value here
    }

}
