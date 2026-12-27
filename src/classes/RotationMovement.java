package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.Vec3d;

public class RotationMovement {
    private Vec3d position;
    private float id_9386;
    private float id_9387;
    private Vec3d position2;

    public RotationMovement(Vec3d position, float var2, float var3, Vec3d position2) {
        this.position = position;
        this.id_9386 = var2;
        this.id_9387 = var3;
        this.position2 = position2;
    }

    public Vec3d getPosition2() {
        return this.position2;
    }

    public float id_9390() {
        return this.id_9387;
    }

    public float id_9391() {
        return this.id_9386;
    }

    public void setPosition(Vec3d position) {
        this.position = position;
    }

    public Vec3d getPosition() {
        return this.position;
    }

    public void setPosition2(Vec3d position) {
        this.position2 = position;
    }
}
