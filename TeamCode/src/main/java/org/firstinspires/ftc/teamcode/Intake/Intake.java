package org.firstinspires.ftc.teamcode.Intake;

import static com.pedropathing.ivy.commands.Commands.instant;

import com.pedropathing.ivy.Command;

public class Intake implements IntakeConstant{


    private final IntakeIO io;
    private final IntakeIO.IntakeIOInputs inputs = new IntakeIO.IntakeIOInputs();
    public Intake(IntakeIO io){
        this.io = io;
    }

    public void periodic(){
        io.updateInputs(inputs);
    }

    public void intake(){
        io.setIntakePower(intakePower);
    }

    public void intakeShooter(){io.setIntakePower(0.6);}

    public void outtake(){
        io.setIntakePower(outtakePower);
    }

    public void off(){ io.setIntakePower(0); }

    /**
     * @return The current of the Intake Motor in Amps
     */
    public double getIntakeCurrent() {return inputs.intakeCurrent;}

    /**
     * @return The power of the Intake Motor
     */
    public double getIntakePower() {return inputs.intakePower;}

    public Command commandIntake (){
        return Command.build()
            .setStart(this::intake)
            .setEnd(endCondition -> {
                off();
            })
            .requiring(this);
    }


}
