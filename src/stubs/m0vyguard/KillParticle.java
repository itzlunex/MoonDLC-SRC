package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.Vec3d;
import net.minecraft.util.Identifier;
import net.minecraft.client.render.Camera;

public class KillParticle {
    public final long startTime = System.currentTimeMillis();
    public final long life;

    public KillParticle(
        KillEffectsModule owner,
        Vec3d pos,
        double vx, double vy, double vz,
        ClientColor color,
        boolean b,
        long life,
        float size,
        Identifier tex
    ) {
        this.life = life;
    }

    public void id_7144() {
    }

    public void id_7145(Camera cam, float tickDelta, BillboardBatch r1, BillboardBatch r2) {
    }

    public boolean id_7146() {
        return System.currentTimeMillis() - this.startTime > this.life;
    }
}
