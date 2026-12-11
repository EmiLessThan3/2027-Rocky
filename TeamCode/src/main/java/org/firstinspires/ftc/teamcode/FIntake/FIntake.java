package org.firstinspires.ftc.teamcode.FIntake;


import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;

import com.pedropathing.ivy.Command;

public class FIntake implements FIntakeConstants {

    private final FIntakeIO io;
    private final FIntakeIO.FIntakeIOInputs inputs = new FIntakeIO.FIntakeIOInputs();
    public FIntake(FIntakeIO io) { this.io = io;}

    public void periodic(){
        io.updateInputs(inputs);
    }

    public void fIntakeUp(){
        io.setPosition(fIntakeUpPos);
    }

    public void fIntakeDown(){
        io.setPosition(fIntakeDownPos);
    }

    public double getFIntakePosition(){
        return inputs.fIntakePos;
    }

    public Command commandFIntake () {
        return Command.build()
                .setStart(this::fIntakeDown)
                .setEnd(endCondition -> {
                    fIntakeUp();
                })
                .requiring(this);
    }

    public Command commandFIntakeDown = instant(this::fIntakeDown);
    public Command commandFIntakeUp = instant(this::fIntakeUp);
}
