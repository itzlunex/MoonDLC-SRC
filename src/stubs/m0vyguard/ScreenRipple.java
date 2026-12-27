package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.Vec3d;

public class ScreenRipple {
    public float f;
    private final Vec3d pos;

    public ScreenRipple(Vec3d pos, double a, float b, float c, float d, float e, float f) {
        this.pos = pos;
        this.f = f;
    }

    public float id_8916() {
        return 1.0F;
    }

    public float id_1323() {
        return 1.0F;
    }

    public Vec3d getPos() {
        return this.pos;
    }

    public boolean id_6957() {
        return false;
    }
}
