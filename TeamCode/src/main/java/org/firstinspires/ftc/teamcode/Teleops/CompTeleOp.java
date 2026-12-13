package org.firstinspires.ftc.teamcode.Teleops;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.field.Circle;
import com.bylazar.field.Rectangle;
import com.bylazar.field.Style;
import com.pedropathing.math.Pose;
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
import com.bylazar.field.FieldManager;
import com.bylazar.field.PanelsField;


@Configurable
@TeleOp(name = "Complete")
public class CompTeleOp extends OpMode {

    public TelemetryManager panels;
    public boolean isRed = true;
    public Drivetrain drivetrain;
    public Shooter shooter;
    public Intake intake;
    public FIntake fIntake;
    public Turret turret;
    public Transfer transfer;
    public static double pollenSetpoint = 111.0;
    public static double nectarSetpoint = 140;
    //around a tile away (30 in)
    public FieldManager field;


    @Override
    public void init() {
        PoseEstimator.init(hardwareMap, new Pose2D(DistanceUnit.INCH, 0,0,AngleUnit.DEGREES, 0.0), false, false);
        drivetrain = new Drivetrain(new DrivetrainIOReal(hardwareMap), hardwareMap);
        shooter = new Shooter(new ShooterIOReal(hardwareMap), isRed);
        intake = new Intake(new IntakeIOReal(hardwareMap));
        fIntake = new FIntake(new FIntakeIOReal(hardwareMap));
        turret = new Turret(new TurretIOReal(hardwareMap), isRed);
        transfer = new Transfer(new TransferIOReal(hardwareMap));
        panels = PanelsTelemetry.INSTANCE.getTelemetry();

        for (LynxModule module : hardwareMap.getAll(LynxModule.class)) {
            module.setBulkCachingMode(LynxModule.BulkCachingMode.AUTO);
        }
        field = PanelsField.INSTANCE.getField();

    }

    @Override
    public void init_loop(){

        if(gamepad2.aWasPressed()){

            isRed = !isRed;
            turret.setAlliance(isRed);
            shooter.setShooterAlliance(isRed);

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

       drivetrain.driveFieldOriented(gamepad1.left_stick_x, gamepad1.left_stick_y, gamepad1.right_stick_x, isRed? Math.PI/2 : -Math.PI/2);

        if(gamepad1.left_bumper){
            fIntake.fIntakeDown();
        }else{
            fIntake.fIntakeUp();
        }

        if(gamepad1.share){
            PoseEstimator.setPosition(new Pose2D (DistanceUnit.INCH, isRed? 61.5: -61.5,isRed? -61.5 : 61.5, AngleUnit.DEGREES,isRed? 180 : 0.0));
        }

        if(gamepad2.a) {
            intake.intake();
            transfer.feed();
            shooter.nectarStopIn();
            shooter.pollenStopIn();
            shooter.LEDWhite();
        }else if(gamepad2.b){
            intake.outtake();
            transfer.backfeed();
            shooter.nectarStopIn();
            shooter.pollenStopIn();
            shooter.LEDWhite();
        }else if(gamepad2.right_trigger_pressed){
//            shooter.setPollenSetpoint(pollenSetpoint);
//            shooter.setNectarSetpoint(nectarSetpoint);
            shooter.autoAimShooter();
            shooter.pollenStopIn();
            shooter.nectarStopIn();
            shooter.LEDWhite();

            if((Math.abs(shooter.getPollenVelocity() - shooter.getPollenSetpoint())) <= ShooterConstants.pollenThreshold){
                shooter.pollenStopOut();
//                shooter.setPollenSetpoint(pollenSetpoint);
                shooter.autoAimShooter();
                transfer.feedShooter();
                intake.intakeShooter();
                shooter.LEDOn();
            }

            if((Math.abs(shooter.getNectarVelocity() - shooter.getNectarSetpoint())) <= ShooterConstants.nectarThreshold){
                shooter.nectarStopOut();
//                    shooter.setNectarSetpoint(nectarSetpoint);
                shooter.autoAimShooter();
                transfer.feedShooter();
                intake.intakeShooter();
                shooter.LEDOn();
            }
        }else{
            shooter.setNectarSetpoint(0.0);
            shooter.setPollenSetpoint(0.0);
            shooter.nectarStopIn();
            shooter.pollenStopIn();
            shooter.LEDWhite();
            transfer.off();
            intake.off();
        }

        if(gamepad2.left_trigger_pressed){
            turret.turretAutoAim();
        }else{
            turret.setTurretSetpoint(0.0);
        }
//
//        if(gamepad1.dpad_up){
//            turret.setTurretSetpoint(Math.toRadians(30.0));
//        }else{
//            turret.setTurretSetpoint(0.0);
//        }

        if(gamepad2.dpad_right){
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
        telemetry.addData("X", PoseEstimator.getPose().getX(DistanceUnit.INCH));
        telemetry.addData("Y", PoseEstimator.getPose().getY(DistanceUnit.INCH));
        telemetry.addData("Aim Vector", turret.getAverageAimVector());
        telemetry.addData("Distance from hive", turret.getDistanceFromHive());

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