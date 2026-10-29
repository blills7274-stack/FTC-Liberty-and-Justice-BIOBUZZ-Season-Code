package org.firstinspires.ftc.teamcode.tests;


import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.mechanisms.ScoringSystem;
import org.firstinspires.ftc.teamcode.mechanisms.SwerveDrivetrain;

@TeleOp(name="Basic Swerve Movement Teleop", group="Swerve Drivetrain Tests")
public class SwerveTestTeleop extends LinearOpMode {

    SwerveDrivetrain swerve = new SwerveDrivetrain();
    ScoringSystem scoring = new ScoringSystem();

    DcMotor intake = null;

    private DcMotor motor = null;

    @Override
    public void runOpMode() {

        motor  = hardwareMap.get(DcMotor.class, "motor");

        swerve.init(hardwareMap);
        telemetry.addLine("swerve initialization was a success!");

        scoring.init(hardwareMap);
        telemetry.addLine("scoring initialization was a success!");

        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            telemetry.addLine("swerve drive has started");
            swerve.drive(gamepad1, telemetry);
            scoring.update(gamepad2, telemetry);

            if (gamepad1.dpad_right) {
                motor.setPower(1);
            } else {
                motor.setPower(0);
            }

            telemetry.update();

            idle();
        }
    }
}