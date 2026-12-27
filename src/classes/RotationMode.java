package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;

public abstract class RotationMode implements ClientHolder, Named {
    private final String text;

    public RotationMode(String text) {
        this.text = text;
    }

    @Override
    public String getName() {
        return this.text;
    }

    public Rotation computeRotation(Rotation rotation2, Rotation rotation) {
        return this.computeRotation(rotation2, rotation, null, null);
    }

    public Rotation computeRotation(Rotation rotation2, Rotation rotation, Vec3d position) {
        return this.computeRotation(rotation2, rotation, position, null);
    }

    public abstract Rotation computeRotation(Rotation rotation2, Rotation rotation, Vec3d position, Entity entity);
}
