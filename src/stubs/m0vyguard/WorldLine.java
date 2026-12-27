package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import net.minecraft.util.math.Vec3d;

public final class WorldLine {
    public final Vec3d a;
    public final Vec3d b;
    public final float c;
    public final Color d;
    public final float e;

    public WorldLine(Vec3d a, Vec3d b, float c, Color d, float e) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        this.e = e;
    }
}
