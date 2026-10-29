package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class ScoringSystem {
    //DcMotorEx Provides more stuff to use for motors
    //Section for defining the motors.
    private DcMotorEx intakeMotor;
    private DcMotorEx pollenOuttakeMotor;
    private DcMotorEx nectarOuttakeMotor;

    private boolean intaking = false;

    //HardwareMap stores hardware names, state name, then robot gets that specific hardware.
    //Initialization Section VVV
    public void init(HardwareMap hwMap) {
        //hwMap.get searches for the given device name within DcMotorEx. If not found, program will crash.
        intakeMotor = hwMap.get(DcMotorEx.class, "intake");
        pollenOuttakeMotor = hwMap.get(DcMotorEx.class, "pollenOuttake");
        nectarOuttakeMotor = hwMap.get(DcMotorEx.class, "nectarOuttake");
    }

    //Gamepad gets inputs of controller.
    //Telemetry (Debug.Log) displays data and variables, used for testing the robot.
    public void update(Gamepad gamepad, Telemetry telemetry) {
        //Give power to motors, use telemetry to log variables within system

        //Will set intaking to true/false every time b is pressed
        if (gamepad.bWasPressed()) intaking = !intaking;

        //if intake motor is true, run intake motor, else, stop it
        if (intaking) intakeMotor.setPower(1.0);
        else intakeMotor.setPower(0.0);

        //Triggers work differently, if fully pressed, power = 1. if in between, power will be a decimal, if not pressed, power =0
        pollenOuttakeMotor.setPower(gamepad.right_trigger);
        nectarOuttakeMotor.setPower(gamepad.left_trigger);

        telemetry.addLine();
        telemetry.addLine("Scoring System");
        telemetry.addData("Pollen Outtake Motor:", gamepad.right_trigger);
        telemetry.addData("Nectar Outtake Motor:", gamepad.left_trigger);
        telemetry.addData("Intaking?", intaking);
    }
}
