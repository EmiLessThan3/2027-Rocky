package org.firstinspires.ftc.teamcode.Autos;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;
import static com.pedropathing.api.Paths.through;
import static com.pedropathing.ivy.Scheduler.schedule;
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

import org.firstinspires.ftc.teamcode.Pedro.PedroConstants;

@Autonomous
public class Auto1 extends OpMode {

    private Follower follower;
    private final PoseFactory p = PoseFactory.degrees();

    private final Pose startPose = p.of(57.75, 8.5, 180);
    private final Pose garden = p.of(10.25, 8.5, 180);
    private final Pose cross1 = p.of(24, 24, 180);
    private final Pose cross2 = p.of(24, 60, 180);
    private final Pose cross3 = p.of(36, 108, 180);
    private final Pose cross4 = p.of(60.5, 126, 225);
    private final Pose flowerIntake = p.of(48, 127.5, 90);
    private final Pose shootFlower = p.of(60.5, 126, 225);

    private Path toGarden(){
        return line(startPose, garden).linear(startPose, garden);
    }

    private Path bezierToOtherSide(){
        return through(garden, cross1, cross2, cross3, cross4).linear(garden, cross4);
    }

    private Path toFlower(){
        return line(cross4, flowerIntake).linear(cross4, flowerIntake);
    }

    private Path shootFlowerPollen(){
        return line(flowerIntake, shootFlower).linear(flowerIntake, shootFlower);
    }

    private Command autoRoutine() {
        return sequential(
                follow(follower, toGarden()),
                follow(follower, bezierToOtherSide()),
                follow(follower, toFlower()),
                follow(follower, shootFlowerPollen())
        );
    }

    @Override
    public void init() {

        Scheduler.reset();
        follower = PedroConstants.create(hardwareMap);
        follower.setPose(startPose);
        follower.update();

    }

    @Override
    public void start() {
        schedule(autoRoutine());
    }

    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();

    }
}
