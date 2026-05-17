package org.firstinspires.ftc.teamcode.commands;

import com.arcrobotics.ftclib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Lift;
import org.firstinspires.ftc.teamcode.Rotation;
import org.firstinspires.ftc.teamcode.subsystems.SUBarm;

public class WallCommand extends CommandBase {
    @SuppressWarnings({"PMD.UnusedPrivateField", "PMD.SingularField"})

    private final SUBarm subsystem;
    private final Rotation rotate;
    private final Lift lift;

    public WallCommand(SUBarm subsystem, Rotation rotate, Lift lift) {
        this.subsystem = subsystem;
        this.rotate = rotate;
        this.lift = lift;

        addRequirements(subsystem);
        addRequirements(rotate);
    }

    @Override
    public void initialize() {
        subsystem.wall();
        rotate.RotateWall();
        lift.LiftWall();
    }

    @Override
    public boolean isFinished() {
        return true;
    }
}
