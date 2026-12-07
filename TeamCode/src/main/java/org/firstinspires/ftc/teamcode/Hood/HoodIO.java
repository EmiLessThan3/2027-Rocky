package org.firstinspires.ftc.teamcode.Hood;

import org.firstinspires.ftc.teamcode.FIntake.FIntakeIO;

public interface HoodIO {

    public static class HoodIOInputs{
        double pollenHoodPosition = 0.0;
        double nectarHoodPosition = 0.0;
    }

    public default void updateInputs (HoodIO.HoodIOInputs inputs) {};

    /**
     * @param position the position supplied to the Pollen Hood servo
     */
    public default void setPollenPosition (double position) {};

    /**
     * @param position the position supplied to the Nectar Hood servo
     */
    public default void setNectarPosition (double position) {};
}
