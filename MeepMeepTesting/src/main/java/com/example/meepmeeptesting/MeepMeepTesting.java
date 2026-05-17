package com.example.meepmeeptesting;

import com.acmerobotics.roadrunner.AngularVelConstraint;
import com.acmerobotics.roadrunner.ProfileAccelConstraint;
import com.acmerobotics.roadrunner.TranslationalVelConstraint;
import com.acmerobotics.roadrunner.Vector2d;
//import com.acmerobotics.roadrunner.geometry.Pose2d;



import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.TrajectoryActionBuilder;
import com.acmerobotics.roadrunner.VelConstraint;
import com.noahbres.meepmeep.MeepMeep;
import com.noahbres.meepmeep.roadrunner.DefaultBotBuilder;
import com.noahbres.meepmeep.roadrunner.entity.RoadRunnerBotEntity;
//import org.rowlandhall.meepmeep.MeepMeep;
//import org.rowlandhall.meepmeep.roadrunner.DefaultBotBuilder;
//import org.rowlandhall.meepmeep.roadrunner.entity.RoadRunnerBotEntity;



public class MeepMeepTesting {

    public static double Xwall = 34, Ywall1 = -58, Ywall = -61;
    public Pose2d robotPose = null;
    public static double splineVelo = 30;
    public static double Xbin = -53, Ybin = -47, angle = 128;


    public static void main(String[] args) {
        MeepMeep meepMeep = new MeepMeep(800);

        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                // Set bot constraints: maxVel, maxAccel, maxAngVel, maxAngAccel, track width
                .setConstraints(60, 35, Math.toRadians(180), Math.toRadians(180), 11.7)
                .build();

//26.67

        myBot.runAction(myBot.getDrive().actionBuilder(new com.acmerobotics.roadrunner.Pose2d(0, -62, Math.toRadians(90)))


//                TrajectoryActionBuilder drivetobucket = robot.drive.actionBuilder(new Pose2d(-39, -62, Math.toRadians(0)))
                        .strafeToLinearHeading(new Vector2d(Xbin, Ybin),Math.toRadians(45))
                        .endTrajectory()
//        TrajectoryActionBuilder rightsample = drivetobucket.fresh()
                .turnTo(Math.toRadians(83))
                .endTrajectory()
//        TrajectoryActionBuilder turntobinONE = rightsample.fresh()
                .turnTo(Math.toRadians(45))
                .endTrajectory()
//        TrajectoryActionBuilder middlesample = turntobinONE.fresh()
                .turnTo(Math.toRadians(106))
                .endTrajectory()
//        TrajectoryActionBuilder turntobinTWO = middlesample.fresh()
                .turnTo(Math.toRadians(45))
                .endTrajectory()
//        TrajectoryActionBuilder leftsample = turntobinTWO.fresh()
                .strafeToLinearHeading(new Vector2d(-53, -43), Math.toRadians(angle), new AngularVelConstraint(10), new ProfileAccelConstraint(-10,10))
//                .turnTo(Math.toRadians(angle))
                .endTrajectory()
//        TrajectoryActionBuilder urntobinTHREE = leftsample.fresh()
                .strafeToLinearHeading(new Vector2d(Xbin, Ybin),Math.toRadians(45), new AngularVelConstraint(10), new ProfileAccelConstraint(-10,10))
//                .turnTo(Math.toRadians(45))
                .endTrajectory()
//        TrajectoryActionBuilder drivetosubmerse = turntobinTHREE.fresh()
                .setTangent(90)
                .splineToSplineHeading(new Pose2d(-20, -6, Math.toRadians(180)), Math.toRadians(0))
                .endTrajectory()


                        .build());

//                        .strafeToConstantHeading(new Vector2d(-30, -30))
//                .turn(Math.toRadians(360))                        .strafeToConstantHeading(new Vector2d(-64, 0))
//                .turn(Math.toRadians(360))                        .strafeToConstantHeading(new Vector2d(-30, 30))
//                .turn(Math.toRadians(360))                        .strafeToConstantHeading(new Vector2d(0, 64))
//                .turn(Math.toRadians(360))                        .strafeToConstantHeading(new Vector2d(30, 30))
//                .turn(Math.toRadians(360))                        .strafeToConstantHeading(new Vector2d(64, 0))
//                .turn(Math.toRadians(360))                        .strafeToConstantHeading(new Vector2d(30, -30))
//                .turn(Math.toRadians(360))                        .strafeToConstantHeading(new Vector2d(0, -64))
//                .turn(Math.toRadians(360))                .build());


        meepMeep.setBackground(MeepMeep.Background.FIELD_INTO_THE_DEEP_JUICE_DARK)
                .setDarkMode(true)
                .setBackgroundAlpha(0.95f)
                .addEntity(myBot)
                .start();
    }
}