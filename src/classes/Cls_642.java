package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1297;
import net.minecraft.class_243;

public class Cls_642 {
    private final Cls_210 id_9746;
    private final boolean id_7709;
    private final boolean id_9747;
    private final float id_7721 = 2.0F;
    private int id_1549 = 5;
    private boolean id_0787;
    public static final Cls_642 id_7443 = new Cls_642();
    public static final Cls_642 id_9748 = new Cls_642();
    public static final Cls_642 id_1846 = new Cls_642();

    public Cls_642() {
        this(new Cls_327(), true, true);
    }

    public Cls_642(boolean var1) {
        this(new Cls_327(), var1);
    }

    public Cls_642(Cls_210 var1, boolean var2, boolean var3) {
        this.id_9746 = var1;
        this.id_7709 = var2;
        this.id_9747 = var3;
    }

    public Cls_642(Cls_210 var1, boolean var2) {
        this.id_9746 = var1;
        this.id_7709 = var2;
        this.id_9747 = false;
    }

    public Cls_335 id_9251(Cls_356 var1, Object var2) {
        if (!id_9749()) {
            Cls_834.id_0022();
        }

        return new Cls_335(var1, null, null, this.id_9746, this.id_1549, 2.0F, this.id_7709, this.id_9747, var2).id_6028(this.id_0787);
    }

    public Cls_335 id_4612(Cls_356 var1, class_243 var2, class_1297 var3, Object var4) {
        return new Cls_335(var1, var2, var3, this.id_9746, this.id_1549, 2.0F, this.id_7709, this.id_9747, var4).id_6028(this.id_0787);
    }

    public Cls_642 id_1337(int var1) {
        this.id_1549 = var1;
        return this;
    }

    private static Cls_335 id_8672(Cls_335 var0, boolean var1) {
        return var0.id_6028(var1);
    }

    private static boolean id_4433() {
        return Cls_834.id_0025();
    }

    public Cls_642 id_7555(boolean var1) {
        this.id_0787 = var1;
        return this;
    }

    public Cls_335 id_9752(Cls_356 var1, class_243 var2, class_1297 var3, boolean var4, boolean var5, Object var6) {
        if (id_4433()) {
            throw null;
        }

        return id_8672(new Cls_335(var1, var2, var3, this.id_9746, this.id_1549, 2.0F, var4, var5, var6), this.id_0787);
    }

    private static boolean id_9749() {
        return Cls_834.id_0021();
    }

    private static String[] xvlmk2xui1z(String var0) {
        return var0.split("\u0002\u0012", -1);
    }
}
