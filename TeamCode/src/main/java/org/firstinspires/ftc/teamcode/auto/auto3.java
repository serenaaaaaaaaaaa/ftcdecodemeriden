package org.firstinspires.ftc.teamcode.auto;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
@Autonomous
//auto 1
public class auto3 extends LinearOpMode{
    //two positions
    //move
    //take 3 artefacts (the ones in a row) and then shoot them
    static final double HD_COUNTS_PER_REV = 288;
    static final double DRIVE_GEAR_REDUCTION = 1;
    static final double WHEEL_CIRCUMFERENCE_MM = 78 * Math.PI;
    static final double DRIVE_COUNTS_PER_MM = (HD_COUNTS_PER_REV * DRIVE_GEAR_REDUCTION) / WHEEL_CIRCUMFERENCE_MM;
    static final double DRIVE_COUNTS_PER_MAT = DRIVE_COUNTS_PER_MM * 1000;
    public DcMotor frontLeftMotor = hardwareMap.dcMotor.get("frontLeftMotor");
    public DcMotor backLeftMotor = hardwareMap.dcMotor.get("backLeftMotor");
    public DcMotor frontRightMotor = hardwareMap.dcMotor.get("frontRightMotor");
    public DcMotor backRightMotor = hardwareMap.dcMotor.get("backRightMotor");
    public DcMotor IntakeMotor = hardwareMap.dcMotor.get("IntakeMotor");
    public DcMotor OuttakeMotor = hardwareMap.dcMotor.get("OuttakeMotor");
    public ElapsedTime timer = new ElapsedTime();
    Servo flap;

    int leftTarget, rightTarget;
    @Override
    public void runOpMode(){
        DcMotor frontLeftMotor = hardwareMap.dcMotor.get("frontLeftMotor");
        DcMotor backLeftMotor = hardwareMap.dcMotor.get("backLeftMotor");
        DcMotor frontRightMotor = hardwareMap.dcMotor.get("frontRightMotor");
        DcMotor backRightMotor = hardwareMap.dcMotor.get("backRightMotor");
        DcMotor IntakeMotor = hardwareMap.dcMotor.get("IntakeMotor");
        DcMotor OuttakeMotor = hardwareMap.dcMotor.get("OuttakeMotor");
        flap = hardwareMap.get(Servo.class, "flap");
        DcMotor.ZeroPowerBehavior BRAKE;
        frontRightMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        backRightMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        waitForStart();
        if(opModeIsActive()){
            //change positions later, based on the starting position of the robot
            //drivetrain
            rightTarget = backRightMotor.getCurrentPosition()-(int)(0.5*DRIVE_COUNTS_PER_MAT);
            leftTarget = backLeftMotor.getCurrentPosition()-(int)(0.5*DRIVE_COUNTS_PER_MAT);
            backLeftMotor.setTargetPosition(leftTarget);
            frontLeftMotor.setTargetPosition(leftTarget);
            backRightMotor.setTargetPosition(rightTarget);
            frontRightMotor.setTargetPosition(rightTarget);
            frontLeftMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            frontRightMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            backLeftMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            backRightMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            frontLeftMotor.setPower(0.7);
            frontRightMotor.setPower(0.7);
            backLeftMotor.setPower(0.7);
            backRightMotor.setPower(0.7);
            ElapsedTime timer2 = new ElapsedTime();
            while(frontLeftMotor.getCurrentPosition()!=leftTarget) {
                timer2.reset();
            }
            //turn it?
            while(opModeIsActive() && timer2.seconds() < 4.0){
                IntakeMotor.setPower(-0.67);
            }
            while(opModeIsActive() && timer2.seconds() < 4.0){
                OuttakeMotor.setPower(-0.67);
            }
            flap.setPosition(0.3); //>???????
            //park



        }




    }

}

/*@Autonomous
public class FreightFenzy_REDAuton1 extends LinearOpMode {
  @Override
  public void runOpMode() {
    RightDrive = hardwareMap.get(DcMotor.class, "RightDrive");
    LeftDrive = hardwareMap.get(DcMotor.class, "LeftDrive");
    Arm = hardwareMap.get(DcMotor.class, "Arm");
    Intake = hardwareMap.get(DcMotor.class, "Intake");
   // reverse left drive motor direciton
    LeftDrive.setDirection(DcMotorSimple.Direction.REVERSE);
    waitForStart();
    if (opModeIsActive()) {
      // Create target positions
      rightTarget = RightDrive.getCurrentPosition() + (int)(30 * DRIVE_COUNTS_PER_IN);
      leftTarget = LeftDrive.getCurrentPosition() + (int)(15 * DRIVE_COUNTS_PER_IN);

      // set target position
      LeftDrive.setTargetPosition(leftTarget);
      RightDrive.setTargetPosition(rightTarget);

      //switch to run to position mode
      LeftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
      RightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);

      //run to position at the desiginated power
      LeftDrive.setPower(0.7);
      RightDrive.setPower(0.7);

      // wait until both motors are no longer busy running to position
      while (opModeIsActive() && (LeftDrive.isBusy() || RightDrive.isBusy())) {
      }

      // set motor power back to 0
      LeftDrive.setPower(0);
      RightDrive.setPower(0);
        }
     }
 }

*/


/*
package org.firstinspires.ftc.teamcode.Decode;
/* Copyright (c) 2017 FIRST. All rights reserved.

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Decode.Starmont_Bot;
//import org.firstinspires.ftc.teamcode.OLD.Autonomous.AprilTags.MayFlowers;

/**
 * This is the autonomous mode. It moves the robot without us having to touch the controller.
 * Previous programmers really sucked at explaining what any of this meant, so we're trying to do better.
 * This is our third year now of using this file. It's kind of poetic and also adorable.

public class AutonomousPLUS extends LinearOpMode {

    // This section tells the program all of the different pieces of hardware that are on our robot that we will use in the program.
    private ElapsedTime runtime = new ElapsedTime();
    public double speed = 0.6;
    public int sleepTime;
    public boolean inMarker;
    public double power;
    public double slidePos;

    //DO NOT DELETE THIS LINE! CAPITALIZATION IS VERY IMPORTANT!!!
    public org.firstinspires.ftc.teamcode.Decode.Starmont_Bot robot = null;

    /*public AutonomousPLUS(){
        robot = new Robot(hardwareMap, telemetry, this);
    }
    @Override
    public void runOpMode() {
        robot = new Starmont_Bot(hardwareMap, telemetry, this);
    }

    //These are the basic functions for mechnum movement during auto... Don't mess with these unless something is inverted
    // Remember Without ODO pods there will be some inconsistency due to mechnum slippage

    public void moveRobotForward(int ticks, long pause) {
        if (opModeIsActive()) {
            robot.setTargets("Forward", ticks); // Inverted... Lol
            robot.positionRunningMode();
        }
        robot.powerSet(speed);

        while (opModeIsActive() && robot.isWheelsBusy()) {
            robot.tellMotorOutput();
        }

        robot.stopAllMotors();
        robot.encoderRunningMode();
        sleep(pause);
        robot.encoderReset();
    }

    public void moveRobotBackward(int ticks, long pause) {
        if (opModeIsActive()) {
            robot.setTargets("Backward", ticks);
            robot.positionRunningMode();
            robot.powerSet(speed);

            while (opModeIsActive() && robot.isWheelsBusy()) {
                robot.tellMotorOutput();
            }

            robot.stopAllMotors();
            robot.encoderRunningMode();
            sleep(pause);
            robot.encoderReset();
        }

    }

    public void moveRobotLeft(int ticks, long pause) {

        if (opModeIsActive()) {
            robot.setTargets("Left", ticks);
            robot.positionRunningMode();
            robot.powerSet(speed);

            while (opModeIsActive() && robot.isWheelsBusy()) {
                robot.tellMotorOutput();
            }

            robot.stopAllMotors();
            robot.encoderRunningMode();
            sleep(pause);
            robot.encoderReset();
        }
    }

    public void moveRobotRight(int ticks, long pause) {

        if (opModeIsActive()) {
            robot.setTargets("Right", ticks);
            robot.positionRunningMode();
            robot.powerSet(speed);

            while (opModeIsActive() && robot.isWheelsBusy()) {
                robot.tellMotorOutput();
            }

            robot.stopAllMotors();
            robot.encoderRunningMode();
            sleep(pause);
            robot.encoderReset();
        }
    }

    public void turnRobotRight(int ticks, long pause) {

        if (opModeIsActive()) {
            robot.setTargets("Turn Right", ticks);
            robot.positionRunningMode();
            robot.powerSet(speed);

            while (opModeIsActive() && robot.isWheelsBusy()) {
                robot.tellMotorOutput();
            }

            robot.stopAllMotors();
            robot.encoderRunningMode();
            sleep(pause);
            robot.encoderReset();
        }
    }

    public void turnRobotLeft(int ticks, long pause) {

        if (opModeIsActive()) {
            robot.setTargets("Turn Left", ticks);
            robot.positionRunningMode();
            robot.powerSet(speed);

            while (opModeIsActive() && robot.isWheelsBusy()) {
                robot.tellMotorOutput();
            }

            robot.stopAllMotors();
            robot.encoderRunningMode();
            sleep(pause);
            robot.encoderReset();

        }
    }

    public void moveFrontArm(int ticks, double power, long pause) {
        //Moves the lift to the specified position...
        // Doesn't move it by the number of ticks given as the drivetrain functions expect.
        robot.frontArm.setPower(power);
        robot.frontArm.setTargetPosition(ticks);
        robot.frontArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        while (!(robot.frontArm.getCurrentPosition() > (ticks - 10)))
        {
            robot.tellMotorOutput();
        }
        sleep(pause);
    }
    public void prepareAuto() {
        robot.frontArm.setPower(0);
        robot.frontArm.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        robot.encoderReset();
    }

    public void prepareNextAction(long pause) {
        sleep(pause);
        robot.encoderReset();
    }

    public int convertInchesToTicks(int inches){
        int ticks = (int) ((537.6 * inches) / (3.77953 * 3.1415926535));
        return ticks;
    }

    /*public void moveLift(String direction, double power) {
        if (direction == "Up") {
            robot.lifty.setDirection(DcMotor.Direction.FORWARD);
            robot.lifty.setPower(0.75);

            sleep(sleepTime);
            robot.lifty.setPower(0.1);

            sleep(500);
        } else if (direction == "Down") {
            robot.lifty.setDirection(DcMotor.Direction.REVERSE);
            robot.lifty.setPower(0.5);
        }
    }*/

    /*public void armPID(){

        double Kp = 5;
        double Ki = 0;
        double Kd = 0.2;

        double reference = slidePos;
        float encoderPositionL = robot.lifty.getCurrentPosition();
        //float encoderPositionR = robot.waterslide.getCurrentPosition();
        double integralSumL = 0;
        double integralSumR = 0;
        double lastErrorL = 0;
        double lastErrorR = 0;

        ElapsedTime timer = new ElapsedTime();

        while (encoderPositionL != slidePos) {

            // calculate the error
            double errorL = reference - encoderPositionL;
            //double errorR = reference - encoderPositionR;

            // rate of change of the error
            double derivativeL = (errorL - lastErrorL) / timer.seconds();
            //double derivativeR = (errorR - lastErrorR) / timer.seconds();

            // sum of all error over time
            integralSumL = integralSumL + (errorL * timer.seconds());

            double outL = (Kp * errorL) + (Ki * integralSumL) + (Kd * derivativeL);
            //double outR = (Kp * errorR) + (Ki * integralSumR) + (Kd * derivativeR);

            robot.lifty.setPower(outL);

            lastErrorL = errorL;
            //lastErrorR = errorR;

            // reset the timer for next time
            timer.reset();

        }
    }
}*/
