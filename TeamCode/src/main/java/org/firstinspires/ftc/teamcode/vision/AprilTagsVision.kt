package org.firstinspires.ftc.teamcode.vision

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D
import org.firstinspires.ftc.vision.VisionPortal
import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection
import org.firstinspires.ftc.vision.apriltag.AprilTagGameDatabase
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor
import kotlin.math.abs

class AprilTagsVision {
    val processor = AprilTagProcessor.Builder()
        .setTagLibrary(AprilTagGameDatabase.getCurrentGameTagLibrary())
        .build();
    fun getTags() : ArrayList<AprilTagDetection> {
        return processor.detections
    }
    fun getRobotPosition() : Pose3D? {
        for (tag in processor.detections) {
            return tag.robotPose
        }
        return null
    }
    fun getHives(): List<AprilTagClusterDetection> {
        return processor.detections.filterIsInstance<AprilTagClusterDetection>().filter { cluster ->
            val name = cluster.metadata?.name ?: ""
            name.startsWith("R") && abs(cluster.ftcPose.roll) < 90.0
        }
    }
}