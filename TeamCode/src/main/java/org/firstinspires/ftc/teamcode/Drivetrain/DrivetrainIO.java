package org.firstinspires.ftc.teamcode.Drivetrain;

public interface DrivetrainIO {

    public static class DrivetrainIOInputs{
        double feetPosition = 0.0;
    }

    public default void updateInputs(DrivetrainIO.DrivetrainIOInputs inputs) {};

    /**
     * @param x    the power in the x direction
     * @param y    the power in the y direction
     * @param turn the turning power
     */
    public default void setDriveMotorPower(double x, double y, double turn) {};

    /**
     * @param x             the power in the x direction
     * @param y             the power in the y direction
     * @param turn          the turning power
     * @param headingOffset an offset for field oriented based on the alliance we're on
     */
    public default void setFieldDriveMotorPower(double x, double y, double turn, double headingOffset) {};

    /**
     * @param lPosition the position supplied to the left foot
     * @param rPosition the position supplied to the right foot
     */
    public default void setFeetPosition(double lPosition, double rPosition) {};

}
