package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.Camera;

public class KillShockwave {
    public final long startTime = System.currentTimeMillis();

    public KillShockwave(KillEffectsModule owner, Vec3d pos, float height, ClientColor color) {
    }

    public void id_2801(Camera cam, float tickDelta, BillboardBatch r1, BillboardBatch r2, BillboardBatch r3) {
    }

    public boolean id_7143() {
        return System.currentTimeMillis() - this.startTime > 2000L;
    }
}
