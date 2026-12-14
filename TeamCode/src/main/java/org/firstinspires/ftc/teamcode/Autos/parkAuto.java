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
import static com.pedropathing.paths.interpolator.Interpolator.linear;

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

@Autonomous (name = "parking auto")
public class parkAuto extends OpMode {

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
    private Pose park;
    private Pose startPoseScoring;


    private Command intakeAndTransfer(){
        return parallel(
                intake.commandIntake(),
                transfer.commandTransfer()
        );
    }

    private Path goPark(){
        return line(startPoseAudience, park).linear(startPoseAudience, park);
    }

    private void initPoses() {
        // Chain mirrorX and mirrorY across the field center (141.5 / 2 = 70.75) for a 180° rotation
        PoseFactory p = isRed
                ? PoseFactory.degrees()
                : PoseFactory.degrees().mirrorX(70.75).mirrorY(70.75);

        startPoseAudience         = p.of(8.5, 79.5, 90.0);
        park                      = p.of(12.5, 109.0, 90.0);
        startPoseScoring          = p.of(57.75, 8.5, 180);
    }


    private Command intakeAndTransferTimed(double waitMS){
        return race(
//                fIntake.commandFIntake(),
                intakeAndTransfer(),
                waitMs(waitMS)
        );
    }

    Command pause = waitMs(500); // waits 500ms


    private Command AutoAim(){
        return race(
                intakeAndTransferTimed(5000),
                shooter.commandRevShooter(),
                shooter.commandRevShooterRealTheOtherOneIsMechStop()
//                turret.commandTurretAutoAim()
        );

    }

    private Command turretAimTimedGO(){
        return race(
                turret.commandTurretSetpoint(90),
                waitMs(3500)

        );
    }
    private Command autoRoutineAudience() {
        return sequential(
                follow(follower, goPark())
        );
    }

    private Command autoRoutineScoring() {
        return sequential(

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
        PoseEstimator.init(hardwareMap, new Pose2D(DistanceUnit.INCH, isRed? -10.0 : 10.0, isRed? -63.4 : 63.4, AngleUnit.DEGREES, isRed? 180 : 0), false, false);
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
                isRed? -10.0 : 10.0,
                isRed ? -63.4 : 63.4,
                AngleUnit.DEGREES,
                isRed? 180 : 0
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
