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

public class RED_AUTO implements FieldConstants{

    public enum pattern {
        PGP,
        GPP,
        PPG
    }

    public static void main(String[] args) {
        pattern MOTIF = pattern.PGP;

        boolean is_close = false;



        Vector2d SHOOTER_POS = is_close ? RED_CLOSE_SHOOT : RED_FAR_SHOOT;



        double SHOOTER_ANGLE = is_close ? RED_CLOSE_ANGLE : RED_FAR_ANGLE;

        Vector2d ARTIFACT_1 = is_close ? MOTIF == pattern.PGP ? PPG_RED_ARTIFACT : MOTIF == pattern.PPG ? PGP_RED_ARTIFACT : PGP_RED_ARTIFACT : MOTIF == pattern.PGP ? GPP_RED_ARTIFACT : MOTIF == pattern.PPG ? GPP_RED_ARTIFACT : PGP_RED_ARTIFACT;

        Vector2d ARTIFACT_2 = is_close ? MOTIF == pattern.PGP ? PGP_RED_ARTIFACT : MOTIF == pattern.PPG ? PPG_RED_ARTIFACT : GPP_RED_ARTIFACT : MOTIF == pattern.PGP ? HP_RED_ARTIFACT : MOTIF == pattern.GPP ? GPP_RED_ARTIFACT : PPG_RED_ARTIFACT;

        Pose2d START_POS = is_close == true ? RED_CLOSE_START: RED_FAR_START;

        Vector2d ARTIFACT_LENGTH = is_close ? new Vector2d(ARTIFACT_DIST, ARTIFACT_2.y) : MOTIF == pattern.PGP ? new Vector2d(HP_ARTIFACT_DIST, ARTIFACT_2.y) : new Vector2d(ARTIFACT_DIST, ARTIFACT_2.y);


        MeepMeep meepMeep = new MeepMeep(800);

        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                .setConstraints(70, 70, 2.5, 3, 18)
                .setDimensions(16.53, 18)
                .build();

//        myBot.runAction(myBot.getDrive().actionBuilder(START_POS)
//                //preload
//                .strafeToLinearHeading(SHOOTER_POS, SHOOTER_ANGLE)
//                .waitSeconds(shoot)
//                //ARTIFACT_1
//                .strafeToLinearHeading(ARTIFACT_1, RED_ARTIFACT_ANGLE)
//                .waitSeconds(intake)
//                .lineToY(ARTIFACT_DIST)
//                .waitSeconds(intake)
//                //Score ARTIFACT_1
//                .strafeToLinearHeading(SHOOTER_POS, SHOOTER_ANGLE)
//                .waitSeconds(shoot)
//                //ARTIFACT_2
//                .strafeToLinearHeading(ARTIFACT_2, RED_ARTIFACT_ANGLE)
//                .waitSeconds(intake)
//                .strafeTo(ARTIFACT_LENGTH)
//                .waitSeconds(intake)
//                //Score ARTIFACT_2
//                .strafeToLinearHeading(SHOOTER_POS, SHOOTER_ANGLE)
//                .waitSeconds(shoot)
//                .build());


        myBot.runAction(myBot.getDrive().actionBuilder(RED_FAR_START)
                .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)

//              YOU CAN UNCOMMENT THIS AND TEST IT IF IT DOESNT WORK DW ABOUT IT

//              .stopAndAdd(subsystems.outtake.shoot_close())
//              .stopAndAdd(subsystems.intake.intake(2))


                .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)
//              .stopAndAdd(subsystems.intake.intake(5))
                .setTangent(Math.PI/2)
                .lineToYLinearHeading(PPG_BLUE_ARTIFACT.y+ARTIFACT_DIST, BLUE_ARTIFACT_ANGLE)
                .waitSeconds(intake)
//                //gate
                .setTangent(Math.PI/2)
                .strafeTo(new Vector2d(BLUE_GATE.x + 10, BLUE_GATE.y))

                //Score ARTIFACT_1
                .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)
//                        .stopAndAdd(subsystems.outtake.shoot_close())
//                        .stopAndAdd(subsystems.intake.intake(3))
                .waitSeconds(shoot)

//                //ARTIFACT_2
                .setTangent(Math.PI)
                .splineToSplineHeading(new Pose2d(PGP_BLUE_ARTIFACT.x, PGP_BLUE_ARTIFACT.y+30, Math.toRadians(90)), BLUE_ARTIFACT_ANGLE)
                .waitSeconds(intake)

//              //Score ARTIFACT_2
                .setReversed(true)
                .splineToLinearHeading(new Pose2d(BLUE_CLOSE_SHOOT.x, BLUE_CLOSE_SHOOT.y, BLUE_CLOSE_ANGLE), Math.toRadians(-45))
                .waitSeconds(shoot)

//              //ARTIFACT_3
                .setTangent(Math.PI)
                .splineToSplineHeading(new Pose2d(GPP_BLUE_ARTIFACT.x, GPP_BLUE_ARTIFACT.y+30, Math.toRadians(90)), BLUE_ARTIFACT_ANGLE)
//              .waitSeconds(intake)

//              //Score ARTIFACT_3
                .strafeToLinearHeading(BLUE_CLOSE_SHOOT, BLUE_CLOSE_ANGLE)
                .waitSeconds(shoot)
//                //Out of launch line
                .strafeToLinearHeading(new Vector2d(BLUE_CLOSE_SHOOT.x-15, BLUE_CLOSE_SHOOT.y), BLUE_CLOSE_ANGLE)
                .build()
        );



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