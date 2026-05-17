package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.config.Config;
import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.CommandScheduler;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.commands.BarCommand;
import org.firstinspires.ftc.teamcode.commands.BinCommand;
import org.firstinspires.ftc.teamcode.commands.DropCommand;
import org.firstinspires.ftc.teamcode.commands.GrabCommand;
import org.firstinspires.ftc.teamcode.commands.IntakeCommand;
import org.firstinspires.ftc.teamcode.commands.RestCommand;
import org.firstinspires.ftc.teamcode.commands.WallCommand;
import org.firstinspires.ftc.teamcode.subsystems.SUBarm;

@Config
@TeleOp(name = "Preseason testing", group = "1")
public class APreseasonOpMode extends CommandOpMode {

    hwRobot hw = new hwRobot();

    private SUBarm subsystem;
    private Rotation rotate;
    private Lift lift;
    private GamepadEx gamepad;

    @Override
    public void initialize() {
        hw.init(hardwareMap);

        gamepad = new GamepadEx(gamepad1);
        subsystem = new SUBarm(hw.claw, hw.wrist, hw.arm, hw.spin, telemetry);
        rotate = new Rotation(hw.Rotate, hw.armEncoder, telemetry);
        lift = new Lift(hw.lLift, hw.rLift, telemetry);

        //bindings
        gamepad.getGamepadButton(GamepadKeys.Button.A)
                .toggleWhenPressed(new GrabCommand(subsystem));
        gamepad.getGamepadButton(GamepadKeys.Button.B)
                .toggleWhenPressed(new DropCommand(subsystem));
        gamepad.getGamepadButton(GamepadKeys.Button.DPAD_RIGHT)
                .toggleWhenPressed(new IntakeCommand(subsystem, rotate, lift, gamepad));
        gamepad.getGamepadButton(GamepadKeys.Button.DPAD_DOWN)
                .toggleWhenPressed(new RestCommand(subsystem, rotate, lift));
        gamepad.getGamepadButton(GamepadKeys.Button.DPAD_LEFT)
                .toggleWhenPressed(new WallCommand(subsystem, rotate, lift));
        gamepad.getGamepadButton(GamepadKeys.Button.DPAD_UP)
                .toggleWhenPressed(new BinCommand(subsystem, rotate, lift));
        gamepad.getGamepadButton(GamepadKeys.Button.Y)
                .toggleWhenPressed(new BarCommand(subsystem, rotate, lift));

    }
}
