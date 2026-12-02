package first.robot.subsystems.vision;

import org.wpilib.math.geometry.Transform3d;

public final class VisionConstants {
    public static final CameraConfig[] CAMERAS = {
        CameraConfig.builder().name("A").robotToCamera(new Transform3d()).build(),
        CameraConfig.builder().name("B").robotToCamera(new Transform3d()).build(),
        CameraConfig.builder().name("C").robotToCamera(new Transform3d()).build()
    };
}
