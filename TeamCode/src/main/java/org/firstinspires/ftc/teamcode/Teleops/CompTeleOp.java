package org.firstinspires.ftc.teamcode.Teleops;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.Drivetrain.Drivetrain;
import org.firstinspires.ftc.teamcode.Drivetrain.DrivetrainIOReal;
import org.firstinspires.ftc.teamcode.FIntake.FIntake;
//import org.firstinspires.ftc.teamcode.FIntake.FIntakeIOReal;
import org.firstinspires.ftc.teamcode.FIntake.FIntakeIOReal;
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
import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.qualcomm.hardware.lynx.LynxModule;


@Configurable
@TeleOp(name = "Complete")
public class CompTeleOp extends OpMode {

    public TelemetryManager panels;
    public boolean isRed;
    public Drivetrain drivetrain;
    public Shooter shooter;
    public Intake intake;
    public FIntake fIntake;
    public Turret turret;
    public Transfer transfer;
    public static double pollenSetpoint = 120.0;
    public static double nectarSetpoint = 120.0;


    @Override
    public void init() {
        PoseEstimator.init(hardwareMap, new Pose2D(DistanceUnit.INCH, +63.5, -14.25, AngleUnit.DEGREES, -90.0), false, true);
        drivetrain = new Drivetrain(new DrivetrainIOReal(hardwareMap), hardwareMap);
        shooter = new Shooter(new ShooterIOReal(hardwareMap));
        intake = new Intake(new IntakeIOReal(hardwareMap));
        fIntake = new FIntake(new FIntakeIOReal(hardwareMap));
        turret = new Turret(new TurretIOReal(hardwareMap), isRed);
        transfer = new Transfer(new TransferIOReal(hardwareMap));
        panels = PanelsTelemetry.INSTANCE.getTelemetry();

        for (LynxModule module : hardwareMap.getAll(LynxModule.class)) {
            module.setBulkCachingMode(LynxModule.BulkCachingMode.AUTO);
        }

    }

    @Override
    public void init_loop(){

        if(gamepad1.aWasPressed()){

            isRed = !isRed;

        }

        telemetry.addLine("[G2 A] Teleop Alliance Color: " + (isRed ? "RED" : "BLUE"));
        telemetry.update();

    }

    @Override
    public void loop() {

        drivetrain.periodic();
        PoseEstimator.periodic();
        intake.periodic();
        shooter.periodic();
        transfer.periodic();
        fIntake.periodic();
        turret.periodic();
//
       drivetrain.driveFieldOriented(gamepad1.left_stick_x, gamepad1.left_stick_y, gamepad1.right_stick_x, Math.PI/2);

        if(gamepad1.y){
            fIntake.fIntakeDown();
        }else if (gamepad1.x){
            fIntake.fIntakeUp();
        }else{
            fIntake.fIntakeUp();
        }

        if(gamepad1.a) {
            intake.intake();
            transfer.feed();
            shooter.nectarStopIn();
            shooter.pollenStopOut();
        }else if(gamepad1.b){
            intake.outtake();
            transfer.backfeed();
            shooter.nectarStopIn();
            shooter.pollenStopOut();
        }else if(gamepad1.right_trigger_pressed){
            shooter.setPollenSetpoint(pollenSetpoint);
            shooter.setNectarSetpoint(nectarSetpoint);
            shooter.pollenStopOut();
            shooter.nectarStopIn();

            if((Math.abs(shooter.getPollenVelocity() - shooter.getPollenSetpoint())) <= ShooterConstants.pollenThreshold){
                shooter.pollenStopOut();
                shooter.setPollenSetpoint(pollenSetpoint);
                transfer.feed();
                intake.intake();
            }

            if((Math.abs(shooter.getNectarVelocity() - shooter.getNectarSetpoint())) <= ShooterConstants.nectarThreshold){
                shooter.nectarStopOut();
                    shooter.setNectarSetpoint(nectarSetpoint);
                transfer.feed();
                intake.intake();
            }
        }else{
            shooter.setNectarSetpoint(0.0);
            shooter.setPollenSetpoint(0.0);
            shooter.nectarStopIn();
            shooter.pollenStopOut();
            transfer.off();
            intake.off();
        }

//        if(gamepad1.dpad_up){
//            turret.turretAutoAim();
//        }else{
//            turret.setTurretSetpoint(0.0);
//        }

        if(gamepad1.dpad_up){
            turret.setTurretSetpoint(Math.toRadians(30.0));
        }else{
            turret.setTurretSetpoint(0.0);
        }

        if(gamepad1.dpad_right){
            drivetrain.feetOut();
        }else{
            drivetrain.feetIn();
        }


        telemetry.addData("heading", PoseEstimator.getPose().getHeading(AngleUnit.DEGREES));
        telemetry.addData("pollenShooter Velocity", shooter.getPollenVelocity());
        telemetry.addData("setpoint", shooter.getPollenSetpoint());
        telemetry.addData("turret Position", turret.getTurretPosition(AngleUnit.DEGREES));
        telemetry.addData("turret Setpoint", turret.getTurretSetpoint());
        telemetry.addData("FIntake position", fIntake.getFIntakePosition());

        // Numeric series -> shows up in the Panels Graph widget (and Driver Station)
        panels.addData("heading", PoseEstimator.getPose().getHeading(AngleUnit.DEGREES));
        panels.addData("pollenShooter Velocity", shooter.getPollenVelocity());
        panels.addData("pollen Setpoint", shooter.getPollenSetpoint());
        panels.addData("nectarShooterVelocity", shooter.getNectarVelocity());
        panels.addData("nectar Setpoint", shooter.getNectarSetpoint());
        panels.addData("turret Position", turret.getTurretPosition(AngleUnit.DEGREES));
        panels.addData("turret Setpoint", turret.getTurretSetpoint());
        panels.addData("turret raw Position", turret.getRawTurretPosition(AngleUnit.DEGREES));
        panels.addData("turret clipped pos", turret.getClippedPosition(AngleUnit.DEGREES));
        panels.addData("turret clipped pos radians", turret.getClippedPosition(AngleUnit.RADIANS));


        panels.debug("heading:" + PoseEstimator.getPose().getHeading(AngleUnit.DEGREES));
        panels.debug("pollenShooter Velocity:" + shooter.getPollenVelocity());
        panels.debug("pollen Setpoint" + shooter.getPollenSetpoint());
        panels.debug("nectarShooter Velocity:" + shooter.getNectarVelocity());
        panels.debug("nectar Setpoint" + shooter.getNectarSetpoint());

        telemetry.update();
        panels.update();

    }
}