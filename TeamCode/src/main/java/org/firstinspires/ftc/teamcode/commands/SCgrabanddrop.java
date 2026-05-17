package org.firstinspires.ftc.teamcode.commands;

import com.arcrobotics.ftclib.command.SequentialCommandGroup;

import org.firstinspires.ftc.teamcode.hwRobot;
import org.firstinspires.ftc.teamcode.subsystems.SUBarm;

public class SCgrabanddrop extends SequentialCommandGroup {

    hwRobot hw = new hwRobot();

    public SCgrabanddrop(SUBarm sub) {
        addCommands(
//            new WallCommand(sub),
//            new GrabCommand(sub),
//            new BarCommand(sub),
//            new DropCommand(sub)
        );
        addRequirements(sub);
    }
}
