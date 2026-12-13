package org.firstinspires.ftc.teamcode.Autos;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;
import static com.pedropathing.api.Paths.through;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.race;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.FIntake.FIntake;
import org.firstinspires.ftc.teamcode.FIntake.FIntakeIOReal;
import org.firstinspires.ftc.teamcode.Intake.Intake;
import org.firstinspires.ftc.teamcode.Intake.IntakeIOReal;
import org.firstinspires.ftc.teamcode.Pedro.PedroConstants;
import org.firstinspires.ftc.teamcode.Shooter.Shooter;
import org.firstinspires.ftc.teamcode.Shooter.ShooterIOReal;
import org.firstinspires.ftc.teamcode.Transfer.Transfer;
import org.firstinspires.ftc.teamcode.Transfer.TransferIOReal;
import org.firstinspires.ftc.teamcode.Turret.Turret;
import org.firstinspires.ftc.teamcode.Turret.TurretIOReal;
import org.firstinspires.ftc.teamcode.math_utils.PoseEstimator;

@Autonomous (name = "Auton")
public class Auto1 extends OpMode {

    private Follower follower;
    private Shooter shooter;
    private Intake intake;
    private Turret turret;
    private Transfer transfer;
    private FIntake fIntake;
    private final PoseFactory p = PoseFactory.degrees();
    public boolean isRed;
    public boolean isAudience;

    private Pose startPoseAudience;
    private Pose garden;
    private Pose cross1, cross2, cross3, cross4;
    private Pose flowerIntakeMidpoint, flowerIntake, flowerIntakeShootMidpoint;
    private Pose shootScoring, startPoseScoring, stealFromAlliancePartner;
    private Pose park;
    private Pose parkMidPoint;


    private Path toGarden(){
        return line(startPoseAudience,(garden)).linear((startPoseAudience), (garden));
    }

    private Path bezierToOtherSide(){
        return through((garden), (cross1), (cross2), (cross3), (cross4)).linear((garden), (cross4));
    }

    private Path toFlower(){
        // return line(allianceFlipper(cross4), allianceFlipper(flowerIntake)).linear(allianceFlipper(cross4), allianceFlipper(flowerIntake));
        return curve((cross4), (flowerIntakeMidpoint), (flowerIntake)).linear((cross4), (flowerIntake));
    }

    private Path shootFlowerPollen(){
        return line((flowerIntake), (shootScoring)).linear((flowerIntake), (shootScoring));
    }

    private Path goSteal(){
        return line((shootScoring), (stealFromAlliancePartner)).linear((shootScoring), (stealFromAlliancePartner));
    }

    private Path shootStolen(){
        return line((stealFromAlliancePartner), (shootScoring)).linear((stealFromAlliancePartner), (shootScoring));
    }

    private Path goBackShoot(){
        return line(garden, startPoseAudience).linear(garden, startPoseAudience);
    }

    private Command intakeAndTransfer(){
        return parallel(
                intake.commandIntake(),
                transfer.commandTransfer()
        );
    }

    private Path goPark(){
        return curve(startPoseAudience,parkMidPoint,park).linear(startPoseAudience,park);
    }

    private void initPoses() {
        // Chain mirrorX and mirrorY across the field center (141.5 / 2 = 70.75) for a 180° rotation
        PoseFactory p = isRed
                ? PoseFactory.degrees()
                : PoseFactory.degrees().mirrorX(70.75).mirrorY(70.75);

        startPoseAudience         = p.of(57.75, 8.5, 180);
        garden                    = p.of(10.25, 8.5, 180);
        cross1                    = p.of(24, 24, 180);
        cross2                    = p.of(24, 60, 180);
        cross3                    = p.of(36, 108, 180);
        cross4                    = p.of(60.5, 126, 225);
        flowerIntakeMidpoint      = p.of(58.96, 112.9, 135);
        flowerIntake              = p.of(48, 127.5, 90);
        flowerIntakeShootMidpoint = p.of(48, 117.5, 90);
        shootScoring              = p.of(60.5, 126, 225);
        startPoseScoring          = p.of(57.75, 8.5, 180);
        stealFromAlliancePartner  = p.of(23.6, 82.5, 180);
        parkMidPoint = p.of(24, 36, 180);
        park = p.of(13.0, 101.0, 270);
    }

    private Command intakeAndSteal(){
        return parallel(
                intake.commandIntake(),
                follow(follower, goSteal())

        );
    }

    private Command intakeAndTransferTimed(double waitMS){
        return race(
//                fIntake.commandFIntake(),
                intakeAndTransfer(),
                waitMs(waitMS)
        );
    }

    private Command intakeAtGarden(){
        return race(
                follow(follower, toGarden()),
                intakeAndTransfer()
        );
    }

    Command pause = waitMs(500); // waits 500ms


    private Command AutoAimPreRev(){
        return race(
                intakeAndTransferTimed(1500),
                shooter.commandRevShooterRealTheOtherOneIsMechStop()
//                turret.commandTurretAutoAim()
        );

    }

    private Command AutoAim(){
        return race(
                intakeAndTransferTimed(2000),
                shooter.commandRevShooterRealTheOtherOneIsMechStop(),
                shooter.commandJustMechStopOut()
//                turret.commandTurretAutoAim()
        );

    }

    private Command turretAimTimedGO(double angle){
        return race(
                turret.commandTurretSetpoint(angle),
                waitMs(1700)

        );
    }

    private Command stopoutithink(){
        return race(
                shooter.commandJustMechStopOut(),
                waitMs(3500)

        );
    }

    private Command mechStopIn(){
        return race(
                shooter.commandJustMechStopIn(),
                waitMs(1000)

        );
    }

    private Command goToParkFlowerDown(){
        return parallel(
                follow(follower, goPark()),
                fIntake.commandFIntakeUp
        );
    }


    private Command autoRoutineAudience() {
        return sequential(
                mechStopIn(),
                turretAimTimedGO(90.0),
                AutoAimPreRev(),
                AutoAim(),
                mechStopIn(),
                intakeAtGarden(),
                intakeAndTransferTimed(400),
                follow(follower, goBackShoot()),
                turretAimTimedGO(90.0),
                AutoAimPreRev(),
                AutoAim(),
                mechStopIn(),
                goToParkFlowerDown()


////                shooter.commandStopShooter(),
//                intakeAtGarden(),
//                intakeAndTransferTimed(400),
//                follow(follower, bezierToOtherSide()),
//                turret.commandTurretSetpoint(-30),
//                AutoAimPreRev(),
//                shooter.commandStopShooter(),
//                follow(follower, toFlower()),
//                fIntake.commandFIntakeDown,
//                intakeAndTransferTimed(1500),
//                follow(follower, shootFlowerPollen()),
//                fIntake.commandFIntakeUp,
//                turret.commandTurretSetpoint(-30),
//                AutoAimPreRev(),
//                shooter.commandStopShooter(),
//                intakeAndSteal()
        );
    }

    private Command autoRoutineScoring() {
        return sequential(
                AutoAimPreRev(),
                intakeAtGarden(),
                intakeAndTransfer(),
                follow(follower, bezierToOtherSide()),
                AutoAimPreRev(),
                follow(follower, toFlower()),
                intakeAndTransfer(),
                follow(follower, shootFlowerPollen()),
                AutoAimPreRev()
        );
    }

    @Override
    public void init_loop() {

        if (gamepad2.aWasPressed()) {

            isRed = !isRed;
            turret.setAlliance(isRed);

        }
        if (gamepad2.bWasPressed()) {

            isAudience = !isAudience;

        }

        telemetry.addLine("[G2 A] Auto Alliance Color: " + (isRed ? "RED" : "BLUE"));
        telemetry.addLine("[G2 B] Auto Starting Side: " + (isAudience? "AUDIENCE SIDE" : "SCORING SIDE"));
        telemetry.update();

    }

    @Override
    public void init() {

        Scheduler.reset();
        PoseEstimator.init(hardwareMap, new Pose2D(DistanceUnit.INCH, isRed? 63.5 : -63.5, isRed? -14.25 : 14.25, AngleUnit.DEGREES, isRed? -90.0 : 90), false, false);
        follower = PedroConstants.create(hardwareMap);
        shooter = new Shooter(new ShooterIOReal(hardwareMap), isRed);
        intake = new Intake(new IntakeIOReal(hardwareMap));
        transfer = new Transfer(new TransferIOReal(hardwareMap));
        turret = new Turret(new TurretIOReal(hardwareMap), isRed);
        fIntake = new FIntake(new FIntakeIOReal(hardwareMap));
        follower.update();

    }


    @Override
    public void start() {

        initPoses();
        turret.setAlliance(isRed);
        shooter.setShooterAlliance(isRed);

        PoseEstimator.setPosition(new Pose2D(
                DistanceUnit.INCH,
                isRed? 63.5 : -63.5,
                isRed ? -14.25 : 14.25,
                AngleUnit.DEGREES,
                isRed? -90.0 : 90
        ));

        if(!isAudience){
            follower.setPose((startPoseScoring));
            schedule(autoRoutineScoring());
        }else {
            follower.setPose((startPoseAudience));
            schedule(autoRoutineAudience());
        }
        follower.update();


    }

    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();
        shooter.periodic();
        turret.periodic();
        intake.periodic();
        transfer.periodic();
        fIntake.periodic();
        PoseEstimator.periodic();

    }


    @Override
    public void stop(){
       // PoseEstimator.setPosition(new Pose2D(DistanceUnit.INCH, 72 - PoseEstimator.getPose().getY(DistanceUnit.INCH),72 - PoseEstimator.getPose().getX(DistanceUnit.INCH), AngleUnit.RADIANS, PoseEstimator.getPose().getHeading(AngleUnit.RADIANS) + Math.PI/2));
        //PoseEstimator.setPosition(new Pose2D(DistanceUnit.INCH, PoseEstimator.getPose().getX(DistanceUnit.INCH), PoseEstimator.getPose().getY(DistanceUnit.INCH), AngleUnit.RADIANS, PoseEstimator.getPose().getHeading(AngleUnit.RADIANS)));

        PoseEstimator.setPosition(new Pose2D(DistanceUnit.INCH, 72 - follower.pose().y(),follower.pose().x() - 72, AngleUnit.RADIANS, follower.pose().heading() + Math.PI/2));

    }

}
