package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_332;

public abstract class Cls_361 implements Cls_140 {
    private float id_6325;
    private float id_6326;
    private float id_6327;
    private float id_6328;
    private float id_6329;
    private static final int xnbzjzkoym6 = 378549725;
    private static final int jalk2qhp50 = 19737554;



    public float Cls_264() {
        return this.id_6328;
    }

    public void id_5259(float var1) {
        this.id_6328 = var1;
    }

    public float id_6330() {
        return this.id_6329;
    }

    @Override
    public void id_1433(class_332 var1, int var2, int var3, float var4) {
    }

    @Override
    public void id_2777(double var1, double var3, int var5) {
    }

    public float id_6331() {
        return Cls_280.id_5448().id_5449();
    }

    public float id_2805() {
        return this.id_6326;
    }

    public void id_6332(float var1) {
        this.id_6327 = var1;
    }

    public float id_6333(float var1) {
        return Cls_280.id_5448().id_5447(var1);
    }

    @Override
    public void id_2778(double var1, double var3, int var5) {
    }

    public float id_6334() {
        return this.id_6325;
    }

    public float id_6335() {
        return this.id_6327;
    }

    public void id_6336(float var1) {
        this.id_6325 = var1;
    }

    public void id_6337(float var1) {
        this.id_6326 = var1;
    }

    public void id_6338(float var1) {
        this.id_6329 = var1;
    }

    @Override
    public void id_2779(int var1, int var2, int var3) {
    }

    public float id_6339() {
        return this.id_6333(2.0F);
    }

    public float id_6340() {
        return this.id_6339() * 1.5F;
    }

    @Override
    public void id_0508(double var1, double var3, double var5, double var7) {
    }

    private static CallSite cixcm18s3un1he(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ xnbzjzkoym6 ^ var1.hashCode()) + var5 + jalk2qhp50 + var8 ^ xnbzjzkoym6, 20) + jalk2qhp50
                );
            }

            String[] var9 = ljqmh0sl1bulmp(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[0], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[0], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] ljqmh0sl1bulmp(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
