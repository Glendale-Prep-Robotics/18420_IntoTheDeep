package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.ParallelAction;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.ProfileAccelConstraint;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.TrajectoryActionBuilder;
import com.acmerobotics.roadrunner.TranslationalVelConstraint;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.VelConstraint;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

// RR-specific imports

@Config
@Autonomous(name="OAuto", group = "Observe")
public class BlueObserveAuto extends LinearOpMode {

    public static double Xwall = 34, Ywall1 = -55, Ywall = -63;
    public Pose2d robotPose = null;
    public static double veloToWall = 20, veloToBar = 80;

    @Override

    public void runOpMode() {

        hwRobot robot = new hwRobot();

        robot.init(hardwareMap);
        robot.RRest();


        robotPose = robot.drive.pose;
        robot.drive.pose = new Pose2d(6,-64,Math.toRadians(90));

//        VelConstraint baseVelConstraint = (robotPose, _path, _disp) -> {
//            if (robot.drive.pose.position.y < -55 && robot.drive.pose.position.x > 20){
//                return 40;
//            } else {
//                return 60;
//            }
//        };

        TrajectoryActionBuilder ScorePre = robot.drive.actionBuilder(new Pose2d(6, -64, Math.toRadians(90)))
                .strafeToConstantHeading(new Vector2d(6,-30), new TranslationalVelConstraint(veloToBar), new ProfileAccelConstraint(-60, 60))
                .endTrajectory();
        TrajectoryActionBuilder Ground1 = ScorePre.fresh()
                .setTangent(Math.toRadians(270))
                .splineToConstantHeading(new Vector2d(47.5,-48), Math.toRadians(0), new TranslationalVelConstraint(30))
                .endTrajectory();
        TrajectoryActionBuilder Ground2 = Ground1.fresh()
                .strafeToConstantHeading(new Vector2d(58,-48))
                .endTrajectory();
        TrajectoryActionBuilder Ground3 = Ground2.fresh()
                .turnTo(Math.toRadians(64))
                .endTrajectory();
        TrajectoryActionBuilder Turn = Ground3.fresh()
                .turnTo(Math.toRadians(90))
                .endTrajectory();
        TrajectoryActionBuilder Pickup1 = Turn.fresh()
                .setTangent(Math.toRadians(180))
                .splineToConstantHeading(new Vector2d(Xwall, Ywall1), Math.toRadians(270), new TranslationalVelConstraint(veloToWall), new ProfileAccelConstraint(-20, 20))
                .strafeToConstantHeading(new Vector2d(Xwall, Ywall))
                .endTrajectory();
        TrajectoryActionBuilder Score1 = Pickup1.fresh()
                .setTangent(Math.toRadians(135))
                .splineToConstantHeading(new Vector2d(-2,-28), Math.toRadians(90), new TranslationalVelConstraint(veloToBar), new ProfileAccelConstraint(-50,50))
                .endTrajectory();
        TrajectoryActionBuilder Pickup2 = Score1.fresh()
                .setTangent(Math.toRadians(270))
                .splineToConstantHeading(new Vector2d(Xwall, Ywall1), Math.toRadians(270), new TranslationalVelConstraint(30))
                .strafeToConstantHeading(new Vector2d(Xwall, Ywall))
                .endTrajectory();
        TrajectoryActionBuilder Score2 = Pickup2.fresh()
                .setTangent(Math.toRadians(135))
                .splineToConstantHeading(new Vector2d(0,-28), Math.toRadians(90), new TranslationalVelConstraint(veloToBar), new ProfileAccelConstraint(-50,50))
                .endTrajectory();
        TrajectoryActionBuilder Pickup3 = Score2.fresh()
                .setTangent(Math.toRadians(270))
                .splineToConstantHeading(new Vector2d(Xwall, Ywall1), Math.toRadians(270), new TranslationalVelConstraint(30))
                .strafeToConstantHeading(new Vector2d(Xwall, Ywall))
                .endTrajectory();
        TrajectoryActionBuilder Score3 = Pickup3.fresh()
                .setTangent(Math.toRadians(135))
                .splineToConstantHeading(new Vector2d(2,-28), Math.toRadians(90), new TranslationalVelConstraint(veloToBar), new ProfileAccelConstraint(-50,50))
                .endTrajectory();
        TrajectoryActionBuilder Pickup4 = Score3.fresh()
                .setTangent(Math.toRadians(270))
                .splineToConstantHeading(new Vector2d(Xwall, Ywall1), Math.toRadians(270), new TranslationalVelConstraint(30))
                .strafeToConstantHeading(new Vector2d(Xwall, Ywall))
                .endTrajectory();
        TrajectoryActionBuilder Score4 = Pickup4.fresh()
                .setTangent(Math.toRadians(135))
                .splineToConstantHeading(new Vector2d(4,-28), Math.toRadians(90), new TranslationalVelConstraint(veloToBar), new ProfileAccelConstraint(-100, 100))
                .endTrajectory();
        TrajectoryActionBuilder Park = Score4.fresh()
                .setTangent(Math.toRadians(270))
                .splineToConstantHeading(new Vector2d(Xwall,Ywall), Math.toRadians(270), new TranslationalVelConstraint(100), new ProfileAccelConstraint(-100, 100))
                .endTrajectory();

        Action Spre = ScorePre.build();

        Action G1 = Ground1.build();

        Action G2 = Ground2.build();

        Action G3 = Ground3.build();

        Action T = Turn.build();

        Action P1 = Pickup1.build();

        Action S1 = Score1.build();

        Action P2 = Pickup2.build();

        Action S2 = Score2.build();

        Action P3 = Pickup3.build();

        Action S3 = Score3.build();

        Action P4 = Pickup4.build();

        Action S4 = Score4.build();

        Action P = Park.build();

        Action FullAuto = new SequentialAction(

                new ParallelAction(robot.Bar1(), new SequentialAction(new SleepAction(.2), Spre)),
                new SleepAction(.05),

                new ParallelAction(G1, robot.BarRest()),
                robot.BarIn1(),
                new SleepAction(.15),
                robot.Adown(),
                new SleepAction(.05),
                robot.CC(),
                new SleepAction(.2),
                robot.RestFromBarIn(),
                new SleepAction(.2),
                robot.CO(),
                G2,
                robot.BarIn2(),

//                robot.BarIn2(),
                new SleepAction(.15),
                robot.Adown(),
                new SleepAction(.1),
                robot.CC(),
                new SleepAction(.2),

                new ParallelAction(G3, new SequentialAction(robot.RestFromBarIn(), new SleepAction(.05), robot.CO(), new SleepAction(.1), robot.BarIn3())),
                new SleepAction(.1),

//                robot.BarIn3(),
                new SleepAction(.15),
                robot.Adown(),
                new SleepAction(.05),
                robot.CC(),
                new SleepAction(.2),

                new ParallelAction(T, new SequentialAction(robot.RestFromBarIn(), new SleepAction (.02), robot.CO())),
                new ParallelAction(P1, robot.Wall()),
                new SleepAction(.05),
                robot.CC(),
                new SleepAction(.15),

                new ParallelAction(S1, robot.Bar1()),

                new ParallelAction(P2, new SequentialAction(robot.BarRest(), robot.Wall())),
                new SleepAction(.05),
                robot.CC(),
                new SleepAction(.15),

                new ParallelAction(S2, robot.Bar1()),

                new ParallelAction(P3, new SequentialAction(robot.BarRest(), robot.Wall())),
                new SleepAction(.05),
                robot.CC(),
                new SleepAction(.15),

                new ParallelAction(S3, robot.Bar1()),

                new ParallelAction(P4, new SequentialAction(robot.BarRest(), robot.Wall())),
                new SleepAction(.05),
                robot.CC(),
                new SleepAction(.15),

                new ParallelAction(S4, robot.Bar1()),

                new ParallelAction(robot.BarRest(), P)

        );

        waitForStart();

        Actions.runBlocking(
                new ParallelAction(
                        FullAuto,
                        robot.RotateAlways()
                )
        );
    }
}


