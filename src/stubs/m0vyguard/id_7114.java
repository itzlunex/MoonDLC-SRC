package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_4184;

public class id_7114 {
    public final long startTime = System.currentTimeMillis();
    public final long life;

    public id_7114(
        KillEffectsModule owner,
        class_243 center,
        double x, double y, double z,
        float dx, float dy, float dz,
        double vx, double vy, double vz,
        Cls_349 c1, Cls_349 c2,
        float t, boolean b,
        long life, float size,
        class_2960 tex
    ) {
        this.life = life;
    }

    public void id_7147(float a, float b) {
    }

    public void id_5712(class_4184 cam, float tickDelta, float a, float b, float c, Cls_813 r1, Cls_813 r2) {
    }

    public boolean id_7148() {
        return System.currentTimeMillis() - this.startTime > this.life;
    }
}
