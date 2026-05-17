package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.teamcode.VariablesRotate.Rbar;
import static org.firstinspires.ftc.teamcode.VariablesRotate.Rhang;
import static org.firstinspires.ftc.teamcode.VariablesRotate.Rhang2;
import static org.firstinspires.ftc.teamcode.VariablesRotate.Rin;
import static org.firstinspires.ftc.teamcode.VariablesRotate.Rrest;
import static org.firstinspires.ftc.teamcode.VariablesRotate.Rwall;

import com.acmerobotics.dashboard.config.Config;
import com.arcrobotics.ftclib.command.SubsystemBase;
import com.arcrobotics.ftclib.controller.PIDController;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.robotcore.external.Telemetry;

@Disabled
@Config
    public class Rotation extends SubsystemBase {

        private PIDController controller;

        public static double p = 0.028, i = 0, d = 0, f = 0.05 ;

        public static double target = 0;
        public final static double degree_per_volt = 360 / 3.3;
        public static double rPower = 0;
        public static double offset = 218;

        public AnalogInput ELC;
        private final DcMotor Rotate;

        private Telemetry t;

        public Rotation(DcMotorEx r, AnalogInput a, Telemetry t){

            controller = new PIDController(p, i, d);
            controller.setPID(p, i, d);

            Rotate = r;
            ELC = a;

            Rotate.setDirection(DcMotorSimple.Direction.REVERSE);

            this.t = t;
        }

        public void periodic() {

            controller.setPID(p, i, d);

            double armPos = ELC.getVoltage() * degree_per_volt;
            double pid = controller.calculate(armPos, target);
            double ff = Math.cos(Math.toRadians(armPos / degree_per_volt - offset)) * f;
            double power = pid + ff;
            rPower = power;


            Rotate.setPower(power);

//            t.addData("Rotation", Rotate.getCurrentPosition());
//            t.addData("RotationTarget", Rotate.getTargetPosition());
//            t.update();
        }

        public void RotateRest(){
            target = Rrest + offset;
        }

        public void RotateIn(){
            target = Rin + offset;
        }

        public void RotateWall(){
            target = Rwall + offset;
        }

        public void RotateBar(){
            target = Rbar + offset;
        }

        public void RotateHang(){
           target = Rhang + offset;
        }

        public void RotateHang2(){
           target = Rhang2 + offset;
        }

    }
