package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_4184;

public class id_6582 {
    public final long startTime = System.currentTimeMillis();
    public final long life;

    public id_6582(
        KillEffectsModule owner,
        class_243 pos,
        double vx, double vy, double vz,
        Cls_349 color,
        boolean b,
        long life,
        float size,
        class_2960 tex
    ) {
        this.life = life;
    }

    public void id_7144() {
    }

    public void id_7145(class_4184 cam, float tickDelta, Cls_813 r1, Cls_813 r2) {
    }

    public boolean id_7146() {
        return System.currentTimeMillis() - this.startTime > this.life;
    }
}
