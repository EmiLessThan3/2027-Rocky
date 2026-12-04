package org.firstinspires.ftc.teamcode.Teleops;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.Drivetrain.Drivetrain;
import org.firstinspires.ftc.teamcode.Drivetrain.DrivetrainIOReal;
import org.firstinspires.ftc.teamcode.FIntake.FIntake;
//import org.firstinspires.ftc.teamcode.FIntake.FIntakeIOReal;
import org.firstinspires.ftc.teamcode.Intake.Intake;
//import org.firstinspires.ftc.teamcode.Intake.IntakeIOReal;
import org.firstinspires.ftc.teamcode.Intake.IntakeIOReal;
import org.firstinspires.ftc.teamcode.Shooter.Shooter;
//import org.firstinspires.ftc.teamcode.Shooter.ShooterIOReal;
import org.firstinspires.ftc.teamcode.Shooter.ShooterConstants;
import org.firstinspires.ftc.teamcode.Shooter.ShooterIOReal;
import org.firstinspires.ftc.teamcode.Transfer.Transfer;
//import org.firstinspires.ftc.teamcode.Transfer.TransferIOReal;
import org.firstinspires.ftc.teamcode.Transfer.TransferIOReal;
import org.firstinspires.ftc.teamcode.Turret.Turret;
//import org.firstinspires.ftc.teamcode.Turret.TurretIOReal;
import org.firstinspires.ftc.teamcode.Turret.TurretIOReal;
import org.firstinspires.ftc.teamcode.math_utils.PoseEstimator;


@TeleOp(name = "Complete")
public class CompTeleOp extends OpMode {

    public boolean isRed;
    public Drivetrain drivetrain;
    public Shooter shooter;
    public Intake intake;
    public FIntake fIntake;
    public Turret turret;
    public Transfer transfer;

    @Override
    public void init() {
        PoseEstimator.init(hardwareMap, new Pose2D(DistanceUnit.INCH, -48, -48, AngleUnit.DEGREES, 0), false, true);

        drivetrain = new Drivetrain(new DrivetrainIOReal(hardwareMap), hardwareMap);
        shooter = new Shooter(new ShooterIOReal(hardwareMap));
        intake = new Intake(new IntakeIOReal(hardwareMap));
//        fIntake = new FIntake(new FIntakeIOReal(hardwareMap));
        turret = new Turret(new TurretIOReal(hardwareMap));
        transfer = new Transfer(new TransferIOReal(hardwareMap));

    }

    @Override
    public void loop() {

        drivetrain.periodic();
        PoseEstimator.periodic();
        intake.periodic();
        shooter.periodic();
        transfer.periodic();
       // fIntake.periodic();
        turret.periodic();
        telemetry.update();

        drivetrain.driveFieldOriented(gamepad1.left_stick_x, gamepad1.left_stick_y, gamepad1.right_stick_x, Math.PI/2);

        if(gamepad1.right_trigger_pressed){
            shooter.setPollenSetpointBetter(200.0);
            shooter.pollenStopIn();
//
//            if((Math.abs(shooter.getNectarVelocity() - ShooterConstants.nectarConstantVelocity)) <= 100){
//               shooter.nectarStopOut();
//               shooter.revShooterWheelsVelocity();
//               transfer.feed();
//               intake.intake();
//            }

            if((Math.abs(shooter.getPollenVelocity() - ShooterConstants.pollenConstantVelocity)) <= 100){
                shooter.pollenStopOut();
                shooter.setPollenSetpointBetter(200.0);
                transfer.feed();
                intake.intake();
            }
        }else{
            shooter.setPollenSetpointBetter(0.0);
            shooter.pollenStopIn();
            transfer.off();
            intake.off();
        }

        telemetry.addData("heading", PoseEstimator.getPose().getHeading(AngleUnit.DEGREES));
        telemetry.addData("pollenShooter Velocity", shooter.getPollenVelocity());
        telemetry.addData("setpoint", shooter.getPollenSetpoint());

    }
}