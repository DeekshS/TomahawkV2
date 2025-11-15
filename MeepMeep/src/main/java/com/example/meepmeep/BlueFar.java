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

public class BlueFar implements FIELD {

    public enum pattern {
        PGP,
        GPP,
        PPG
    }

    public static void main(String[] args) {

        MeepMeep meepMeep = new MeepMeep(700);

        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
            .setConstraints(70, 70, 2.5, 3, 18)
            .setDimensions(16.53, 18)
            .build();

        Action artifact1 = myBot.getDrive().actionBuilder(new Pose2d(BLUE_FAR_START.position.x, BLUE_FAR_START.position.y, Math.toRadians(90)))
//                .strafeToLinearHeading(PPG_RED_ARTIFACT, RED_ARTIFACT_ANGLE+Math.toRadians(10))
            .strafeToLinearHeading(GPP_BLUE_ARTIFACT, BLUE_ARTIFACT_ANGLE)
            .setTangent(Math.PI/2)
            .lineToY(GPP_BLUE_ARTIFACT.y+ARTIFACT_DIST-5, new TranslationalVelConstraint(90))

            .build();

        Action artifact1_return = myBot.getDrive().actionBuilder(new Pose2d(GPP_BLUE_ARTIFACT.x, GPP_BLUE_ARTIFACT.y+ARTIFACT_DIST-5, Math.toRadians(90)))

            .strafeToLinearHeading(new Vector2d(BLUE_FAR_SHOOT.position.x, BLUE_FAR_SHOOT.position.y), Math.toRadians(90))
//                .waitSeconds(0.85)

            .build();


        Action human = myBot.getDrive().actionBuilder(new Pose2d(BLUE_FAR_SHOOT.position.x, BLUE_FAR_SHOOT.position.y, Math.toRadians(90)))
            .strafeToLinearHeading(new Vector2d(-24, HP_BLUE_ARTIFACT.y), Math.toRadians(180))
            .strafeTo(HP_BLUE_ARTIFACT)
            .build();

        Action human_return = myBot.getDrive().actionBuilder(new Pose2d(HP_BLUE_ARTIFACT.x, HP_BLUE_ARTIFACT.y, Math.toRadians(180)))
            .strafeToLinearHeading(new Vector2d(-48, HP_BLUE_ARTIFACT.y), Math.toRadians(180))
            .strafeToLinearHeading(new Vector2d(BLUE_FAR_SHOOT.position.x, BLUE_FAR_SHOOT.position.y), Math.toRadians(90))
            .build();

        myBot.runAction(
            new SequentialAction(
                new SequentialAction(
//                  subsystems.turret.turretRed(),
//                  subsystems.outtake.shoot_far(),
//                  subsystems.intake.intake(SHOOTER_TIME),
//                  subsystems.outtake.shoot_stop(),
//                    human,
//                  subsystems.intake.intake(3),
//                    human_return,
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
                        human
//                      subsystems.intake.intake(5)
                    ),
                    human_return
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