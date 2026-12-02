package first.robot.subsystems.vision;

import org.littletonrobotics.junction.AutoLog;

public interface CoprocessorIO {
    @AutoLog
    public static class CoprocessorIOInputs {
        public double cpuUsage = 0.0;
    }

    public default void updateInputs(CoprocessorIOInputs inputs) {}
}
