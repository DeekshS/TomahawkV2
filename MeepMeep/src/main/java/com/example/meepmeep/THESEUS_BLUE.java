package com.example.meepmeep;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.noahbres.meepmeep.MeepMeep;
import com.noahbres.meepmeep.roadrunner.DefaultBotBuilder;
import com.noahbres.meepmeep.roadrunner.entity.RoadRunnerBotEntity;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class THESEUS_BLUE implements FieldConstants{

    public enum pattern {
        PGP,
        GPP,
        PPG
    }

    public static void main(String[] args) {
        MeepMeep meepMeep = new MeepMeep(700);

        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                .setConstraints(60, 60, 2.5, 3, 18)
                .setDimensions(16.53, 18)
                .build();

        myBot.runAction(myBot.getDrive().actionBuilder(BLUE_CLOSE_START)
                //preload
                .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)

                .strafeToLinearHeading(PPG_BLUE_ARTIFACT, BLUE_ARTIFACT_ANGLE)
                .lineToY(PPG_BLUE_ARTIFACT.y+ARTIFACT_DIST+12)

                .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)
                .waitSeconds(0.85)

                .strafeToLinearHeading(PGP_BLUE_ARTIFACT, BLUE_ARTIFACT_ANGLE)
                .setTangent(Math.PI/2)
                .lineToY(PGP_BLUE_ARTIFACT.y+ARTIFACT_DIST+20)
                .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)
                .strafeToLinearHeading(PGP_BLUE_ARTIFACT, BLUE_ARTIFACT_ANGLE)
                .lineToY(PGP_BLUE_ARTIFACT.y+ARTIFACT_DIST)
                .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)
//                        YOU CAN UNCOMMENT THIS AND TEST IT IF IT DOESNT WORK DW ABOU IT

//                        .stopAndAdd(subsystems.outtake.shoot_close())
//                        .stopAndAdd(subsystems.intake.intake(2))

//
//                .strafeToLinearHeading(PPG_BLUE_ARTIFACT, BLUE_ARTIFACT_ANGLE)
////                        .stopAndAdd(subsystems.intake.intake(5))
////                .lineToY(PPG_BLUE_ARTIFACT.y+ARTIFACT_DIST)
//                .waitSeconds(intake)
////                //gate
////                        .setTangent(Math.PI/2)
//                .strafeTo(new Vector2d(PPG_BLUE_ARTIFACT.x, PPG_BLUE_ARTIFACT.y))
////                        .splineToLinearHeading(new Pose2d(BLUE_GATE.x, BLUE_GATE.y, BLUE_ARTIFACT_ANGLE), Math.toRadians(90))
//                .strafeTo(BLUE_GATE)
//                //Score ARTIFACT_1
//                .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)
////                        .stopAndAdd(subsystems.outtake.shoot_close())
////                        .stopAndAdd(subsystems.intake.intake(3))
//                .waitSeconds(shoot)
////                //ARTIFACT_2
//                .strafeToLinearHeading(PGP_BLUE_ARTIFACT, BLUE_ARTIFACT_ANGLE)
////                .strafeTo(new Vector2d(-ARTIFACT_DIST-8.7, PGP_BLUE_ARTIFACT.y))
//                .setTangent(Math.PI/2)
//                .lineToY(PGP_BLUE_ARTIFACT.y+ARTIFACT_DIST+12)
////                        .waitSeconds(intake)
////                //Score ARTIFACT_2
//                .setReversed(true)
//                .splineToLinearHeading(new Pose2d(BLUE_CLOSE_SHOOT.x, BLUE_CLOSE_SHOOT.y, BLUE_CLOSE_ANGLE), Math.toRadians(-45))
//                .waitSeconds(shoot)
////                //ARTIFACT_3
//                .strafeToLinearHeading(GPP_BLUE_ARTIFACT, BLUE_ARTIFACT_ANGLE)
////                .strafeTo(new Vector2d(-ARTIFACT_DIST - 8.7, GPP_RED_ARTIFACT.y))
//                .setTangent(Math.PI/2)
//                .lineToY(GPP_BLUE_ARTIFACT.y+ARTIFACT_DIST+12)
//
////                        .waitSeconds(intake)
//
////                //Score ARTIFACT_3
//                .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)
//                .waitSeconds(shoot)
////                //Out of launch line
//                .strafeToLinearHeading(new Vector2d(BLUE_CLOSE_SHOOT.x-15, BLUE_CLOSE_SHOOT.y), BLUE_CLOSE_ANGLE)
                .build());



        BufferedImage bg = null;
        try {
            bg = ImageIO.read(new File("MeepMeep/src/main/java/com/example/meepmeep/DECODE.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        meepMeep.setBackground(bg)
                .setDarkMode(true)
                .setBackgroundAlpha(0.95f)

                .addEntity(myBot)
                .start();


    }
}