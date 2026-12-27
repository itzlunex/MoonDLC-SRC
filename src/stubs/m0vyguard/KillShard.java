package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.Vec3d;
import net.minecraft.util.Identifier;
import net.minecraft.client.render.Camera;

public class KillShard {
    public final long startTime = System.currentTimeMillis();
    public final long life;

    public KillShard(
        KillEffectsModule owner,
        Vec3d center,
        double x, double y, double z,
        float dx, float dy, float dz,
        double vx, double vy, double vz,
        ClientColor c1, ClientColor c2,
        float t, boolean b,
        long life, float size,
        Identifier tex
    ) {
        this.life = life;
    }

    public void id_7147(float a, float b) {
    }

    public void id_5712(Camera cam, float tickDelta, float a, float b, float c, BillboardBatch r1, BillboardBatch r2) {
    }

    public boolean id_7148() {
        return System.currentTimeMillis() - this.startTime > this.life;
    }
}
