package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_3532;
import net.minecraft.class_4050;
import net.minecraft.class_746;
import us.movy.moondlc.Moondlc;

public class Cls_802 implements Cls_412 {
    private final Cls_236 id_11378;
    private Cls_772 id_11379 = Cls_772.id_4832;
    private final Cls_772 id_5047 = Cls_772.id_4832;
    private Cls_772 Cls_652 = Cls_772.id_4832;
    private Cls_772 id_3284 = Cls_772.id_4832;
    private Cls_025 Cls_445 = Cls_025.id_0863;
    private Cls_790 id_8685;
    private final Cls_447 id_11380 = new Cls_447();

    public Cls_802(Cls_236 var1) {
        this.id_11378 = var1;
        Moondlc.getInstance().getEventManager().id_3618(this);
    }

    public Cls_025 id_5735() {
        return this.Cls_445;
    }

    private static String[] mrdtaowwz4w1p8(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public Cls_772 id_0505() {
        return this.id_11379;
    }

    public boolean id_0504() {
        return this.Cls_445 == Cls_025.id_0863;
    }

    public Cls_790 id_0503() {
        return this.id_8685;
    }

    public void id_8973(class_1297 var1, long var2, long var4, long var6, Cls_294 var8, Cls_299 var9) {
        double var10 = 0.0;
        double var12 = 0.0;
        double var14 = 0.0;
        double var16 = 0.0;
        double var18 = 0.0;
        double var20 = 0.0;
        double var22 = 0.0;
        float var24 = 0.0F;
        float var25 = 0.0F;

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (var1 != null) {
            if (mc.field_1724 != null) {
                var10 = var1.method_23317();
                var12 = var1.method_23318() + id_11382(var1, var1.method_18376());
                var14 = var1.method_23321();
                var16 = var10 - mc.field_1724.method_23317();
                var18 = var12 - (mc.field_1724.method_23318() + mc.field_1724.method_18381(id_8245(mc.field_1724)));
                var20 = var14 - id_11383(mc.field_1724);
                var22 = Math.sqrt(var16 * var16 + var20 * var20);
                var24 = (float)Math.toDegrees(Math.atan2(var20, var16)) - 90.0F;
                var25 = (float)(-Math.toDegrees(Math.atan2(var18, var22)));
                Cls_772 var26 = new Cls_772(var24, var25);
                id_1076(this, var26, var9, (float)var2, (float)var4, (float)var6, var8);
            }
        }
    }

    private Cls_772 id_11384(Cls_772 var1, Cls_772 var2) {
        return id_0406.id_11200(var1, var2);
    }

    private float id_11385(float var1, float var2, float var3) {
        float var4 = id_0406.id_1475(var1, var2);
        float var5 = Math.abs(var4);
        if (!(var5 <= var3) && !(var3 >= 179.0F)) {
            long var6 = mc.field_1724 != null ? mc.field_1724.field_6012 : id_4541() / (50L);
            float var8 = 1.0F
                + (float)id_11386(var6 * 1.7) * 0.08F;
            float var9 = (float)Math.sin(
                    Math.min(1.0, var5 / 180.0)
                        * 1.5707963267948966
                )
                * var8;
            float var10 = Math.max(var3 * var9, 0.05F);
            return var5 <= var10 ? var2 : var1 + Math.signum(var4) * var10;
        } else {
            return var2;
        }
    }

    public void id_7700() {
        this.id_8685 = null;
        this.Cls_445 = Cls_025.id_0863;
    }

    public void id_3495(Cls_772 var1, Cls_299 var2, float var3, float var4, float var5, Cls_294 var6) {
        if (id_11388()) {
            throw null;
        }

        this.id_10357(var1, var2, var3, var4, var5, var6);
    }

    public void id_4858(float var1) {
        if (mc.field_1724 != null) {
            float var2 = class_3532.method_17821(var1, this.Cls_652.id_0036(), this.id_11379.id_0036());
            float var3 = class_3532.method_16439(var1, this.Cls_652.id_0029(), this.id_11379.id_0029());
            var3 = class_3532.method_15363(var3, -90.0F, 90.0F);
            this.id_3284 = new Cls_772(var2, var3);
        }
    }

    public void id_0559() {
        this.Cls_652 = this.id_11379;
        if (this.id_8685 == null) {
            this.id_11379 = this.id_4571();
            this.Cls_445 = Cls_025.id_0863;
        } else if (this.id_11380.Cls_363(70L)) {
            if (this.id_4571().id_11168(this.id_11379) < 1.0F) {
                this.Cls_445 = Cls_025.id_0863;
                this.id_8685 = null;
            } else {
                this.Cls_445 = Cls_025.id_0865;
                this.id_11379 = this.id_11384(
                    this.id_11379, new Cls_772(this.id_11385(this.id_11379.id_0036(), this.id_4571().id_0036(), this.id_8685.id_11266()), this.id_11385(this.id_11379.id_0029(), this.id_4571().id_0029(), this.id_8685.id_11266()))
                );
            }
        } else {
            this.Cls_445 = Cls_025.id_0864;
            this.id_11379 = this.id_11384(
                this.id_11379,
                new Cls_772(this.id_11385(this.id_11379.id_0036(), this.id_8685.id_5706().id_0036(), this.id_8685.Cls_247()), this.id_11385(this.id_11379.id_0029(), this.id_8685.id_5706().id_0029(), this.id_8685.id_11267()))
            );
        }
    }

    private boolean id_10357(Cls_772 var1, Cls_299 var2, float var3, float var4, float var5, Cls_294 var6) {
        int var7 = var6.getPriority();
        if (this.id_8685 != null && id_11389(this.id_8685) > var7 && this.Cls_445 == Cls_025.id_0864) {
            return false;
        }

        var1.id_7742(Cls_591(this.id_8685 == null ? this.id_4571().id_0036() : this.id_8685.id_5706().id_0036(), var1.id_0036()));
        this.id_8685 = new Cls_790(var1, var2, var3, var4, var5, var7);
        this.id_11380.id_0237();
        return true;
    }

    public void id_4173(Cls_772 var1, Cls_294 var2) {
        this.id_3495(
            var1,
            Cls_299.id_3499,
            180.0F,
            180.0F,
            180.0F,
            var2
        );
    }

    public boolean id_7744(Cls_772 var1, Cls_299 var2, float var3, float var4, float var5, Cls_294 var6) {
        if (!id_3561(this, var1, var2, var3, var4, var5, var6)) {
            return false;
        } else {
            this.id_11379 = var1;
            this.Cls_445 = Cls_025.id_0864;
            this.id_11380.id_0237();
            return true;
        }
    }

    public void id_9846(Cls_772 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_3495(
            var1,
            Cls_299.id_3499,
            180.0F,
            180.0F,
            180.0F,
            Cls_294.id_5518
        );
    }

    public void id_5092(Cls_772 var1, Cls_299 var2, float var3, float var4, float var5) {
        id_11391(this, var1, var2, var3, var4, var5, Cls_294.id_5518);
    }

    public Cls_772 Cls_820() {
        return this.id_5047;
    }

    private static boolean id_11388() {
        return Cls_834.id_0025();
    }

    private static boolean id_3561(Cls_802 var0, Cls_772 var1, Cls_299 var2, float var3, float var4, float var5, Cls_294 var6) {
        return var0.id_10357(var1, var2, var3, var4, var5, var6);
    }

    public void id_5128(Cls_790 var1) {
        this.id_8685 = var1;
    }

    private static int id_11389(Cls_790 var0) {
        return var0.id_11265();
    }

    public Cls_772 id_5263() {
        return this.Cls_652;
    }

    public void id_11392(Cls_772 var1) {
        this.id_3284 = var1;
    }

    public Cls_236 id_3071() {
        return this.id_11378;
    }

    public void id_4992(Cls_772 var1) {
        this.id_11379 = var1;
    }

    private static float Cls_591(float var0, float var1) {
        return id_0406.id_0407(var0, var1);
    }

    private static void id_11391(Cls_802 var0, Cls_772 var1, Cls_299 var2, float var3, float var4, float var5, Cls_294 var6) {
        var0.id_3495(var1, var2, var3, var4, var5, var6);
    }

    public Cls_772 id_5378(class_1309 var1) {
        return new Cls_772(id_10738(var1), id_11393(var1));
    }

    public Cls_772 id_4571() {
        return mc.field_1724 == null ? Cls_772.id_4832 : Cls_586(this, mc.field_1724);
    }

    public void id_2724(Cls_772 var1) {
        this.Cls_652 = var1;
    }

    public Cls_447 id_10093() {
        return this.id_11380;
    }

    public Cls_772 id_11394() {
        return this.id_3284;
    }

    public void id_11395(Cls_025 var1) {
        this.Cls_445 = var1;
    }

    private static String[] id_9054(String var0) {
        return var0.split("\u0003\u0013", -1);
    }

    private static float id_11382(class_1297 var0, class_4050 var1) {
        return var0.method_18381(var1);
    }

    private static double id_11383(class_746 var0) {
        return var0.method_23321();
    }

    private static Cls_772 Cls_586(Cls_802 var0, class_1309 var1) {
        return var0.id_5378(var1);
    }

    private static float id_10738(class_1309 var0) {
        return var0.method_36454();
    }

    private static float id_11393(class_1309 var0) {
        return var0.method_36455();
    }

    private static class_4050 id_8245(class_746 var0) {
        return var0.method_18376();
    }

    private static long id_4541() {
        return System.currentTimeMillis();
    }

    private static double id_11386(double var0) {
        return Math.sin(var0);
    }

    private static void id_1076(Cls_802 var0, Cls_772 var1, Cls_299 var2, float var3, float var4, float var5, Cls_294 var6) {
        var0.id_3495(var1, var2, var3, var4, var5, var6);
    }
}
