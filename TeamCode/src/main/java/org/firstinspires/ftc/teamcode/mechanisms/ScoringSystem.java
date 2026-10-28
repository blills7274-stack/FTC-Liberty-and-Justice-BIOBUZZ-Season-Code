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

    }
}
