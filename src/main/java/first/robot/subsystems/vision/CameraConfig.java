package first.robot.subsystems.vision;

import lombok.Builder;
import org.wpilib.math.geometry.Transform3d;

@Builder
public record CameraConfig(String name, Transform3d robotToCamera) {}
