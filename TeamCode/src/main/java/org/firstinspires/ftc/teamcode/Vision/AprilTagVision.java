//package org.firstinspires.ftc.teamcode.Vision;
//
//import android.util.Size;
//
//import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
//import com.qualcomm.robotcore.hardware.HardwareMap;
//
//import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
//import org.firstinspires.ftc.vision.VisionPortal;
//import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
//import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
//
//import java.util.ArrayList;
//import java.util.Optional;
//
//public class AprilTagVision {
//    public static AprilTagProcessor aprilTag;
//    public static Optional<ArrayList<AprilTagDetection>> latestATResults = Optional.empty();
//
//    public static void init(HardwareMap hwMap) {
//
//        VisionPortal.Builder builder = new VisionPortal.Builder();
//        aprilTag = AprilTagProcessor.easyCreateWithDefaults();
//        builder.setCamera(hwMap.get(WebcamName.class, "Webcam 1"));
//        builder.setStreamFormat(VisionPortal.StreamFormat.YUY2);
//        builder.setCameraResolution(new Size(1280, 720));
//        builder.addProcessor(aprilTag);
//        VisionPortal visionPortal = builder.build();
//        visionPortal.resumeStreaming();
//
//
//    }
//}
