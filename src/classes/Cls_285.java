package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_243;
import net.minecraft.class_3532;

public final class Cls_285 {
    public final int id_5482;
    public final int id_4814;
    public final long id_0340 = System.currentTimeMillis();
    public final Deque<class_243> id_1826 = new ArrayDeque<>();
    public final Cls_740 id_5483 = new Cls_740(500L, 0.0F, Cls_546.id_5484);
    public class_243 id_5485;
    public class_243 id_5486;
    public class_243 id_5487;
    public boolean id_3317;

    public Cls_285(class_243 var1, class_243 var2, int var3, int var4) {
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

    public boolean id_3865(float var1, int var2, class_243 var3) {
        ThreadLocalRandom var4 = ThreadLocalRandom.current();
        double var5 = 0.01;
        double var7 = var1 * 1.5;
        this.id_5485 = this.id_5486;
        this.id_5487 = new class_243(
            class_3532.method_15350(this.id_5487.field_1352 + var4.nextDouble(-var5, var5), -var7, var7),
            class_3532.method_15350(this.id_5487.field_1351 + var4.nextDouble(-var5, var5), -var7, var7),
            class_3532.method_15350(this.id_5487.field_1350 + var4.nextDouble(-var5, var5), -var7, var7)
        );
        this.id_5486 = this.id_5486.method_1019(this.id_5487);
        this.id_1826.addLast(this.id_5486);

        while (this.id_1826.size() > Math.max(2, var2)) {
            this.id_1826.removeFirst();
        }

        if (!this.id_3317 && this.id_5492() >= 7500L) {
            this.id_3317 = true;
        }

        this.id_5483.id_0255(this.id_3317 ? 0.0F : 1.0F);
        return this.id_5492() >= 8000L || var3.method_1022(this.id_5486) >= 60.0;
    }
}
