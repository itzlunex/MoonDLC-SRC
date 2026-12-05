package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;

public class Cls_168 {
    protected final Cls_259 id_3271;
    protected final Cls_259 id_3272;
    protected final Cls_259 id_3273;
    protected final Cls_259 id_3274;
    private static final int md39b1s = 1041120033;
    private static final int yzjiqyz0 = 390311623;

    protected Cls_168(Cls_259 var1, Cls_259 var2, Cls_259 var3, Cls_259 var4) {
        this.id_3271 = var1;
        this.id_3272 = var2;
        this.id_3273 = var3;
        this.id_3274 = var4;
    }



    public Cls_168 id_3275() {
        return this;
    }

    public Cls_168 Cls_573(float var1) {
        return new Cls_168(this.id_3271.id_0724(var1), this.id_3272.id_0724(var1), this.id_3273.id_0724(var1), this.id_3274.id_0724(var1));
    }

    public Cls_259 id_3276() {
        return this.id_3273;
    }

    public Cls_259 id_3277() {
        return this.id_3274;
    }

    public static Cls_168 id_3278(Cls_259 var0, Cls_259 var1, Cls_259 var2, Cls_259 var3) {
        return new Cls_168(var0, var1, var2, var3);
    }

    public Cls_259 id_3279() {
        return this.id_3272;
    }

    public static Cls_168 id_3280(List var0) {
        return new Cls_168((Cls_259)var0.get(0), (Cls_259)var0.get(1), (Cls_259)var0.get(2), (Cls_259)var0.get(3));
    }

    private static CallSite rzdt68k4bxo(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ md39b1s ^ var1.hashCode()) + var5 + yzjiqyz0 + var8 ^ md39b1s, 13) + yzjiqyz0);
            }

            String[] var9 = kbmo5osuolunq3(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[2], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[1], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[1], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] kbmo5osuolunq3(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public Cls_259 id_3281() {
        return this.id_3271;
    }
}
