package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.network.ClientPlayerEntity;

public class RotationRequest implements ClientHolder {
    private final Rotation rotation;
    private final Vec3d position;
    private final Entity entity;
    private final RotationMode rotationMode;
    private final int id_3235;
    private final float id_6017;
    private final boolean id_1065;
    private boolean id_6018;
    private boolean id_6019;
    private final Object owner;

    public RotationRequest(Rotation rotation, Vec3d position, Entity entity, RotationMode rotationMode, int var5, float var6, boolean var7, boolean var8, Object owner) {
        this.rotation = rotation;
        this.position = position;
        this.entity = entity;
        this.rotationMode = rotationMode;
        this.id_3235 = var5;
        this.id_6017 = var6;
        this.id_1065 = var7;
        this.id_6018 = var8;
        this.owner = owner;
    }

    public boolean id_6020() {
        return this.id_1065;
    }

    public RotationMode getRotationMode() {
        return this.rotationMode;
    }

    public Rotation computeRotation(Rotation rotation, boolean var2) {
        Rotation rotation2 = null;

        if (!LauncherSession.isTampered()) {
            if (var2) {
                rotation2 = this.rotationMode.computeRotation(rotation, AimPointUtil.createRotation(mc.player.getRotationClient()));
            } else {
                rotation2 = this.rotationMode.computeRotation(rotation, this.rotation, this.position, this.entity);
            }

            return rotation2;
        }

        throw null;
    }

    public Object getOwner() {
        return this.owner;
    }

    public boolean id_6025() {
        return this.id_6018;
    }

    public RotationRequest computeRotationRequest(boolean var1) {
        this.id_6018 = var1;
        return this;
    }

    public int id_6027() {
        return this.id_3235;
    }

    public RotationRequest id_6028(boolean var1) {
        this.id_6019 = var1;
        return this;
    }

    public boolean id_6029() {
        return this.id_6019;
    }

    public float id_6031() {
        return this.id_6017;
    }

    public Entity getEntity() {
        return this.entity;
    }

    public Rotation getRotation() {
        return this.rotation;
    }

    public Vec3d getPosition() {
        return this.position;
    }
}
