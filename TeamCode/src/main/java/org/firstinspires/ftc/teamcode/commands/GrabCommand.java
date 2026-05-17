package org.firstinspires.ftc.teamcode.commands;

import com.arcrobotics.ftclib.command.CommandBase;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.subsystems.SUBarm;

public class GrabCommand extends CommandBase {
    @SuppressWarnings({"PMD.UnusedPrivateField", "PMD.SingularField"})

    private SUBarm subsystem;

    double DONE_TIME = 5;

    ElapsedTime timer;

    public GrabCommand(SUBarm subsystem) {

        this.subsystem = subsystem;
        addRequirements(subsystem);

//        timer = new ElapsedTime();
    }

    @Override
    public void initialize() {
        subsystem.grab();

//        timer.reset();
    }

    @Override
    public boolean isFinished() {
        return true;
    }
}