package com.example.meepmeep;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.ParallelAction;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.TranslationalVelConstraint;
import com.acmerobotics.roadrunner.Vector2d;
import com.example.field.FIELD;
import com.noahbres.meepmeep.MeepMeep;
import com.noahbres.meepmeep.roadrunner.DefaultBotBuilder;
import com.noahbres.meepmeep.roadrunner.entity.RoadRunnerBotEntity;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class RED_AUTO implements FIELD {

    public enum pattern {
        PGP,
        GPP,
        PPG
    }

    public static void main(String[] args) {
//        pattern MOTIF = pattern.PGP;

//        boolean is_close = false;



//        Vector2d SHOOTER_POS = is_close ? RED_CLOSE_SHOOT : RED_FAR_SHOOT;
//
//
//
//        double SHOOTER_ANGLE = is_close ? RED_CLOSE_ANGLE : RED_FAR_ANGLE;
//
//        Vector2d ARTIFACT_1 = is_close ? MOTIF == pattern.PGP ? PPG_RED_ARTIFACT : MOTIF == pattern.PPG ? PGP_RED_ARTIFACT : PGP_RED_ARTIFACT : MOTIF == pattern.PGP ? GPP_RED_ARTIFACT : MOTIF == pattern.PPG ? GPP_RED_ARTIFACT : PGP_RED_ARTIFACT;
//
//        Vector2d ARTIFACT_2 = is_close ? MOTIF == pattern.PGP ? PGP_RED_ARTIFACT : MOTIF == pattern.PPG ? PPG_RED_ARTIFACT : GPP_RED_ARTIFACT : MOTIF == pattern.PGP ? HP_RED_ARTIFACT : MOTIF == pattern.GPP ? GPP_RED_ARTIFACT : PPG_RED_ARTIFACT;
//
//        Pose2d START_POS = is_close == true ? RED_CLOSE_START: RED_FAR_START;
//
//        Vector2d ARTIFACT_LENGTH = is_close ? new Vector2d(ARTIFACT_DIST, ARTIFACT_2.y) : MOTIF == pattern.PGP ? new Vector2d(HP_ARTIFACT_DIST, ARTIFACT_2.y) : new Vector2d(ARTIFACT_DIST, ARTIFACT_2.y);


        MeepMeep meepMeep = new MeepMeep(700);

        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                .setConstraints(70, 70, 2.5, 3, 18)
                .setDimensions(16.53, 18)
                .build();
        Action human = myBot.getDrive().actionBuilder(new Pose2d(RED_FAR_START.position.x, RED_FAR_START.position.y, RED_FAR_ANGLE))
            .strafeTo(HP_RED_ARTIFACT)
            .build();

        Action human_return = myBot.getDrive().actionBuilder(new Pose2d(HP_RED_ARTIFACT.x, HP_RED_ARTIFACT.y, RED_FAR_ANGLE))
            .strafeTo(new Vector2d(RED_FAR_SHOOT.position.x, RED_FAR_START.position.y))
            .build();

        Action artifact1 = myBot.getDrive().actionBuilder(new Pose2d(RED_FAR_START.position.x, RED_FAR_START.position.y, RED_FAR_ANGLE))
//                .strafeToLinearHeading(PPG_RED_ARTIFACT, RED_ARTIFACT_ANGLE+Math.toRadians(10))
            .strafeToLinearHeading(GPP_RED_ARTIFACT, RED_ARTIFACT_ANGLE)
            .setTangent(Math.PI/2)
            .lineToY(GPP_RED_ARTIFACT.y-ARTIFACT_DIST+5, new TranslationalVelConstraint(90))

            .build();

        Action artifact1_return = myBot.getDrive().actionBuilder(new Pose2d(GPP_RED_ARTIFACT.x, GPP_RED_ARTIFACT.y-ARTIFACT_DIST+5, RED_ARTIFACT_ANGLE))

            .strafeToLinearHeading(new Vector2d(RED_FAR_SHOOT.position.x, RED_FAR_SHOOT.position.y), RED_FAR_ANGLE)
//                .waitSeconds(0.85)

            .build();


        Action artifact2 = myBot.getDrive().actionBuilder(new Pose2d(RED_FAR_SHOOT.position.x, RED_FAR_SHOOT.position.y, RED_FAR_ANGLE+Math.toRadians(12)))
            .strafeToLinearHeading(PGP_RED_ARTIFACT, RED_ARTIFACT_ANGLE)
            .setTangent(Math.PI/2)
            .lineToY(PGP_RED_ARTIFACT.y-ARTIFACT_DIST+5, new TranslationalVelConstraint(90))

            .build();

        Action artifact2_return = myBot.getDrive().actionBuilder(new Pose2d(PGP_RED_ARTIFACT.x, PGP_RED_ARTIFACT.y-ARTIFACT_DIST+8, RED_ARTIFACT_ANGLE))

            .strafeTo(new Vector2d(PGP_RED_ARTIFACT.x, PGP_RED_ARTIFACT.y-5))
            .setTangent(Math.toRadians(70))
            .splineTo(new Vector2d(RED_FAR_SHOOT.position.x, RED_FAR_SHOOT.position.y), Math.toRadians(-110))

            .build();

        myBot.runAction(
          new SequentialAction(
              new SequentialAction(
//                  subsystems.turret.turretRed(),
//                  subsystems.outtake.shoot_far(),
//                  subsystems.intake.intake(SHOOTER_TIME),
//                  subsystems.outtake.shoot_stop(),
                  human,
//                  subsystems.intake.intake(3),
                  human_return,
//                  subsystems.outtake.shoot_far(),
//                  subsystems.intake.intake(SHOOTER_TIME),
//                  subsystems.outtake.shoot_stop(),
                  new ParallelAction(
                      artifact1
//                      subsystems.intake.intake(5)
                  ),
                  artifact1_return,
//                  subsystems.outtake.shoot_far(),
//                  subsystems.intake.intake(SHOOTER_TIME)
                  new ParallelAction(
                      artifact2
//                      subsystems.intake.intake(5)
                  ),
                  artifact2_return
              )
          )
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