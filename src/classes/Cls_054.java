package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_054 {
    private long FastBreakModule = 0L;
    private long id_1120 = 0L;
    private double id_1121 = 0.0;
    private double id_1122 = 0.0;
    private double id_1123 = 0.0;
    private Cls_381 id_1124 = Cls_381.Cls_036;
    private static final int vwtdckg6p078c = 666528100;
    private static final int hnjbqkpb30be = -1471220160;



    public Cls_054 id_1125(double var1, long var3, Cls_381 var5, boolean var6) {
        if (!this.id_1126(var6, var1)) {
            this.id_1124 = var5;
            this.id_1120 = var3;
            this.FastBreakModule = System.currentTimeMillis();
            this.id_1121 = this.id_1123;
            this.id_1122 = var1;
        }

        return this;
    }

    public void id_0317(double var1) {
        this.id_1123 = var1;
    }

    public Cls_054 Cls_652(double var1, long var3, Cls_381 var5) {
        return this.id_1125(var1, var3, var5, false);
    }

    public double id_1127() {
        return this.id_1123;
    }

    public boolean id_1128() {
        boolean var1 = this.id_1129();
        if (var1) {
            this.id_1123 = Cls_798.id_1130(this.id_1121, this.id_1122, this.id_1124.apply(this.id_1131()));
        } else {
            this.FastBreakModule = 0L;
            this.id_1123 = this.id_1122;
        }

        return var1;
    }

    public double id_1132() {
        return this.id_1122;
    }

    private double id_1131() {
        return (double)(System.currentTimeMillis() - this.FastBreakModule) / this.id_1120;
    }

    private static CallSite l0s548jh4gtv(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ vwtdckg6p078c ^ var1.hashCode()) + var5 + hnjbqkpb30be + var8 ^ vwtdckg6p078c, 11) + hnjbqkpb30be
                );
            }

            String[] var9 = iytq5fbj2ng8(new String(var7));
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

    private static String[] iytq5fbj2ng8(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public boolean id_1129() {
        return !this.id_1133();
    }

    public boolean id_1133() {
        return this.id_1131() >= 1.0;
    }

    private boolean id_1126(boolean var1, double var2) {
        return var1 && this.id_1129() && (var2 == this.id_1121 || var2 == this.id_1122 || var2 == this.id_1123);
    }

    public Cls_054 JesusModule(float var1, long var2, Cls_381 var4) {
        return this.id_1125(var1, var2, var4, false);
    }

    public double id_1134() {
        return this.id_1121;
    }

    public void id_1135(long var1) {
        this.id_1120 = var1;
    }

    public void id_1136(Cls_381 var1) {
        this.id_1124 = var1;
    }
}
