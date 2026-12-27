package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.Vec3d;
import net.minecraft.util.Identifier;
import net.minecraft.client.render.Camera;

public class id_6582 {
    public final long startTime = System.currentTimeMillis();
    public final long life;

    public id_6582(
        KillEffectsModule owner,
        Vec3d pos,
        double vx, double vy, double vz,
        Cls_349 color,
        boolean b,
        long life,
        float size,
        Identifier tex
    ) {
        this.life = life;
    }

    public void id_7144() {
    }

    public void id_7145(Camera cam, float tickDelta, Cls_813 r1, Cls_813 r2) {
    }

    public boolean id_7146() {
        return System.currentTimeMillis() - this.startTime > this.life;
    }
}
