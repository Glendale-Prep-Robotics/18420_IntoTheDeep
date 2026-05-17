package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.teamcode.VariablesDelay.coords;

import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.AngularVelConstraint;
import com.acmerobotics.roadrunner.ParallelAction;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.ProfileAccelConstraint;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.TrajectoryActionBuilder;
import com.acmerobotics.roadrunner.TranslationalVelConstraint;
import com.acmerobotics.roadrunner.TurnConstraints;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

// RR-specific imports

//import org.firstinspires.ftc.teamcode.AutoHardware.AutoArm;


@Config
@Autonomous(name="BFour", group = "Bucket")
public class BucketFour extends LinearOpMode {

    public static double Xbin = -53, Ybin = -47, angle = 128;
    @Override
    public void runOpMode() {
        // Pose2d RedBucketPose = new Pose2d(12, -60, Math.toRadians(90));
        //Pose2d RedObservePose = new Pose2d(-18, -60, Math.toRadians(90));
        Pose2d BlueBucketPose = new Pose2d(12, 60, Math.toRadians(-90));
        Pose2d BlueObservePose = new Pose2d(-18, 60, Math.toRadians(-90));

        Vector2d DEEP_END_POINT_RED = new Vector2d(60, -60);
        Vector2d SHALLOW_END_POINT_RED = new Vector2d(48, -60);
        Vector2d DEEP_END_POINT_BLUE = new Vector2d(-60, 60);
        Vector2d SHALLOW_END_POINT_BLUE = new Vector2d(48, 50);

        //MecanumDrive drive = new MecanumDrive(hardwareMap, BlueObservePose);
        //AutoArm arm = new AutoArm(hardwareMap);
        //AutoArm claw = new AutoArm(hardwareMap);
        //Claw claw = new Claw(hardwareMap);
        //Lift lift = new Lift(hardwareMap);
//        MecanumDrive drive = new MecanumDrive(hardwareMap, BlueObservePose);
        hwRobot robot = new hwRobot();
        robot.init(hardwareMap);
        robot.RRest();


        robot.drive.pose = new Pose2d(-39,-60,Math.toRadians(0));



        TrajectoryActionBuilder drivetobucket = robot.drive.actionBuilder(new Pose2d(-39, -62, Math.toRadians(0)))
                .strafeToLinearHeading(new Vector2d(Xbin, Ybin),Math.toRadians(45))
                .endTrajectory();
        TrajectoryActionBuilder rightsample = drivetobucket.fresh()
                .turnTo(Math.toRadians(83))
                .endTrajectory();
        TrajectoryActionBuilder turntobinONE = rightsample.fresh()
                .turnTo(Math.toRadians(45))
                .endTrajectory();
        TrajectoryActionBuilder middlesample = turntobinONE.fresh()
                .turnTo(Math.toRadians(106), new TurnConstraints(5, -5, 5))
                .endTrajectory();
        TrajectoryActionBuilder turntobinTWO = middlesample.fresh()
                .turnTo(Math.toRadians(45))
                .endTrajectory();
        TrajectoryActionBuilder leftsample = turntobinTWO.fresh()
                .strafeToLinearHeading(new Vector2d(-53, -43), Math.toRadians(angle), new AngularVelConstraint(10), new ProfileAccelConstraint(-10,10))
//                .turnTo(Math.toRadians(angle))
                .endTrajectory();
        TrajectoryActionBuilder turntobinTHREE = leftsample.fresh()
                .strafeToLinearHeading(new Vector2d(Xbin, Ybin),Math.toRadians(45), new AngularVelConstraint(10), new ProfileAccelConstraint(-10,10))
//                .turnTo(Math.toRadians(45))
                .endTrajectory();
        TrajectoryActionBuilder drivetosubmerse = turntobinTHREE.fresh()
                .setTangent(90)
                .splineToSplineHeading(new Pose2d(-20, -6, Math.toRadians(180)), Math.toRadians(0))
                .endTrajectory();

        Action ToBucket = drivetobucket.build();

        Action ToRS = rightsample.build();

        Action Turn1 = turntobinONE.build();

        Action ToMS = middlesample.build();

        Action Turn2 = turntobinTWO.build();

        Action ToLS = leftsample.build();

        Action Turn3 = turntobinTHREE.build();

        Action ToSubmerse = drivetosubmerse.build();

        Action FullAuto = new SequentialAction(

                new ParallelAction(ToBucket, robot.Bin()),
                new SleepAction(.1),
                robot.CO(),
                new SleepAction(.2),

                robot.Rest(),
                ToRS,
//                new ParallelAction(robot.Rest(), ToRS),
                robot.In(),
                new SleepAction(0.4),
                robot.Adown(),
                new SleepAction(0.3),
                robot.CC(),
                new SleepAction(0.2),
                robot.RestFromIn(),

                Turn1,
                robot.Bin(),
//                new ParallelAction(robot.Bin(), Turn1),
                new SleepAction( .7),
                robot.CO(),
                new SleepAction(.2),

                robot.Rest(),
                ToMS,
//                new ParallelAction(robot.Rest(), ToMS),
                robot.BucketIn2(),
                new SleepAction(0.4),
                robot.Adown(),
                new SleepAction(0.3),
                robot.CC(),
                new SleepAction(0.2),
                robot.RestFromIn(),

                Turn2,
                robot.Bin(),
//                new ParallelAction(robot.Bin(), Turn2),
                new SleepAction(.7),
                robot.CO(),
                new SleepAction(.2),

                robot.Rest(),
                ToLS,
//                new ParallelAction(robot.Rest(), ToLS),
                robot.BucketIn3(),
                new SleepAction(0.4),
                robot.Adown(),
                new SleepAction(0.2),
                robot.CC(),
                new SleepAction(0.2),
                robot.RestFromIn(),

                Turn3,
                robot.Bin(),
//                new ParallelAction(robot.Bin(), Turn3),
                new SleepAction(.7),
                robot.CO(),
                new SleepAction(.2),
                robot.Rest(),

                new ParallelAction(ToSubmerse, robot.Aauto(), robot.RRest(), robot.WAuto())
        );

        waitForStart();

        Actions.runBlocking(new ParallelAction(
                FullAuto,
                robot.RotateAlways()));

        coords = robot.drive.pinpoint.getPositionRR();

        telemetry.addData("pos", robot.drive.pinpoint.getPositionRR());
        telemetry.addData("claw pos ", robot.claw.getPosition());
    }
}