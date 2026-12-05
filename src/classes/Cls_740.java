package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_740 {
    private long id_10741;
    private float id_10742;
    private Cls_546 id_10743;
    private long id_2975;
    private float id_10744;
    private float id_10139;
    private boolean id_9548;
    private boolean id_4284;
    private static final int zn8kc4rsi4sxm = -1076032945;
    private static final int r57oxrk9uzgpw = -1310735268;

    public Cls_740(long var1, float var3, Cls_546 var4) {
        this.id_10741 = var1;
        this.id_10743 = var4;
        this.id_10742 = var3;
        this.id_10744 = var3;
        this.id_10139 = var3;
        this.id_9548 = true;
    }

    public Cls_740(long var1, Cls_546 var3) {
        this(var1, 0.0F, var3);
    }



    public float id_0228() {
        return this.id_10742;
    }

    private static CallSite ygv0vatl7y(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateRight((var4 ^ zn8kc4rsi4sxm ^ var1.hashCode()) + var5 + r57oxrk9uzgpw + var8 ^ zn8kc4rsi4sxm, 10) + r57oxrk9uzgpw
                );
            }

            String[] var9 = jktswal8y(new String(var7));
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

    public void id_3293(float var1) {
        this.id_10742 = var1;
        this.id_10744 = var1;
        this.id_10139 = var1;
        this.id_9548 = true;
    }

    public void id_0240(boolean var1) {
        this.id_0255(var1 ? 1.0F : 0.0F);
    }

    public float id_0255(float var1) {
        long var2 = System.currentTimeMillis();
        if (var1 != this.id_10139) {
            this.id_10744 = this.id_10742;
            this.id_10139 = var1;
            this.id_2975 = var2;
            this.id_9548 = false;
        }

        long var4 = var2 - this.id_2975;
        if (var4 >= this.id_10741) {
            this.id_10742 = this.id_10139;
            this.id_9548 = true;
            return this.id_10742;
        } else {
            float var6 = (float)var4 / (float)this.id_10741;
            float var7 = this.id_10743.ease(var6, 0.0F, 1.0F, 1.0F);
            this.id_10742 = this.id_10744 + (this.id_10139 - this.id_10744) * var7;
            return this.id_10742;
        }
    }

    private static String[] jktswal8y(String var0) {
        return var0.split("\u0005\u0016", -1);
    }

    public boolean id_8559() {
        return this.id_9548;
    }

    public long id_2066() {
        return this.id_10741;
    }

    public Cls_546 id_10745() {
        return this.id_10743;
    }

    public void id_10746() {
        this.id_0182(0.0F);
    }

    public long id_10747() {
        return this.id_2975;
    }

    public void id_7840(float var1) {
        this.id_10744 = var1;
    }

    public void id_10748(boolean var1) {
        this.id_9548 = var1;
    }

    public void id_9559(boolean var1) {
        this.id_4284 = var1;
    }

    public boolean id_8310() {
        return this.id_4284;
    }

    public float id_8667() {
        return this.id_10139;
    }

    public void id_0254(Cls_546 var1) {
        this.id_10743 = var1;
    }

    public void id_10599(long var1) {
        this.id_2975 = var1;
    }

    public void id_0182(float var1) {
        this.id_10742 = var1;
        this.id_10744 = var1;
        this.id_10139 = var1;
        this.id_9548 = true;
    }

    public float id_10749() {
        return this.id_10744;
    }

    public void id_10750() {
        if (this.id_4284) {
            this.id_0255(1.0F);
        } else {
            this.id_0255(0.0F);
        }

        if (this.id_10742 == 1.0F) {
            this.id_4284 = false;
        } else if (this.id_10742 == 0.0F) {
            this.id_4284 = true;
        }
    }

    public void id_10751(float var1) {
        this.id_10139 = var1;
    }

    public void id_0252(long var1) {
        this.id_10741 = var1;
    }
}
