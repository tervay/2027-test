// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot.subsystems.vision;

import org.photonvision.PhotonCamera;

/** Add your docs here. */
public class CameraIOPhoton implements CameraIO {
    private final PhotonCamera camera;

    public CameraIOPhoton(CameraConfig config) {
        camera = new PhotonCamera(config.name());
    }

    @Override
    public void updateInputs(CameraIOInputs inputs) {
        inputs.connected = camera.isConnected();
    }
}
