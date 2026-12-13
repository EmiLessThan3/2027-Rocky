package org.firstinspires.ftc.teamcode.Shooter;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.math_utils.PIDController;

public class ShooterIOReal implements ShooterIO, ShooterConstants{

    public DcMotorEx nectarShooter, pollenShooter;
    public Servo nectarStop, pollenStop;
    public Servo indicator;

    public ShooterIOReal(HardwareMap hwMap){

        nectarShooter = hwMap.get(DcMotorEx.class, "nectar");
        pollenShooter = hwMap.get(DcMotorEx.class, "paul");

        //Servo 3 on Control Hub
        nectarStop = hwMap.get(Servo.class, "nectarStop");
        //Servo 0 on Control Hub
        pollenStop = hwMap.get(Servo.class, "pollenStop");

        //servo 0 on expansion
        indicator = hwMap.get(Servo.class, "light");

        nectarShooter.setDirection(DcMotorSimple.Direction.REVERSE);

        nectarShooter.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        pollenShooter.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//
//        nectarShooter.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
//        pollenShooter.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
//
//        nectarShooter.setVelocityPIDFCoefficients(kNP,kNI,kND,kNF);
//        pollenShooter.setVelocityPIDFCoefficients(kPP,kPI,kPD,kPF);

    }

    @Override
    public void updateInputs(ShooterIOInputs inputs){
        inputs.nectarVelocity = nectarShooter.getVelocity(AngleUnit.DEGREES);
        inputs.pollenVelocity = pollenShooter.getVelocity(AngleUnit.DEGREES);
        inputs.nectarPower = nectarShooter.getPower();
        inputs.pollenPower = pollenShooter.getPower();
    }

    /**
     * @param power the power to set the Nectar shooter to
     */
    @Override
    public void setNectarPower(double power){
        nectarShooter.setPower(power);
    }

    /**
     * @param power the power to set the Pollen shooter to
     */
    @Override
    public void setPollenPower(double power){
        pollenShooter.setPower(power);
    }

    /**
     * @param velocity the velocity to set the shooter to in Degrees/Second
     * RPM to D/S is RPM * 6
     */
    @Override
    public void setNectarVelocity(double velocity){
        nectarShooter.setVelocity(velocity, AngleUnit.DEGREES);
    }

    /**
     * @param velocity the velocity to set the shooter to in Degrees/Second
     * RPM to D/S is RPM * 6
     */
    @Override
    public void setPollenVelocity(double velocity){
        pollenShooter.setVelocity(velocity, AngleUnit.DEGREES);
    }

    /**
     * @param position the servo position to set the pollen stop to
     */
    @Override
    public void setPollenStopPosition(double position){
        pollenStop.setPosition(position);
    }

    /**
     * @param position the servo position to set the nectar stop to
     */
    @Override
    public void setNectarStopPosition(double position){
        nectarStop.setPosition(position);
    }

    @Override
    public void setLEDLight(double color){
        indicator.setPosition(color);
    }

}
