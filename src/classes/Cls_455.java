package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_243;

public final class Cls_455 {
    public final class_243 id_7891;
    public final int id_7892;
    public final float id_0456;
    public final long id_1578;
    public final float id_7893;
    public final float id_7894;
    public final float id_5070;

    public Cls_455(class_243 var1, int var2, float var3, long var4, float var6, float var7, float var8) {
        this.id_7891 = var1;
        this.id_7892 = var2;
        this.id_0456 = var3;
        this.id_1578 = var4;
        this.id_7893 = var6;
        this.id_7894 = var7;
        this.id_5070 = var8;
    }

    public float Cls_717(long var1) {
        return (float)(var1 - this.id_1578) / this.id_0456;
    }

    private static String[] un6ryaq9c6(String var0) {
        return var0.split("\u0001\u001e", -1);
    }
}
