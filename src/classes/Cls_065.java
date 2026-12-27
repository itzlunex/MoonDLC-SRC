package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.Vec3d;

public class Cls_065 {
    public Vec3d id_1318;
    public Vec3d id_1319;
    public Vec3d id_1320;
    public Vec3d id_1321;
    public Vec3d id_1322;
    public Vec3d id_1323;
    public final long id_1324;
    public final long id_1325 = 500L;
    public final long id_1326 = 500L;
    public float id_1327;
    public float id_1328 = 0.0F;
    public final long id_1329;

    public Cls_065(Vec3d var1, Vec3d var2, Vec3d var3, Vec3d var4, long var5, float var7) {
        this.id_1320 = var1;
        this.id_1321 = var2;
        this.id_1322 = var3.multiply(0.04);
        this.id_1323 = var4.multiply(0.04);
        this.id_1324 = var5;
        this.id_1327 = var7;
        this.id_1319 = var2;
        this.id_1318 = var1;
        this.id_1329 = System.currentTimeMillis();
    }

    private static String[] id_1331(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public void id_1332() {
        long var1 = this.id_1333();
        if (var1 < 500L) {
            this.id_1328 = Math.min(1.0F, (float)var1 / 500.0F);
        } else if (var1 > this.id_1324 - 500L) {
            long var3 = this.id_1324 - var1;
            this.id_1328 = Math.max(0.0F, (float)var3 / 500.0F);
        } else {
            this.id_1328 = 1.0F;
        }
    }

    public void id_1334() {
        this.id_1318 = this.id_1320;
        this.id_1319 = this.id_1321;
        this.id_1320 = this.id_1320.add(this.id_1322);
        this.id_1321 = this.id_1321.add(this.id_1323);
        this.id_1322 = this.id_1322.multiply(0.98);
        this.id_1323 = this.id_1323.multiply(0.98);
    }

    public long id_1333() {
        return id_1335() - this.id_1329;
    }

    private static long id_1335() {
        return System.currentTimeMillis();
    }

    private static String[] t82oms49hw11k(String var0) {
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
