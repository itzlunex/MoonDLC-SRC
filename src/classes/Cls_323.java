package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_323 {
    private long id_0983;
    private float id_5852;
    private Cls_086 id_5059;
    private long id_5853;
    private float id_5854;
    private float id_2769;
    private boolean id_5697;
    private boolean id_5855;
    private static final int zankzny = 2003989047;
    private static final int yyiptqlkih2 = -774248360;

    public Cls_323(long var1, float var3, Cls_086 var4) {
        this.id_0983 = var1;
        this.id_5059 = var4;
        this.id_5852 = var3;
        this.id_5854 = var3;
        this.id_2769 = var3;
        this.id_5697 = true;
    }

    public Cls_323(long var1, Cls_086 var3) {
        this(var1, 0.0F, var3);
    }



    public void id_3027(float var1) {
        this.id_5852 = var1;
        this.id_5854 = var1;
        this.id_2769 = var1;
        this.id_5697 = true;
    }

    private static String[] jj9godadgszmc(String var0) {
        return var0.split("\b\u001e", -1);
    }

    public void id_5856() {
        this.id_5857(0.0F);
    }

    public boolean id_5858() {
        return this.id_5697;
    }

    public void id_1625(boolean var1) {
        this.id_1640(var1 ? 1.0F : 0.0F);
    }

    public long id_5859() {
        return this.id_5853;
    }

    public void id_5860(boolean var1) {
        this.id_5855 = var1;
    }

    public void id_5861(float var1) {
        if (var1 != this.id_2769) {
            this.id_5854 = this.id_5852;
            this.id_2769 = var1;
            this.id_5853 = System.currentTimeMillis();
            this.id_5697 = false;
        }
    }

    public void id_5862(float var1) {
        this.id_5854 = var1;
    }

    private static CallSite ug1icyka3(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ zankzny ^ var1.hashCode()) + var5 + yyiptqlkih2 + var8 ^ zankzny, 15) + yyiptqlkih2
                );
            }

            String[] var9 = jj9godadgszmc(new String(var7));
            int var10 = Integer.parseInt(var9[0]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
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

    public void id_5863(float var1) {
        this.id_2769 = var1;
    }

    public void id_5864(long var1) {
        this.id_0983 = var1;
    }

    public void id_5857(float var1) {
        this.id_5852 = var1;
        this.id_5854 = var1;
        this.id_2769 = var1;
        this.id_5697 = true;
    }

    public float id_5323() {
        return this.id_5852;
    }

    public void id_5865(boolean var1) {
        this.id_5697 = var1;
    }

    public float id_5189() {
        return this.id_1640(this.id_2769);
    }

    public long id_5866() {
        return this.id_0983;
    }

    public boolean id_5486() {
        return this.id_5855;
    }

    public void id_3209(Cls_086 var1) {
        this.id_5059 = var1;
    }

    public float id_1640(float var1) {
        long var2 = System.currentTimeMillis();
        if (var1 != this.id_2769) {
            this.id_5854 = this.id_5852;
            this.id_2769 = var1;
            this.id_5853 = var2;
            this.id_5697 = false;
        }

        long var4 = var2 - this.id_5853;
        if (var4 >= this.id_0983) {
            this.id_5852 = this.id_2769;
            this.id_5697 = true;
            return this.id_5852;
        } else {
            float var6 = (float)var4 / (float)this.id_0983;
            float var7 = this.id_5059.ease(var6, 0.0F, 1.0F, 1.0F);
            this.id_5852 = this.id_5854 + (this.id_2769 - this.id_5854) * var7;
            return this.id_5852;
        }
    }

    public Cls_086 id_5867() {
        return this.id_5059;
    }

    public float id_5868() {
        return this.id_5854;
    }

    public float Cls_235() {
        return this.id_2769;
    }

    public void id_0978(long var1) {
        this.id_5853 = var1;
    }
}
