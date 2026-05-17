package org.firstinspires.ftc.teamcode.subsystems;

import static org.firstinspires.ftc.teamcode.VariablesArm.Abar;
import static org.firstinspires.ftc.teamcode.VariablesArm.Abin;
import static org.firstinspires.ftc.teamcode.VariablesArm.Ain;
import static org.firstinspires.ftc.teamcode.VariablesArm.Arest;
import static org.firstinspires.ftc.teamcode.VariablesArm.Awall;
import static org.firstinspires.ftc.teamcode.VariablesClaw.Cclose;
import static org.firstinspires.ftc.teamcode.VariablesClaw.Copen;
import static org.firstinspires.ftc.teamcode.VariablesClaw.Sbar;
import static org.firstinspires.ftc.teamcode.VariablesClaw.Srest;
import static org.firstinspires.ftc.teamcode.VariablesClaw.Wbar;
import static org.firstinspires.ftc.teamcode.VariablesClaw.Wbin;
import static org.firstinspires.ftc.teamcode.VariablesClaw.Win;
import static org.firstinspires.ftc.teamcode.VariablesClaw.Wrest;
import static org.firstinspires.ftc.teamcode.VariablesClaw.Wwall;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.hwRobot;

/**
 * A gripper mechanism that grabs a stone from the quarry.
 * Centered around the Skystone game for FTC that was done in the 2019
 * to 2020 season.
 */
public class SUBarm extends SubsystemBase {

    private final Servo c;
    private final Servo w;
    private final Servo a;
    private final Servo s;

    private Telemetry t;

    public SUBarm(Servo c, Servo w, Servo a, Servo s, Telemetry t){
        this.c = c;
        this.w = w;
        this.a = a;
        this.s = s;
        this.t = t;
    }


    @Override
    public void periodic() {
        t.addData("Claw", c.getPosition());
        t.addData("Wrist", w.getPosition());
        t.addData("Arm", a.getPosition());
        t.addData("Spin", s.getPosition());
        t.update();
    }

    public void grab() {
        c.setPosition(Cclose);
    }

    public void drop() {
        c.setPosition(Copen);
    }

    public void wall(){
        c.setPosition(Copen);
        w.setPosition(Wwall);
        a.setPosition(Awall);
        s.setPosition(Srest);
    }

    public void bar(){
        w.setPosition(Wbar);
        a.setPosition(Abar);
        s.setPosition(Sbar);
    }

    public void bin (){
        w.setPosition(Wbin);
        a.setPosition(Abin);
        s.setPosition(Srest);
    }

    public void intake(){
        w.setPosition(Win);
        a.setPosition(Ain);
        s.setPosition(Srest);
    }

    public void rest() {
        w.setPosition(Wrest);
        a.setPosition(Arest);
        s.setPosition(Srest);
    }


}
