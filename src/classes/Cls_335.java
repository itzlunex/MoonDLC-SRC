package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1297;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_746;

public class Cls_335 implements Cls_595 {
    private final Cls_356 id_6014;
    private final class_243 id_6015;
    private final class_1297 id_0792;
    private final Cls_210 id_6016;
    private final int id_3235;
    private final float id_6017;
    private final boolean id_1065;
    private boolean id_6018;
    private boolean id_6019;
    private final Object id_1506;

    public Cls_335(Cls_356 var1, class_243 var2, class_1297 var3, Cls_210 var4, int var5, float var6, boolean var7, boolean var8, Object var9) {
        this.id_6014 = var1;
        this.id_6015 = var2;
        this.id_0792 = var3;
        this.id_6016 = var4;
        this.id_3235 = var5;
        this.id_6017 = var6;
        this.id_1065 = var7;
        this.id_6018 = var8;
        this.id_1506 = var9;
    }

    public boolean id_6020() {
        return this.id_1065;
    }

    public Cls_210 Cls_192() {
        return this.id_6016;
    }

    public Cls_356 id_6022(Cls_356 var1, boolean var2) {
        Cls_356 var3 = null;

        if (!Cls_834.id_0025()) {
            if (var2) {
                var3 = this.id_6016.id_4394(var1, id_6023(id_6024(mc.field_1724)));
            } else {
                var3 = this.id_6016.id_4398(var1, this.id_6014, this.id_6015, this.id_0792);
            }

            return var3;
        }

        throw null;
    }

    public Object Cls_278() {
        return this.id_1506;
    }

    public boolean id_6025() {
        return this.id_6018;
    }

    public Cls_335 id_6026(boolean var1) {
        this.id_6018 = var1;
        return this;
    }

    public int id_6027() {
        return this.id_3235;
    }

    public Cls_335 id_6028(boolean var1) {
        this.id_6019 = var1;
        return this;
    }

    public boolean id_6029() {
        return this.id_6019;
    }

    private static class_241 id_6024(class_746 var0) {
        return var0.method_5802();
    }

    private static Cls_356 id_6023(class_241 var0) {
        return Cls_449.id_6030(var0);
    }

    public float id_6031() {
        return this.id_6017;
    }

    public class_1297 id_3579() {
        return this.id_0792;
    }

    public Cls_356 id_6032() {
        return this.id_6014;
    }

    public class_243 id_6033() {
        return this.id_6015;
    }
}
