package org.firstinspires.ftc.teamcode.Drivetrain;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.math_utils.PoseEstimator;

public class DrivetrainIOReal implements DrivetrainIO{

    //GoBilda 500 rpm motors
    public DcMotorEx frontRight, frontLeft, backRight, backLeft;
//
//    //Brakes on the bottom of the robot
//    public Servo leftFoot, rightFoot;

    public DrivetrainIOReal(HardwareMap hwMap) {

        frontLeft = hwMap.get(DcMotorEx.class, "fL");
        frontRight = hwMap.get(DcMotorEx.class, "fR");
        backLeft = hwMap.get(DcMotorEx.class, "bL");
        backRight = hwMap.get(DcMotorEx.class, "bR");

        frontLeft.setDirection(DcMotorEx.Direction.FORWARD);
        backLeft.setDirection(DcMotorEx.Direction.FORWARD);

        frontRight.setDirection(DcMotorEx.Direction.REVERSE);
        backRight.setDirection(DcMotorEx.Direction.REVERSE);

        frontRight.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        frontLeft.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        backRight.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        backLeft.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);

        //Servo 1 on Control Hub
//        leftFoot = hwMap.get(Servo.class, "leftFoot");
        //Servo 4 on Control Hub
//        rightFoot = hwMap.get(Servo.class, "rightFoot");

    }

    /**
     * @param x    the power in the x direction
     * @param y    the power in the y direction
     * @param turn the turning power
     */
    @Override
    public void setDriveMotorPower(double x, double y, double turn) {

       backRight.setPower(y - x - turn);
       backLeft.setPower(y + x + turn);
       frontRight.setPower(y + x - turn);
       frontLeft.setPower(y - x + turn);

       // backRight.setPower(y - x + turn);
        //backLeft.setPower(y + x - turn);
       // frontRight.setPower(y + x + turn);
       // frontLeft.setPower(y - x - turn);

    }

    /**
     * @param y             the power in the y direction
     * @param x             the power in the x direction
     * @param turn          the turning power
     * @param headingOffset an offset for field oriented based on the alliance we're on
     */
    @Override
    public void setFieldDriveMotorPower(double x, double y, double turn, double headingOffset) {
        double offset = PoseEstimator.getPose().getHeading(AngleUnit.RADIANS) + headingOffset;
        double fieldX = x * Math.cos(offset) - y * Math.sin(offset);
        double fieldY = x * Math.sin(offset) + y * Math.cos(offset);

        setDriveMotorPower(fieldX, fieldY, turn);
    }

    /**
     * @param lPosition the position supplied to the left foot
     * @param rPosition the position supplied to the right foot
     */
    @Override
    public void setFeetPosition(double lPosition, double rPosition){
//        rightFoot.setPosition(rPosition);
//        leftFoot.setPosition(lPosition);
    }

    @Override
    public void updateInputs(DrivetrainIO.DrivetrainIOInputs inputs){
        //inputs.feetPosition = rightFoot.getPosition();
    }
}
