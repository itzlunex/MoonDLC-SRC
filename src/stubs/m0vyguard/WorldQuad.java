package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import net.minecraft.util.math.Vec3d;

public final class WorldQuad {
    public final Vec3d a;
    public final Vec3d b;
    public final Color c;

    public WorldQuad(Vec3d a, Vec3d b, Color c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }
}
