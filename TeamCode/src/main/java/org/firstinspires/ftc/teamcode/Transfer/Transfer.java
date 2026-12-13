package org.firstinspires.ftc.teamcode.Transfer;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.Intake.IntakeIO;

public class Transfer implements TransferConstants{

    private final TransferIO io;
    private final TransferIO.TransferIOInputs inputs = new TransferIO.TransferIOInputs();
    public Transfer(TransferIO io){
        this.io = io;
    }

    public void periodic(){
        io.updateInputs(inputs);
    }

    public void feed(){
        io.setTransferPower(feedPower);
    }

    public void feedShooter() {io.setTransferPower(-0.6);}

    public void backfeed(){
        io.setTransferPower(backfeedPower);
    }

    public void off(){ io.setTransferPower(0); }

    /**
     * @return the current of the Transfer Motor in Amps
     */
    public double getTransferCurrent(){
        return inputs.transferCurrent;
    }

    public Command commandTransfer () {
        return Command.build()
                .setStart(this::feed)
                .setEnd(endCondition -> {
                    off();
                })
                .requiring(this);
    }
}
