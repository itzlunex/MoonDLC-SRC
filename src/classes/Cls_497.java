package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_243;
import net.minecraft.class_2960;

public final class Cls_497 {
    public final int id_8388;
    public final int id_1701;
    public final class_2960 id_1707;
    public final long id_8389 = System.currentTimeMillis();
    public class_243 id_8390;
    public class_243 id_8391;
    public class_243 id_8392;

    public Cls_497(class_243 var1, class_243 var2, int var3, int var4, class_2960 var5) {
        this.id_8390 = var1;
        this.id_8391 = var1;
        this.id_8392 = var2;
        this.id_8388 = var3;
        this.id_1701 = var4;
        this.id_1707 = var5;
    }

    private static boolean Cls_711() {
        return Cls_834.id_0021();
    }

    public float Cls_289(long var1) {
        float var3 = this.id_1686(var1);
        return (float)Math.pow(Math.max(0.0F, 1.0F - var3), 1.350000023841858);
    }

    public float id_1686(long var1) {
        if (!Cls_711()) {
            Cls_834.id_0022();
        }

        return Math.min(1.0F, (float)(id_8394() - this.id_8389) / (float)var1);
    }

    public class_243 id_0891(float var1) {
        return new class_243(
            this.id_8390.field_1352 + (this.id_8391.field_1352 - this.id_8390.field_1352) * var1,
            this.id_8390.field_1351 + (this.id_8391.field_1351 - this.id_8390.field_1351) * var1,
            this.id_8390.field_1350 + (this.id_8391.field_1350 - this.id_8390.field_1350) * var1
        );
    }

    private static String[] zkvn26xpqw(String var0) {
        return var0.split("\u0005\u0014", -1);
    }

    private static long id_8394() {
        return System.currentTimeMillis();
    }

    public boolean id_1693(float var1, long var2, class_243 var4) {
        this.id_8390 = this.id_8391;
        this.id_8391 = this.id_8391.method_1019(this.id_8392);
        this.id_8392 = this.id_8392.method_1021(0.93).method_1031(0.0, -var1, 0.0);
        return System.currentTimeMillis() - this.id_8389 >= var2 || var4.method_1022(this.id_8391) >= 64.0;
    }
}
