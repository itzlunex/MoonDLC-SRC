package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_243;

public final class Cls_345 {
    public final class_243 id_6127;
    public final float id_1471;
    public final float id_6128;
    public final float id_2195;
    public final float Cls_521;
    public final float id_1933;
    public final boolean Cls_429;
    public final Cls_206[] id_6129;
    public final float id_6130;
    public final long id_6131;
    public final List<Cls_346> id_6132 = new ArrayList<>();
    public long id_1957;

    public Cls_345(class_243 var1, float var2, float var3, float var4, float var5, float var6, boolean var7, Cls_206[] var8, float var9, long var10) {
        this.id_6127 = var1;
        this.id_1471 = var2;
        this.id_6128 = var3;
        this.id_2195 = var4;
        this.Cls_521 = var5;
        this.id_1933 = var6;
        this.Cls_429 = var7;
        this.id_6129 = var8;
        this.id_6130 = var9;
        this.id_6131 = var10;
        this.id_1957 = var10;
    }

    public float Cls_329(long var1) {
        return (float)(var1 - this.id_6131);
    }

    public float id_1601() {
        return this.id_1471 - this.id_2195;
    }

    private static String[] qfxvbj2mtjw(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
