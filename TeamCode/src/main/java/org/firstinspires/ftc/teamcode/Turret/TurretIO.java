package org.firstinspires.ftc.teamcode.Turret;

public interface TurretIO {

    public static class TurretIOInputs{
        double turretPower = 0.0;
        double rawTurretPositionDegrees = 0.0;
        double turretPositionDegrees = 0.0;
        double turretPositionDegreesClipped = 0.0;
        double rawTurretPositionRadians = 0.0;
        double turretPositionRadians = 0.0;
        double turretPositionRadiansClipped = 0.0;
    }

    public default void updateInputs(TurretIO.TurretIOInputs inputs) {};
    public default void setTurretPower(double power) {};
    public default void setTurretPosition(double position) {}
}

