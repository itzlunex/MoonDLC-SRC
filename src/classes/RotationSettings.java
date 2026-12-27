package us.m0vy.moondlc.m0vyguard;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;

public class RotationSettings {
    private final RotationMode rotationMode;
    private final boolean id_7709;
    private final boolean id_9747;
    private final float id_7721 = 2.0F;
    private int id_1549 = 5;
    private boolean id_0787;
    public static final RotationSettings ROTATION_SETTINGS = new RotationSettings();
    public static final RotationSettings ROTATION_SETTINGS2 = new RotationSettings();
    public static final RotationSettings SETTINGS = new RotationSettings();

    public RotationSettings() {
        this(new BasicRotationMode(), true, true);
    }

    public RotationSettings(boolean var1) {
        this(new BasicRotationMode(), var1);
    }

    public RotationSettings(RotationMode basicRotationMode, boolean var2, boolean var3) {
        this.rotationMode = basicRotationMode;
        this.id_7709 = var2;
        this.id_9747 = var3;
    }

    public RotationSettings(RotationMode basicRotationMode, boolean var2) {
        this.rotationMode = basicRotationMode;
        this.id_7709 = var2;
        this.id_9747 = false;
    }

    public RotationRequest computeRotationRequest(Rotation rotation, Object owner) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return new RotationRequest(rotation, null, null, this.rotationMode, this.id_1549, 2.0F, this.id_7709, this.id_9747, owner).id_6028(this.id_0787);
    }

    public RotationRequest computeRotationRequest(Rotation rotation, Vec3d vec, Entity entity, Object owner) {
        return new RotationRequest(rotation, vec, entity, this.rotationMode, this.id_1549, 2.0F, this.id_7709, this.id_9747, owner).id_6028(this.id_0787);
    }

    public RotationSettings computeRotationSettings(int var1) {
        this.id_1549 = var1;
        return this;
    }

    public RotationSettings id_7555(boolean var1) {
        this.id_0787 = var1;
        return this;
    }

    public RotationRequest computeRotationRequest(Rotation rotation, Vec3d position, Entity entity, boolean var4, boolean var5, Object owner) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        return new RotationRequest(rotation, position, entity, this.rotationMode, this.id_1549, 2.0F, var4, var5, owner).id_6028(this.id_0787);
    }
}
