package org.firstinspires.ftc.teamcode.teleOp;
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
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
@TeleOp
public class mecanumDrivetrain extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        // Declare our motors
        // Make sure your ID's match your configuration
        DcMotor frontLeftMotor = hardwareMap.dcMotor.get("frontLeftMotor");
        DcMotor backLeftMotor = hardwareMap.dcMotor.get("backLeftMotor");
        DcMotor frontRightMotor = hardwareMap.dcMotor.get("frontRightMotor");
        DcMotor backRightMotor = hardwareMap.dcMotor.get("backRightMotor");
       // DcMotor IntakeMotor = hardwareMap.dcMotor.get("IntakeMotor");
        DcMotor OuttakeMotor = hardwareMap.dcMotor.get("OuttakeMotor");
     //   DcMotor pivotleftIntakeWheel = hardwareMap.dcMotor.get("pivotleftIntakeWheel");
       // DcMotor pivotrightIntakeWheel= hardwareMap.dcMotor.get("pivotrightIntakeWheel");
        Servo flap = hardwareMap.servo.get("flap");
        double x;
        double y;
        double r;
        double frontLeftPower;
        double frontRightPower;
        double backRightPower;
        double backLeftPower;
        // Reverse the right side motors. This may be wrong for your setup.
        // If your robot moves backwards when commanded to go forwards,
        // reverse the left side instead.
        // See the note about this earlier on this page.
        frontLeftMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        backLeftMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        //rightIntakeWheel.setDirection(CRServo.Direction.REVERSE); //might need to reverse left one??
   //     pivotrightIntakeWheel.setDirection(DcMotorSimple.Direction.REVERSE); //might need to reverse left one??
        // Retrieve the IMU from the hardware map
        IMU imu = hardwareMap.get(IMU.class, "imu");
        // Adjust the orientation parameters to match your robot
        IMU.Parameters parameters = new IMU.Parameters(new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.UP,
                RevHubOrientationOnRobot.UsbFacingDirection.FORWARD));
        // Without this, the REV Hub's orientation is assumed to be logo up / USB forward
        imu.initialize(parameters);
        waitForStart();
        if (isStopRequested()) return;
        while (opModeIsActive()) {
            x = gamepad1.right_stick_x;
            y = -gamepad1.right_stick_y;
            r = gamepad1.left_stick_x;
            frontLeftPower = x + y - r;
            frontRightPower = -x + y + r;
            backLeftPower = -x + y - r;
            backRightPower = x + y + r;

            if (!gamepad1.square) {
                frontLeftMotor.setPower(frontLeftPower);
                frontRightMotor.setPower(frontRightPower);
                backLeftMotor.setPower(backLeftPower);
                backRightMotor.setPower(backRightPower);
            }
        /*    if (gamepad1.right_trigger == 1) {
                IntakeMotor.setPower(-0.75);
            } */
            //outtake
            if (gamepad1.left_trigger == 1) {
                OuttakeMotor.setPower(1);
            }
            //stop intake/outtake
        //    if (gamepad1.right_bumper) {
         //       IntakeMotor.setPower(0);
            }
        if(gamepad1.right_trigger == 1){

        }
            if(gamepad1.left_bumper){
                OuttakeMotor.setPower(0);
            }
            if(gamepad1.triangle){
                flap.setPosition(0.3);
            }
            else if(gamepad1.circle){
                flap.setPosition(0.6);
            }
            //one close one far?
        }
    }
