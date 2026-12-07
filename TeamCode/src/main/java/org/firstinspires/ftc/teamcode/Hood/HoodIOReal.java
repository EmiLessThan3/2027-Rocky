package org.firstinspires.ftc.teamcode.Hood;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.FIntake.FIntakeIO;

public class HoodIOReal implements HoodIO {

    Servo nectarHood, pollenHood;

    public HoodIOReal(HardwareMap hwMap) {

        //Nectar in port 0 on expansion
        nectarHood = hwMap.get(Servo.class, "nectarHood");
        //Pollen in port 1 on expansion
        pollenHood = hwMap.get(Servo.class, "pollenHood");

    }

    @Override
    public void updateInputs (HoodIO.HoodIOInputs inputs) {
        inputs.nectarHoodPosition = nectarHood.getPosition();
        inputs.pollenHoodPosition = pollenHood.getPosition();
    }

    @Override
    public void setNectarPosition(double position){
        nectarHood.setPosition(position);
    }

    @Override
    public void setPollenPosition(double position){
        pollenHood.setPosition(position);
    }
}
