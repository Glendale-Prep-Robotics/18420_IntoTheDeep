package org.firstinspires.ftc.teamcode.commands;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad2;

import com.arcrobotics.ftclib.command.CommandBase;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.Lift;
import org.firstinspires.ftc.teamcode.Rotation;
import org.firstinspires.ftc.teamcode.subsystems.SUBarm;

public class IntakeCommand extends CommandBase {
    @SuppressWarnings({"PMD.UnusedPrivateField", "PMD.SingularField"})

    private final SUBarm subsystem;
    private final Rotation rotate;
    private final Lift lift;
    private final GamepadEx one;

    public IntakeCommand(SUBarm subsystem, Rotation rotate, Lift lift, GamepadEx one) {
        this.subsystem = subsystem;
        this.rotate = rotate;
        this.lift = lift;
        this.one = one;

        addRequirements(subsystem);
    }

    @Override
    public void initialize() {
        subsystem.intake();
        rotate.RotateIn();
        lift.LiftIn();
    }

    @Override
    public boolean isFinished() {
        return true;
    }
}
