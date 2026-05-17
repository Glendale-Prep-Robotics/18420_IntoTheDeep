package org.firstinspires.ftc.teamcode;

//import static org.firstinspires.ftc.teamcode.ServoSpeed.ksu;
import static org.firstinspires.ftc.teamcode.Rotation.degree_per_volt;
import static org.firstinspires.ftc.teamcode.Rotation.offset;
import static org.firstinspires.ftc.teamcode.Rotation.target;
import static org.firstinspires.ftc.teamcode.VariablesArm.Aauto;
import static org.firstinspires.ftc.teamcode.VariablesArm.Abar;
import static org.firstinspires.ftc.teamcode.VariablesArm.Abar2;
import static org.firstinspires.ftc.teamcode.VariablesArm.Abin;
import static org.firstinspires.ftc.teamcode.VariablesArm.Adown;
import static org.firstinspires.ftc.teamcode.VariablesArm.Ain;
import static org.firstinspires.ftc.teamcode.VariablesArm.Arest;
import static org.firstinspires.ftc.teamcode.VariablesArm.Awall;
import static org.firstinspires.ftc.teamcode.VariablesClaw.Cclose;
import static org.firstinspires.ftc.teamcode.VariablesClaw.Copen;
import static org.firstinspires.ftc.teamcode.VariablesClaw.Sbar;
import static org.firstinspires.ftc.teamcode.VariablesClaw.Sbinauto3;
import static org.firstinspires.ftc.teamcode.VariablesClaw.Srest;
import static org.firstinspires.ftc.teamcode.VariablesClaw.Sslide1;
import static org.firstinspires.ftc.teamcode.VariablesClaw.Sslide2;
import static org.firstinspires.ftc.teamcode.VariablesClaw.Sslide3;
import static org.firstinspires.ftc.teamcode.VariablesClaw.Wbarauto;
import static org.firstinspires.ftc.teamcode.VariablesClaw.Wbinauto;
import static org.firstinspires.ftc.teamcode.VariablesClaw.Wbar;
import static org.firstinspires.ftc.teamcode.VariablesClaw.Wbar2;
import static org.firstinspires.ftc.teamcode.VariablesClaw.Wbin;
import static org.firstinspires.ftc.teamcode.VariablesClaw.Win;
import static org.firstinspires.ftc.teamcode.VariablesClaw.Wrest;
import static org.firstinspires.ftc.teamcode.VariablesClaw.Wwall;
import static org.firstinspires.ftc.teamcode.VariablesClaw.s90;
import static org.firstinspires.ftc.teamcode.VariablesDelay.green;
import static org.firstinspires.ftc.teamcode.VariablesDelay.off;
import static org.firstinspires.ftc.teamcode.VariablesDelay.pink;
import static org.firstinspires.ftc.teamcode.VariablesDelay.red;
import static org.firstinspires.ftc.teamcode.VariablesLift.Lrest;
import static org.firstinspires.ftc.teamcode.VariablesPTO.LPrest;
import static org.firstinspires.ftc.teamcode.VariablesPTO.RPrest;
import static org.firstinspires.ftc.teamcode.VariablesRotate.Rbar;
import static org.firstinspires.ftc.teamcode.VariablesRotate.Rbar2;
import static org.firstinspires.ftc.teamcode.VariablesRotate.Rin;
import static org.firstinspires.ftc.teamcode.VariablesRotate.Rrest;
import static org.firstinspires.ftc.teamcode.VariablesRotate.Rwall;
//import org.firstinspires.ftc.teamcode.common.commandbase.subsystem.Rotate


import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.arcrobotics.ftclib.controller.PIDController;
import com.qualcomm.hardware.rev.RevColorSensorV3;
import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;


// intake voltage: .098
// resting voltage: 1

public class hwRobot {
    HardwareMap hm = null;
    PinpointDrive drive = null;
    public AnalogInput armEncoder = null;
    public Rotation rotation = null;

    public DcMotor lLift = null;
    public DcMotor rLift = null;
    public DcMotorEx Rotate = null;

    public Servo claw = null;
    public Servo wrist = null;
    public Servo spin = null;

    public Servo Lpto = null;
    public Servo Rpto = null;

    public PIDController controller = null;

    public Servo arm = null;

    public RevColorSensorV3 colorSensor = null;
    float gain = 2;
    public Servo Light = null;

    public Lift lift = null;
    public hwRobot() {}

    Telemetry telem = null;

    //DRIVE MOTORS ALL CH
    //  LF: 0, LB: 1, RB: 2, RF: 3
    //Pinpoint CH I2C 1
    // Limelight IP: 172.28.0.1

    public void init(HardwareMap hmap) {
        hm = hmap;
        armEncoder = hm.get(AnalogInput.class,"ELC"); //CH Analog Input 0 or 1

        arm = hm.get(Servo.class, "A"); //CH0
        spin = hm.get(Servo.class, "S"); //CH1
        wrist = hm.get(Servo.class, "W"); //CH2
        claw = hm.get(Servo.class, "C"); //CH3
        Light = hm.get(Servo.class, "L"); //CH5

        lLift = hm.get(DcMotor.class, "LL"); //EH0 motor
        rLift = hm.get(DcMotor.class, "RL"); //EH1 motor
        Rotate = hm.get(DcMotorEx.class, "R"); //EH2 motor

        Lpto = hm.get(Servo.class, "LP"); //EH0
        Rpto = hm.get(Servo.class, "RP"); //EH1

        drive = new PinpointDrive(hmap,new Pose2d(0,0,0));

        Light.setPosition(.277);

        claw.setDirection(Servo.Direction.REVERSE);
        claw.setPosition(Cclose);

        wrist.setDirection(Servo.Direction.FORWARD);
        wrist.setPosition(Win);

        spin.setDirection(Servo.Direction.FORWARD);
        spin.setPosition(Srest);

        arm.setDirection(Servo.Direction.FORWARD);
        arm.setPosition(Arest);

        Lpto.setDirection(Servo.Direction.FORWARD);
        Lpto.setPosition(LPrest);

        Rpto.setDirection(Servo.Direction.REVERSE);
        Rpto.setPosition(RPrest);

        lift = new Lift(lLift,rLift, telem);
            lLift.setTargetPosition(Lrest);
            rLift.setTargetPosition(Lrest);

        rotation = new Rotation(Rotate, armEncoder, telem);
           rotation.RotateRest();
           Rotate.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public class MoveClaw implements Action{
        double c;
        public MoveClaw(double c) {
            this.c = c;
        }

        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            telemetryPacket.put("claw position ", c);
            claw.setPosition(c);
            return false;
        }
    }

    public class MoveArm implements Action{
        double c;
        public MoveArm(double c) {
            this.c = c;
        }

        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            telemetryPacket.put("arm position ", c);
            arm.setPosition(c);
            return false;
        }
    }

    public class MoveWrist implements Action{
        double c;
        public MoveWrist(double c) {
            this.c = c;
        }

        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            telemetryPacket.put("wrist position ", c);
            wrist.setPosition(c);
            return false;
        }
    }

    public class MovePTO implements Action{
        double c;
        public MovePTO(double c) {
            this.c = c;
        }

        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            Rpto.setPosition(c);
            Lpto.setPosition(c);
            return false;
        }
    }

    public class MoveSpin implements Action{
        double c;
        public MoveSpin(double c) {
            this.c = c;
        }

        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            telemetryPacket.put("spin position ", c);
            spin.setPosition(c);
            return false;
        }
    }

    public class LightUp implements Action{
        double c;
        public LightUp(double c) {
            this.c = c;
        }

        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            Light.setPosition(c);
            return false;
        }
    }

    public class Rotate implements Action{
        double t;
        public Rotate(double t) {this.t = t;}

        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            target = t + offset;
            rotation.periodic();
            return Math.abs(target - rotation.ELC.getVoltage() * degree_per_volt) > 10;
        }
    }

    public class Rotate1 implements Action{
        public Rotate1(){}

        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            rotation.periodic();
            return true;
        }
    }
    public Action RotateAlways(){return new Rotate1();}

    public Action CC(){
        return new MoveClaw(Cclose);
    }
    public Action CO(){
        return new MoveClaw(Copen);
    }

    public Action RRest() {return new Rotate(Rrest);}
    public Action Rbar1(){return new Rotate(Rbar);}
    public Action RIn(){return new Rotate(Rin);}
    public Action RBar2(){return new Rotate(Rbar2);}
    public Action RWall(){return new Rotate(Rwall);}

    public Action ABar2(){return new MoveArm(Abar2);}
    public Action ARest(){
        return new MoveArm(Arest);
    }
    public Action ABin(){
        return new MoveArm(Abin);
    }
    public Action AIn(){
        return new MoveArm(Ain);
    }
    public Action Adown(){
        return new MoveArm(Adown);
    }
    public Action Awall(){
        return new MoveArm(Awall);
    }
    public Action AWall(){return new MoveArm(Awall);}
    public Action Aauto(){return new MoveArm(Aauto);}
    public Action ABar1(){return new MoveArm(Abar);}

    public Action WBar2(){return new MoveWrist(Wbar2);}
    public Action WWall(){return new MoveWrist(Wwall);}
    public Action WAuto(){return new MoveWrist(Wbinauto);}
    public Action WBin(){
        return new MoveWrist(Wbin);
    }
    public Action WIn(){
        return new MoveWrist(Win);
    }
    public Action Wrest(){
        return new MoveWrist(Wrest);
    }
    public Action WBar(){return new MoveWrist(Wbar);}
    public Action WLow(){return new MoveWrist(Wbarauto);}
    public Action LBin(){return new InstantAction(()->lift.LiftBin());}

    public Action LBinIn1(){return new InstantAction(()->lift.LiftBinIn1());}
    public Action LBinIn2(){return new InstantAction(()->lift.LiftBinIn2());}
    public Action LBinIn3(){return new InstantAction(()->lift.LiftBinIn3());}
    public Action LBarIn1(){return new InstantAction(()->lift.LiftBarIn1());}
    public Action LBarIn2(){return new InstantAction(()->lift.LiftBarIn2());}
    public Action LBarIn3(){return new InstantAction(()->lift.LiftBarIn3());}
    public Action LRest(){return new InstantAction(()->lift.LiftRest());}
    public Action LBar1(){return new InstantAction(() -> lift.LiftBar());}
    public Action LBar2(){return new InstantAction(() -> lift.LiftBar2());}
    public Action LSlide1(){return new InstantAction(() -> lift.LiftSlide1());}
    public Action LSlide2(){return new InstantAction(() -> lift.LiftSlide2());}
    public Action LSlide3(){return new InstantAction(() -> lift.LiftSlide3());}
    public Action Lforin(){return new InstantAction(()-> lift.LiftSafe());}

    public Action SSlide1(){return new MoveSpin(Sslide1);}
    public Action Sin3(){
        return new MoveSpin(Sbinauto3);
    }
    public Action Srest(){
        return new MoveSpin(Srest);
    }
    public Action SBar1(){return new MoveSpin(Sbar);}
    public Action SSlide2(){return new MoveSpin(Sslide2);}
    public Action S90(){return new MoveSpin(s90);}
    public Action SSlide3(){return new MoveSpin(Sslide3);}
    public Action Swall(){return new MoveSpin(Srest);}

    public Action Red(){return new LightUp(red);}
    public Action Green(){return new LightUp(green);}
    public Action Pink(){return new LightUp(pink);}

    public Action Off(){return new LightUp(off);}



    public Action Rest(){
        return new SequentialAction(
                CO(),
                RRest(),
                ARest(),
                Wrest(),
                new SleepAction(0.5),
                LRest());
    }

    public Action BarRest(){
        return new SequentialAction(
                CO(),
                new SleepAction(.1),
                LRest(),
                new SleepAction(.2),
//                RRest(),
                AIn(),
                Wrest());
    }

    public Action RestFromIn(){
        return new SequentialAction(
//                new SleepAction(.2),
                AIn(),
                LRest(),
                new SleepAction(0.3),
                Srest(),
                Wrest(),
                RRest(),
                ARest());
    }
    public Action RestFromBarIn(){
                return new SequentialAction(
                        Awall(),
                        LRest(),
                        Srest(),
                        RRest(),
                        WLow()
                );
    }

    public Action Bin(){
        return new SequentialAction(
//                RRest(),
//                new SleepAction(.1),
                LBin(),
                new SleepAction(.6),
                ABin(),
                WBin()
        );
    }
    public Action In(){
        return new SequentialAction(
                AIn(),
                WIn(),
                Lforin(),
//                new SleepAction(.1),
                RIn(),
                LBinIn1()
        );
    }
    public Action BucketIn2(){
        return new SequentialAction(
                AIn(),
                Lforin(),
                WIn(),
                RIn(),
//                new SleepAction(.5),
                LBinIn2()
        );
    }
    public Action BucketIn3(){
        return new SequentialAction(
                AIn(),
                Lforin(),
                WIn(),
                RIn(),
                Sin3(),
//                new SleepAction(.5),
                LBinIn3()
        );
    }
    public Action BarIn1(){
        return new SequentialAction(
                AIn(),
                WIn(),
                Lforin(),
                RIn(),
                LBarIn1()
        );
    }
    public Action BarIn2(){
        return new SequentialAction(
                AIn(),
                WIn(),
                Lforin(),
                RIn(),
                LBarIn2()
        );
    }
    public Action BarIn3(){
        return new SequentialAction(
                AIn(),
                WIn(),
                Lforin(),
                RIn(),
                SSlide1(),
                LBarIn3()
        );
    }

    public Action Bar1(){
        return new SequentialAction(
                ABar1(),
                WBar(),
                Rbar1(),
                LBar1(),
                SBar1()
        );
    }

    public Action Bar2(){
        return new SequentialAction(
                ABar2(),
                WBar2(),
                RBar2(),
                LBar2()
        );
    }

    public Action Wall(){
        return new SequentialAction(
                AWall(),
                WWall(),
                RWall(),
                LRest(),
                Swall()


        );
    }
}