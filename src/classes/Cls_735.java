package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_735 {
    public static final Cls_735 id_10713 = new Cls_735();
    protected float id_10714;
    protected float id_5548;
    protected float id_0134;
    protected float id_10715;
    private static final int gwh2e1kf = -598927200;
    private static final int afscvhdwqv = -1151369858;

    public Cls_735(float var1, float var2, float var3, float var4) {
        this.id_10714 = var1;
        this.id_5548 = var2;
        this.id_0134 = var3;
        this.id_10715 = var4;
    }

    public Cls_735() {
    }



    public float id_1363() {
        return this.id_10714;
    }

    public boolean id_10716(Cls_735 var1) {
        return this.id_3065(var1.id_1363(), var1.AutoWebModule(), var1.id_1364(), var1.id_1365());
    }

    public void id_6133(float var1, float var2, float var3, float var4) {
        this.id_10714 = var1;
        this.id_5548 = var2;
        this.id_0134 = var3;
        this.id_10715 = var4;
    }

    public boolean id_3065(float var1, float var2, float var3, float var4) {
        return this.id_10714 > var1 && this.id_10714 + this.id_0134 < var1 + var3 && this.id_5548 > var2 && this.id_5548 + this.id_10715 < var2 + var4;
    }

    public Cls_735 id_10717(float var1) {
        return new Cls_735(this.id_10714 + var1, this.id_5548 + var1, this.id_0134 - var1 * 2.0F, this.id_10715 - var1 * 2.0F);
    }

    public float AutoWebModule() {
        return this.id_5548;
    }

    public boolean id_8883(float var1, float var2, float var3, float var4) {
        return this.id_10714 + this.id_0134 > var1 && this.id_10714 < var1 + var3 && this.id_5548 + this.id_10715 > var2 && this.id_5548 < var2 + var4;
    }

    public void id_4679(float var1) {
        this.id_5548 = var1;
    }

    public float id_1364() {
        return this.id_0134;
    }

    public float id_1365() {
        return this.id_10715;
    }

    public void Cls_624(float var1) {
        this.id_10715 = var1;
    }

    public void id_7599(float var1) {
        this.id_10714 = var1;
    }

    public Cls_735 id_8400(float var1) {
        return new Cls_735(this.id_10714, this.id_5548, this.id_0134, var1);
    }

    private static String[] df6ha12uo78(String var0) {
        return var0.split("\u0001\u000f", -1);
    }

    public Cls_735 id_10718(float var1) {
        return new Cls_735(var1, this.id_5548, this.id_0134, this.id_10715);
    }

    public boolean id_5131(double var1, double var3) {
        return Cls_066.id_1351(this.id_10714, this.id_5548, this.id_0134, this.id_10715, var1, var3);
    }

    public void id_10581(float var1) {
        this.id_0134 = var1;
    }

    public static Cls_735 id_3639(Cls_735 var0, Cls_735 var1, double var2) {
        float var4 = (float)(var0.id_10714 + (var1.id_10714 - var0.id_10714) * var2);
        float var5 = (float)(var0.id_5548 + (var1.id_5548 - var0.id_5548) * var2);
        float var6 = (float)(var0.id_0134 + (var1.id_0134 - var0.id_0134) * var2);
        float var7 = (float)(var0.id_10715 + (var1.id_10715 - var0.id_10715) * var2);
        return new Cls_735(var4, var5, var6, var7);
    }

    public Cls_735 id_10719(float var1) {
        return new Cls_735(this.id_10714, this.id_5548, var1, this.id_10715);
    }

    public Cls_735 id_10720(float var1) {
        return new Cls_735(this.id_10714, var1, this.id_0134, this.id_10715);
    }

    public boolean id_10721(Cls_735 var1) {
        return this.id_8883(var1.id_1363(), var1.AutoWebModule(), var1.id_1364(), var1.id_1365());
    }

    private static CallSite qe649c22m6(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ gwh2e1kf ^ var1.hashCode() ^ var5 + afscvhdwqv ^ var8 * 373987055 ^ gwh2e1kf, 15) ^ afscvhdwqv
                );
            }

            String[] var9 = df6ha12uo78(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
