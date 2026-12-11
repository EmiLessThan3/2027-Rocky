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

    private final Pose startPoseAudience = p.of(57.75, 8.5, 180);
    private final Pose garden = p.of(10.25, 8.5, 180);
    private final Pose cross1 = p.of(24, 24, 180);
    private final Pose cross2 = p.of(24, 60, 180);
    private final Pose cross3 = p.of(36, 108, 180);
    private final Pose cross4 = p.of(60.5, 126, 225);
    private final Pose flowerIntakeMidpoint = p.of(58.96,112.9,135);
    private final Pose flowerIntake = p.of(48, 127.5, 90);
    private final Pose flowerIntakeShootMidpoint = p.of(48,117.5,90);
    private final Pose shootScoring = p.of(60.5, 126, 225);
    private final Pose startPoseScoring = p.of(57.75, 8.5, 180); //not correct, ignore for now
    private final Pose stealFromAlliancePartner = p.of(23.6, 82.5, 180);

    private Path toGarden(){
        return line(allianceFlipper(startPoseAudience), allianceFlipper(garden)).linear(allianceFlipper(startPoseAudience), allianceFlipper(garden));
    }

    private Path bezierToOtherSide(){
        return through(allianceFlipper(garden), allianceFlipper(cross1), allianceFlipper(cross2), allianceFlipper(cross3), allianceFlipper(cross4)).linear(allianceFlipper(garden), allianceFlipper(cross4));
    }

    private Path toFlower(){
        // return line(allianceFlipper(cross4), allianceFlipper(flowerIntake)).linear(allianceFlipper(cross4), allianceFlipper(flowerIntake));
        return curve(allianceFlipper(cross4), allianceFlipper(flowerIntakeMidpoint), allianceFlipper(flowerIntake)).linear(allianceFlipper(cross4), allianceFlipper(flowerIntake));
    }

    private Path shootFlowerPollen(){
        return line(allianceFlipper(flowerIntake), allianceFlipper(shootScoring)).linear(allianceFlipper(flowerIntake), allianceFlipper(shootScoring));
    }

    private Path goSteal(){
        return line(allianceFlipper(shootScoring), allianceFlipper(stealFromAlliancePartner)).linear(allianceFlipper(shootScoring), allianceFlipper(stealFromAlliancePartner));
    }

    private Path shootStolen(){
        return line(allianceFlipper(stealFromAlliancePartner), allianceFlipper(shootScoring)).linear(allianceFlipper(stealFromAlliancePartner), allianceFlipper(shootScoring));
    }

    private Command intakeAndTransfer(){
        return parallel(
                intake.commandIntake(),
                transfer.commandTransfer()
        );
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


    private Command AutoAim(){
        return parallel(
           //     intakeAndTransferTimed(0.0),
//                shooter.commandShooter(),
//                turret.commandTurretAutoAim()
        );

    }
    private Command autoRoutineAudience() {
        return sequential(
                AutoAim(),
                intakeAtGarden(),
                intakeAndTransferTimed(400),
                follow(follower, bezierToOtherSide()),
                AutoAim(),
                follow(follower, toFlower()),
                fIntake.commandFIntakeDown,
                intakeAndTransferTimed(1500),
                follow(follower, shootFlowerPollen()),
                fIntake.commandFIntakeUp,
                AutoAim(),
                intakeAndSteal()
        );
    }

    private Command autoRoutineScoring() {
        return sequential(
                AutoAim(),
                intakeAtGarden(),
                intakeAndTransfer(),
                follow(follower, bezierToOtherSide()),
                AutoAim(),
                follow(follower, toFlower()),
                intakeAndTransfer(),
                follow(follower, shootFlowerPollen()),
                AutoAim()
        );
    }

    @Override
    public void init_loop() {

        if (gamepad2.aWasPressed()) {

            isRed = !isRed;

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
        PoseEstimator.init(hardwareMap, new Pose2D(DistanceUnit.INCH, +63.5, -14.25, AngleUnit.DEGREES, -90.0), false, true);
        follower = PedroConstants.create(hardwareMap);
        shooter = new Shooter(new ShooterIOReal(hardwareMap));
        intake = new Intake(new IntakeIOReal(hardwareMap));
        transfer = new Transfer(new TransferIOReal(hardwareMap));
        turret = new Turret(new TurretIOReal(hardwareMap), isRed);
        fIntake = new FIntake(new FIntakeIOReal(hardwareMap));
        follower.update();

    }


    @Override
    public void start() {

        turret.setAlliance(isRed);

        if(!isAudience){
            follower.setPose(allianceFlipper(startPoseScoring));
            schedule(autoRoutineScoring());
        }else {
            follower.setPose(allianceFlipper(startPoseAudience));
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

    }

    public Pose allianceFlipper(Pose pose){

        if(isRed){
            return pose;
        }

        double flippedX = 141.5 - pose.x();
        double flippedHeading = (180.0 - pose.heading()) % 360.0;
        if (flippedHeading < 0) {
            flippedHeading += 360.0;
        }

        return( p.of(flippedX, pose.y(), flippedHeading));
    }
}
