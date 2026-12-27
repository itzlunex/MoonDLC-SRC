package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import net.minecraft.util.math.Vec3d;

public final class WorldBox {
    public final Vec3d a;
    public final Vec3d b;
    public final float c;
    public final Color d;

    public WorldBox(Vec3d a, Vec3d b, float c, Color d) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
    }
}
