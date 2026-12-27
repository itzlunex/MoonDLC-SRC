package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1297;
import net.minecraft.class_243;

public abstract class Cls_210 implements Cls_595, Cls_290 {
    private final String id_4393;

    public Cls_210(String var1) {
        this.id_4393 = var1;
    }

    @Override
    public String getName() {
        return this.id_4393;
    }

    public Cls_356 id_4394(Cls_356 var1, Cls_356 var2) {
        return id_4397(this, var1, var2, null, null);
    }

    public Cls_356 id_3648(Cls_356 var1, Cls_356 var2, class_243 var3) {
        return this.id_4398(var1, var2, var3, null);
    }

    public abstract Cls_356 id_4398(Cls_356 var1, Cls_356 var2, class_243 var3, class_1297 var4);

    private static Cls_356 id_4397(Cls_210 var0, Cls_356 var1, Cls_356 var2, class_243 var3, class_1297 var4) {
        return var0.id_4398(var1, var2, var3, var4);
    }

    private static String[] gw90nxb009l(String var0) {
        return var0.split("\u0005\u0010", -1);
    }
}
