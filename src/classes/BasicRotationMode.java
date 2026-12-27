package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;

public class BasicRotationMode extends RotationMode {
    private static final int id_1679 = 360372956;
    private static final int id_0715 = -1519443540;

    public BasicRotationMode() {
        super("Basic");
    }

    @Override
    public Rotation computeRotation(Rotation rotation, Rotation rotation2, Vec3d position, Entity entity) {
        return rotation2;
    }
}
