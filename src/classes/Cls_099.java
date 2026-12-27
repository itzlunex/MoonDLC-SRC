package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_2561;

public class Cls_099 {
    private Cls_701 id_2005;
    private float id_2006;

    public Cls_099(Cls_701 var1, float var2) {
        this.id_2005 = var1;
        this.id_2006 = var2;
    }

    public Cls_701 id_2007() {
        return this.id_2005;
    }

    public float id_0013(String var1) {
        return this.id_2005.id_2008(var1, this.id_2006);
    }

    public float Cls_025(class_2561 var1) {
        return this.id_2005.id_2009(var1, this.id_2006);
    }

    public float id_2010() {
        return this.id_2006 * 0.7F;
    }

    public float id_2011() {
        return this.id_2006;
    }

    private static String[] alucgzwn(String var0) {
        return var0.split("\u0001\u0018", -1);
    }
}
