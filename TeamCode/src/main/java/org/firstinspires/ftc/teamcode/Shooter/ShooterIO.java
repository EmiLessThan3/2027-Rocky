package org.firstinspires.ftc.teamcode.Shooter;

public interface ShooterIO {

    public static class ShooterIOInputs {
        double nectarVelocity = 0.0;
        double pollenVelocity = 0.0;
        double nectarPower = 0.0;
        double pollenPower = 0.0;
    }

    public default void updateInputs(ShooterIO.ShooterIOInputs inputs) {};

    /**
     * @param power the power to set the Nectar shooter to
     */
    public default void setNectarPower (double power) {};

    /**
     * @param power the power to set the Pollen shooter to
     */
    public default void setPollenPower (double power) {};

    /**
     * @param velocity the velocity to set the shooter to in Degrees/Second
     * RPM to D/S is RPM * 6
     */
    public default void setNectarVelocity (double velocity) {};

    /**
     * @param velocity the velocity to set the shooter to in Degrees/Second
     * RPM to D/S is RPM * 6
     */
    public default void setPollenVelocity(double velocity) {};

    /**
     * @param position the servo position to set the pollen stop to
     */
    public default void setPollenStopPosition(double position) {};

    /**
     * @param position the servo position to set the nectar stop to
     */
    public default void setNectarStopPosition(double position) {};

    public default void setLEDLight(double color) {};

}
