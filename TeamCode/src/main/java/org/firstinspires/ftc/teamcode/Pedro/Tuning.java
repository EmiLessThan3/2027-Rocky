package org.firstinspires.ftc.teamcode.Pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.pedropathing.tuning.autotune.Procedure;
import com.pedropathing.tuning.autotune.Tuner;

import org.firstinspires.ftc.teamcode.Pedro.Procedures.ForesightTuner;
import org.firstinspires.ftc.teamcode.Pedro.Procedures.MecanumTuner;
import org.firstinspires.ftc.teamcode.Pedro.Procedures.PinpointTuner;
import org.firstinspires.ftc.teamcode.Pedro.Procedures.Tests;

public class Tuning {
    @Tuner
    public static Procedure mecanumTuner() {
        return new MecanumTuner();
    }

    @Tuner
    public static Procedure tests() {
        return new Tests(hardwareMap -> new Mecanum(hardwareMap, PedroConstants.drivetrainConfig), (hardwareMap -> new PinpointLocalizer(hardwareMap, PedroConstants.localizerConfig)), () -> new Foresight(PedroConstants.foresightConfig));
    }

    @Tuner
    public static Procedure pinpointTuner() {
        return new PinpointTuner();
    }

    @Tuner
    public static Procedure foresightTuner(){
        return new ForesightTuner(hardwareMap -> new PinpointLocalizer(hardwareMap, PedroConstants.localizerConfig), (hardwareMap) -> new Mecanum(hardwareMap, PedroConstants.drivetrainConfig));
    }
}