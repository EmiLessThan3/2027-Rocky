package org.firstinspires.ftc.teamcode.Hood;

import org.firstinspires.ftc.teamcode.FIntake.FIntakeIO;

public class Hood implements HoodConstants {

    private final HoodIO io;
    private final HoodIO.HoodIOInputs inputs = new HoodIO.HoodIOInputs();

    public Hood(HoodIO io) {
        this.io = io;
        io.updateInputs(inputs);
    }

    public void setNectarPosition(double position){
        io.setNectarPosition(position);
    }

    public void setPollenPosition(double position){
        io.setPollenPosition(position);
    }
}
