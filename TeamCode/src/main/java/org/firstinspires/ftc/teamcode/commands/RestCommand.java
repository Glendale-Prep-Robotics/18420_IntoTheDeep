package org.firstinspires.ftc.teamcode.commands;

import com.arcrobotics.ftclib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Lift;
import org.firstinspires.ftc.teamcode.Rotation;
import org.firstinspires.ftc.teamcode.subsystems.SUBarm;

public class RestCommand extends CommandBase {
    @SuppressWarnings({"PMD.UnusedPrivateField", "PMD.SingularField"})

    private final SUBarm subsystem;
    private final Rotation rotate;
    private final Lift lift;

    public RestCommand(SUBarm subsystem, Rotation rotate, Lift lift) {
        this.subsystem = subsystem;
        this.rotate = rotate;
        this.lift = lift;

        addRequirements(subsystem);
    }

    @Override
    public void initialize() {
        subsystem.rest();
        rotate.RotateRest();
        lift.LiftRest();
    }

    @Override
    public boolean isFinished() {
        return true;
    }
}
