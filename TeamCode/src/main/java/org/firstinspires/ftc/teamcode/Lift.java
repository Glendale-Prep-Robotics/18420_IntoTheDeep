package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.teamcode.VariablesLift.Lbar;
import static org.firstinspires.ftc.teamcode.VariablesLift.Lbar2;
import static org.firstinspires.ftc.teamcode.VariablesLift.Lbarauto1;
import static org.firstinspires.ftc.teamcode.VariablesLift.Lbarauto2;
import static org.firstinspires.ftc.teamcode.VariablesLift.Lbarauto3;
import static org.firstinspires.ftc.teamcode.VariablesLift.Lbin;
import static org.firstinspires.ftc.teamcode.VariablesLift.Lhang1;
import static org.firstinspires.ftc.teamcode.VariablesLift.Lhang2;
import static org.firstinspires.ftc.teamcode.VariablesLift.Lbinauto1;
import static org.firstinspires.ftc.teamcode.VariablesLift.Lbinauto2;
import static org.firstinspires.ftc.teamcode.VariablesLift.Lbinauto3;
import static org.firstinspires.ftc.teamcode.VariablesLift.Lmax;
import static org.firstinspires.ftc.teamcode.VariablesLift.Lmin;
import static org.firstinspires.ftc.teamcode.VariablesLift.Lrest;
import static org.firstinspires.ftc.teamcode.VariablesLift.Lslide1;
import static org.firstinspires.ftc.teamcode.VariablesLift.Lslide2;
import static org.firstinspires.ftc.teamcode.VariablesLift.Lslide3;
import static org.firstinspires.ftc.teamcode.VariablesLift.Lspeed;
import static org.firstinspires.ftc.teamcode.VariablesLift.Lwall;
import static org.firstinspires.ftc.teamcode.VariablesLift.ManualSlides;
import static org.firstinspires.ftc.teamcode.VariablesLift.safety;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class Lift extends SubsystemBase {

    private ElapsedTime timer = new ElapsedTime();
    public DcMotor left;
    public DcMotor right;
    private Telemetry t;
    int target = 0;
    double lastError = 0;
    double sum = 0;

    public Lift(DcMotor ll, DcMotor rl, Telemetry t) {
        this.left = ll;
        this.right = rl;

        right.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        right.setTargetPosition(Lrest);
        right.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        right.setPower(Lspeed);
        right.setDirection(DcMotorSimple.Direction.FORWARD);

        left.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        left.setTargetPosition(Lrest);
        left.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        left.setPower(Lspeed);
        left.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    @Override
    public void periodic(){
//        t.addData("LiftCurrent", left.getCurrentPosition());
//        t.addData("LiftTarget", left.getTargetPosition());
//        t.update();
    }


    public void LiftSafe(){
        left.setTargetPosition(safety);
        right.setTargetPosition(safety);
    }
    public void LiftBin(){
        left.setTargetPosition(Lbin);
        right.setTargetPosition(Lbin);
    }
    public void LiftBar(){
        left.setTargetPosition(Lbar);
        right.setTargetPosition(Lbar);
    }
    public void LiftBar2(){
        left.setTargetPosition(Lbar2);
        right.setTargetPosition(Lbar2);
    }
    public void LiftWall(){
        left.setTargetPosition(Lwall);
        right.setTargetPosition(Lwall);
    }
    public void LiftHang1(){
        left.setTargetPosition(Lhang1);
        right.setTargetPosition(Lhang1);
    }
    public void LiftHang2(){
        left.setTargetPosition(Lhang2);
        right.setTargetPosition(Lhang2);
    }
    public void LiftRest(){
        left.setTargetPosition(Lrest);
        right.setTargetPosition(Lrest);
    }
    public void LiftBinIn1(){
        left.setTargetPosition(Lbinauto1);
        right.setTargetPosition(Lbinauto1);
    }
    public void LiftBinIn2(){
        left.setTargetPosition(Lbinauto2);
        right.setTargetPosition(Lbinauto2);
    }
    public void LiftBinIn3(){
        left.setTargetPosition(Lbinauto3);
        right.setTargetPosition(Lbinauto3);
    }
    public void LiftBarIn1(){
        left.setTargetPosition(Lbarauto1);
        right.setTargetPosition(Lbarauto1);
    }
    public void LiftBarIn2(){
        left.setTargetPosition(Lbarauto2);
        right.setTargetPosition(Lbarauto2);
    }
    public void LiftBarIn3(){
        left.setTargetPosition(Lbarauto3);
        right.setTargetPosition(Lbarauto3);
    }
    public void LiftSlide1(){
        left.setTargetPosition(Lslide1);
        right.setTargetPosition(Lslide1);
    }
    public void LiftSlide2(){
        left.setTargetPosition(Lslide2);
        right.setTargetPosition(Lslide2);
    }
    public void LiftSlide3(){
        left.setTargetPosition(Lslide3);
        right.setTargetPosition(Lslide3);
    }
    public void LiftIn(){
        left.setTargetPosition(Lmax);
        right.setTargetPosition(Lmax);
    }
    public void Move(double y){
        int newLeft = (int) (left.getCurrentPosition() + ManualSlides *-y);
        int newRight = (int) (right.getCurrentPosition() + ManualSlides *-y);

        if (newLeft > Lmax){
            newLeft = Lmax;
        }
        if (newRight > Lmax){
            newRight = Lmax;
        }
        if (newLeft < Lmin){
            newLeft = Lmin;
        }
        if (newRight < Lmin){
            newRight = Lmin;
        }

        left.setTargetPosition(newLeft);
        right.setTargetPosition(newRight);
    }
}