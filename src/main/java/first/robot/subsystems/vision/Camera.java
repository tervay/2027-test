package first.robot.subsystems.vision;

import org.littletonrobotics.junction.Logger;
import org.wpilib.util.Alert;
import org.wpilib.util.Alert.Level;

public class Camera {
    private final CameraConfig config;
    private final CameraIO io;
    private final CameraIOInputsAutoLogged inputs = new CameraIOInputsAutoLogged();
    private final Alert disconnectedAlert;

    public Camera(CameraConfig config, CameraIO io) {
        this.config = config;
        this.io = io;
        disconnectedAlert = new Alert(
            "cameraDisconnected" + config.name(), "Camera " + config.name() + " disconnected.", Level.HIGH);
    }

    public void periodic() {
        io.updateInputs(inputs);
        Logger.processInputs("Vision/Cameras/" + config.name(), inputs);
        disconnectedAlert.set(!inputs.connected);
    }
}
