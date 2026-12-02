package first.robot.subsystems.vision;

import java.util.Arrays;
import java.util.function.Function;
import org.littletonrobotics.junction.Logger;
import org.wpilib.command2.SubsystemBase;
import org.wpilib.util.Alert;
import org.wpilib.util.Alert.Level;

public class Vision extends SubsystemBase {
    private final CoprocessorIO coprocessorIO;
    private final CoprocessorIOInputsAutoLogged coprocessorInputs = new CoprocessorIOInputsAutoLogged();
    private final Alert coprocessorDisconnected =
        new Alert("coprocessorDisconnected", "Coprocessor disconnected.", Level.HIGH);
    private final Camera[] cameras;

    public Vision(CoprocessorIO coprocessorIO, Function<CameraConfig, CameraIO> cameraIO, CameraConfig... configs) {
        this.coprocessorIO = coprocessorIO;
        cameras = Arrays.stream(configs).map(c -> new Camera(c, cameraIO.apply(c))).toArray(Camera[]::new);
    }

    @Override
    public void periodic() {
        coprocessorIO.updateInputs(coprocessorInputs);
        Logger.processInputs("Vision/Coprocessor", coprocessorInputs);
        coprocessorDisconnected.set(Double.isNaN(coprocessorInputs.cpuUsage));

        for (Camera camera : cameras) {
            camera.periodic();
        }
    }
}
