package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_744 {
    public static Cls_744 id_10543 = new Cls_744();
    protected float id_9857;
    protected float id_2620;
    protected float HitMarkerModule;
    protected float id_9858;
    private static final int ihylt5cpp = -1534282160;
    private static final int p712hm67gk6qb = 821166278;

    public Cls_744(float var1, float var2, float var3, float var4) {
        this.id_9857 = var1;
        this.id_2620 = var2;
        this.HitMarkerModule = var3;
        this.id_9858 = var4;
    }

    public Cls_744() {
    }



    public boolean id_10763(float var1, float var2, float var3, float var4) {
        return this.id_9857 > var1 && this.id_9857 + this.HitMarkerModule < var1 + var3 && this.id_2620 > var2 && this.id_2620 + this.id_9858 < var2 + var4;
    }

    public Cls_744 id_4799(float var1) {
        return new Cls_744(var1, this.id_2620, this.HitMarkerModule, this.id_9858);
    }

    public Cls_744 id_5336(float var1) {
        return new Cls_744(this.id_9857 + var1, this.id_2620 + var1, this.HitMarkerModule - var1 * 2.0F, this.id_9858 - var1 * 2.0F);
    }

    public Cls_744 id_0582(float var1) {
        return new Cls_744(this.id_9857, var1, this.HitMarkerModule, this.id_9858);
    }

    public float id_2302() {
        return this.id_2620;
    }

    public boolean Cls_112(double var1, double var3) {
        return Cls_759.id_7286(this.id_9857, this.id_2620, this.HitMarkerModule, this.id_9858, var1, var3);
    }

    public static Cls_744 id_7558(Cls_744 var0, Cls_744 var1, double var2) {
        float var4 = (float)(var0.id_9857 + (var1.id_9857 - var0.id_9857) * var2);
        float var5 = (float)(var0.id_2620 + (var1.id_2620 - var0.id_2620) * var2);
        float var6 = (float)(var0.HitMarkerModule + (var1.HitMarkerModule - var0.HitMarkerModule) * var2);
        float var7 = (float)(var0.id_9858 + (var1.id_9858 - var0.id_9858) * var2);
        return new Cls_744(var4, var5, var6, var7);
    }

    public float Cls_437() {
        return this.HitMarkerModule;
    }

    public void id_10764(float var1) {
        this.HitMarkerModule = var1;
    }

    private static String[] rwaata6mqdb(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite kz15zzp9hhw(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ ihylt5cpp ^ var1.hashCode()) + var5 + p712hm67gk6qb + var8 ^ ihylt5cpp, 11) + p712hm67gk6qb
                );
            }

            String[] var9 = rwaata6mqdb(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[1], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[2], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[2], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    public void id_10765(float var1, float var2, float var3, float var4) {
        this.id_9857 = var1;
        this.id_2620 = var2;
        this.HitMarkerModule = var3;
        this.id_9858 = var4;
    }

    public float id_2301() {
        return this.id_9857;
    }

    public float id_1008() {
        return this.id_9858;
    }

    public Cls_744 id_6414(float var1) {
        return new Cls_744(this.id_9857, this.id_2620, this.HitMarkerModule, var1);
    }

    public void id_10766(float var1) {
        this.id_2620 = var1;
    }

    public void id_10767(float var1) {
        this.id_9858 = var1;
    }

    public Cls_744 id_10768(float var1) {
        return new Cls_744(this.id_9857, this.id_2620, var1, this.id_9858);
    }

    public void id_10769(float var1) {
        this.id_9857 = var1;
    }

    public boolean id_10770(float var1, float var2, float var3, float var4) {
        return this.id_9857 + this.HitMarkerModule > var1 && this.id_9857 < var1 + var3 && this.id_2620 + this.id_9858 > var2 && this.id_2620 < var2 + var4;
    }

    public boolean id_10563(Cls_744 var1) {
        return this.id_10763(var1.id_2301(), var1.id_2302(), var1.Cls_437(), var1.id_1008());
    }

    public boolean id_10771(Cls_744 var1) {
        return this.id_10770(var1.id_2301(), var1.id_2302(), var1.Cls_437(), var1.id_1008());
    }
}
