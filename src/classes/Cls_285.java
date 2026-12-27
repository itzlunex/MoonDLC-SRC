package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;

public final class Cls_285 {
    public final int id_5482;
    public final int id_4814;
    public final long id_0340 = System.currentTimeMillis();
    public final Deque<Vec3d> id_1826 = new ArrayDeque<>();
    public final Cls_740 id_5483 = new Cls_740(500L, 0.0F, Cls_546.id_5484);
    public Vec3d id_5485;
    public Vec3d id_5486;
    public Vec3d id_5487;
    public boolean id_3317;

    public Cls_285(Vec3d var1, Vec3d var2, int var3, int var4) {
        this.id_5485 = var1;
        this.id_5486 = var1;
        this.id_5487 = var2;
        this.id_5482 = var3;
        this.id_4814 = var4;
        this.id_1826.addLast(var1);
        this.id_5483.id_0255(1.0F);
    }

    public float id_5491() {
        double var1 = (Math.sin(this.id_5492() / 300.0) + 1.0)
            * 0.5;
        return (float)Math.min(id_5493(this.id_5483), var1);
    }

    public long id_5492() {
        return System.currentTimeMillis() - this.id_0340;
    }

    private static String[] id_4183(String var0) {
        return var0.split("\b\u0013", -1);
    }

    private static float id_5493(Cls_740 var0) {
        return var0.id_0228();
    }

    public boolean id_3865(float var1, int var2, Vec3d var3) {
        ThreadLocalRandom var4 = ThreadLocalRandom.current();
        double var5 = 0.01;
        double var7 = var1 * 1.5;
        this.id_5485 = this.id_5486;
        this.id_5487 = new Vec3d(
            MathHelper.clamp(this.id_5487.x + var4.nextDouble(-var5, var5), -var7, var7),
            MathHelper.clamp(this.id_5487.y + var4.nextDouble(-var5, var5), -var7, var7),
            MathHelper.clamp(this.id_5487.z + var4.nextDouble(-var5, var5), -var7, var7)
        );
        this.id_5486 = this.id_5486.add(this.id_5487);
        this.id_1826.addLast(this.id_5486);

        while (this.id_1826.size() > Math.max(2, var2)) {
            this.id_1826.removeFirst();
        }

        if (!this.id_3317 && this.id_5492() >= 7500L) {
            this.id_3317 = true;
        }

        this.id_5483.id_0255(this.id_3317 ? 0.0F : 1.0F);
        return this.id_5492() >= 8000L || var3.distanceTo(this.id_5486) >= 60.0;
    }
}
