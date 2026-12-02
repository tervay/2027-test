package first.robot.subsystems.vision;

import org.wpilib.networktables.DoubleSubscriber;
import org.wpilib.networktables.NetworkTableInstance;

public class CoprocessorIOJetson implements CoprocessorIO {
      private final DoubleSubscriber cpuUsage =
      NetworkTableInstance.getDefault()
          .getTable("photonvision")
          .getSubTable("jetson")
          .getDoubleTopic("cpuUtilPct")
          .subscribe(Double.NaN);

    @Override
    public void updateInputs(CoprocessorIOInputs inputs) {
        inputs.cpuUsage = cpuUsage.get();
    }
}
