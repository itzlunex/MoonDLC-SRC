package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.SplittableRandom;
import net.minecraft.class_1309;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3532;

public final class Cls_010 implements Cls_288 {
    private static final float id_0368 = 54.0F;
    private static final float id_0369 = 42.0F;
    private static final float id_0370 = 20.0F;
    private static final float Cls_516 = 14.0F;
    private static final float id_0371 = 42.0F;
    private static final float TrailsModule = 28.0F;
    private static final float id_0372 = 4.1F;
    private static final float id_0373 = 2.85F;
    private static final float id_0374 = 0.65F;
    private static final float id_0375 = 0.45F;
    private static final float id_0376 = 0.68F;
    private static final float id_0377 = 0.78F;
    private static final float id_0378 = 14.0F;
    private static final float id_0379 = 0.16F;
    private static final float id_0380 = 1.0E-5F;
    private static final double id_0381 = 0.0125;
    private final SplittableRandom id_0382 = new SplittableRandom();
    private final Cls_638 Cls_723 = new Cls_638(Cls_440.id_0383);
    private boolean id_0384;
    private float id_0385;
    private float id_0386;
    private float id_0387;
    private float id_0388;
    private float id_0389;
    private float id_0390;
    private float id_0391;
    private float id_0392;
    private int id_0393;
    private final Cls_770 Cls_484 = new Cls_770();
    private static final int Cls_071 = -2069969070;
    private static final int id_0394 = -1142053404;
    private static final int pf1f8u0 = 335661877;
    private static final int hsldfy07ly = 582898105;



    private static double id_0395(long var0) {
        int var2 = id_0396.id_0397(1384630980);
        var2 = Integer.rotateLeft((int)var0 ^ var2, 25);
        int var3 = var2 ^ 938190102;
        if ((var3 ^ var2) != 938190102) {
            int var10000 = (Integer.rotateRight(1701605330 ^ var2, 15) + 1283402153) * 1701605331;
        }

        return Double.longBitsToDouble(var0);
    }

    @Override
    public void Cls_787(class_1309 var1) {
        int var2 = 1419107925;
        var2 = Integer.rotateLeft(var2 * -1325653239, 10) ^ -880258534;
        var2 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 13);
        int var3 = var2 ^ 763963922;
        if ((var3 ^ var2) != 763963922) {
            int var10000 = (2031940679 ^ var2) - 1971744530;
        }

        id_0398(this);
    }

    public Cls_772 id_0399(Cls_772 var1, Cls_772 var2) {
        return this.Cls_484.id_0400(var1, var2);
    }

    @Override
    public void id_0401() {
        int var1 = 1622410039;
        var1 = Integer.rotateLeft(var1 * -62481951, 20) ^ 1245108530;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 20);
        int var2 = var1 ^ -1903023768;
        if ((var2 ^ var1) != -1903023768) {
            int var10000 = (-299488673 ^ var1) + -2055520879;
        }

        this.id_0384 = false;
        this.id_0385 = 0.0F;
        this.id_0386 = 0.0F;
        this.id_0387 = 0.0F;
        this.id_0388 = 0.0F;
        this.id_0389 = 0.0F;
        this.id_0390 = 0.0F;
        this.id_0391 = 0.0F;
        this.id_0392 = 0.0F;
        this.id_0393 = 0;
        id_0402(this.Cls_723);
        this.Cls_484.id_0403();
    }

    @Override
    public Cls_772 Cls_830(Cls_772 var1, Cls_772 var2, class_1309 var3, boolean var4, boolean var5) {
        if (var1 != null && var2 != null && var3 != null && mc.field_1724 != null) {
            boolean var6 = var4 || !var5;
            this.Cls_723.id_0404();
            double var7 = var3.method_23317() - mc.field_1724.method_23317();
            double var9 = var3.method_23321() - mc.field_1724.method_23321();
            double var11 = var7 * var7 + var9 * var9;
            float var13 = this.id_0405(var1, var2, var11, var6);
            var13 = id_0406.id_0407(var1.id_0036(), var13);
            float var14 = class_3532.method_15363(var2.id_0029(), -90.0F, 90.0F);
            float var15 = var13 - var1.id_0036();
            float var16 = var14 - var1.id_0029();
            float var17 = (float)Math.hypot(var15, var16);
            if (var6) {
                this.id_0392 = 0.0F;
                this.id_0393 = 0;
            } else if (var17 > 25.0F && this.id_0393 <= 0 && this.id_0382.nextDouble() < 0.18) {
                this.id_0392 = (float)(this.id_0382.nextDouble() * 2.5 - 1.25);
                this.id_0393 = this.id_0382.nextInt(4, 10);
            } else if (this.id_0393 > 0) {
                this.id_0393--;
                this.id_0392 *= 0.65F;
            } else {
                this.id_0392 = 0.0F;
            }

            float var18 = var6 ? 0.0F : this.id_0408(var17, var11, var4, var5);
            this.id_0409(var18);
            this.id_0410(var3, var13 + this.id_0392, var14, var18);
            float var19 = this.Cls_723.id_0411(var17, var6);
            float var20 = this.Cls_723.id_0412(Cls_325.id_0413) * 0.07F;
            float var21 = this.Cls_723.id_0412(Cls_325.id_0414) * 0.055F;
            float var22 = this.Cls_723.id_0415(Cls_325.id_0413, var6);
            float var23 = this.Cls_723.id_0415(Cls_325.id_0414, var6);
            float var24 = this.id_0416(this.id_0390 - var1.id_0036(), 20.0F, 54.0F, 42.0F, var19, var20, var22, var6, var5);
            float var25 = this.id_0416(this.id_0391 - var1.id_0029(), 14.0F, 42.0F, 28.0F, var19, var21, var23, var6, var5);
            if (!var6) {
                var25 += this.Cls_723.Cls_461(var24);
            }

            float var26 = var1.id_0036() + var24;
            float var27 = class_3532.method_15363(var1.id_0029() + var25, -90.0F, 90.0F);
            return new Cls_772(var26, var27);
        } else {
            return var1 != null ? var1 : var2;
        }
    }

    private float id_0408(float var1, double var2, boolean var4, boolean var5) {
        if (!(var2 < 0.1599999964237213) && (var4 || var5)) {
            float var6 = 1.0F - class_3532.method_15363(var1 / 14.0F, 0.0F, 1.0F);
            return var6 * var6 * (var4 ? 0.35F : 0.65F);
        } else {
            return 0.0F;
        }
    }

    private static CallSite w9bbf91u7dnu(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ pf1f8u0 ^ var1.hashCode() ^ var5 + hsldfy07ly + var8 * -2018140133) + pf1f8u0) ^ hsldfy07ly
                );
            }

            String[] var9 = cqhj5nd8u(new String(var7));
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

    @Override
    public float id_0417() {
        int var1 = id_0396.id_0397(-1183695021);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 7);
        int var2 = var1 ^ -1405916744;
        if ((var2 ^ var1) != -1405916744) {
            int var10000 = Integer.rotateRight(356603627 ^ var1, 5) + -1756944976;
        }

        return Float.intBitsToFloat(74517463 + 1022293033);
    }

    @Override
    public float id_0418() {
        int var1 = -2140518580;
        var1 = Integer.rotateLeft(var1 * -1703105515, 11) ^ -1290632137;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 2003495399;
        if ((var2 ^ var1) != 2003495399) {
            int var10000 = (-150950229 ^ var1) - 1888708745;
        }

        return Float.intBitsToFloat(-97112391 ^ -1148834119);
    }

    private void id_0410(class_1309 var1, float var2, float var3, float var4) {
        try {
            int var7 = 1062342896;
            var7 = Integer.rotateLeft(var7 * 1352058033, 3) ^ -872325444;
            var7 = Integer.rotateLeft(System.identityHashCode(this) ^ var7, 17);
            var7 = Float.floatToIntBits(var3) ^ var7;
            int var8 = var7 ^ -20831843;
            if ((var8 ^ var7) != -20831843) {
                int var10000 = (-1047514771 ^ var7) + 1137326928;
            }

            if ((931 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var9) {
            throw null;
        }

        if (!id_0419()) {
            Cls_834.id_0022();
        }

        if (var4 <= id_0420(-881642348 + 1806995736)) {
            this.id_0390 = var2;
            this.id_0391 = var3;
        } else {
            float var5 = var2 + this.id_0386 * var4;
            float var6 = class_3532.method_15363(
                var3 + this.id_0387 * var4,
                Float.intBitsToFloat(Integer.reverse(-386824738) ^ -1189769449),
                Float.intBitsToFloat(Integer.reverse(1746653569) ^ -1019226090)
            );
            if (id_0421(this, var1, var5, var6)) {
                this.id_0390 = var5;
                this.id_0391 = var6;
            } else {
                this.id_0386 = this.id_0386 * Float.intBitsToFloat(-714861808 - -1771826416);
                this.id_0387 = this.id_0387 * Float.intBitsToFloat(-772867430 ^ -286328166);
                var5 = var2 + this.id_0386 * var4;
                var6 = class_3532.method_15363(
                    var3 + this.id_0387 * var4, Float.intBitsToFloat(1985131607 + 1281444777), id_0422(Integer.rotateLeft(994490426 ^ 995497274, 10))
                );
                if (this.id_0423(var1, var5, var6)) {
                    this.id_0390 = var5;
                    this.id_0391 = var6;
                } else {
                    this.id_0386 = 0.0F;
                    this.id_0387 = 0.0F;
                    this.id_0388 = 0.0F;
                    this.id_0389 = 0.0F;
                    this.id_0390 = var2;
                    this.id_0391 = var3;
                }
            }
        }
    }

    private static CallSite id_0424(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -571919080;
            var15 = Integer.rotateLeft(var15 * 1061354153, 23) ^ 1127938493;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 23);
            int var16 = var15 ^ 1477509513;
            if ((var16 ^ var15) != 1477509513) {
                int var10000 = (-2047331183 ^ var15) + -552055246;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ Cls_071 ^ var1.hashCode()) + var5 + id_0394 + var8 ^ Cls_071, 25) + id_0394);
            }

            String[] var9 = id_0425(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private float id_0405(Cls_772 var1, Cls_772 var2, double var3, boolean var5) {
        if (var5) {
            this.id_0385 = var2.id_0036();
            this.id_0384 = true;
            return this.id_0385;
        } else if (var3 >= 0.1599999964237213) {
            this.id_0385 = var2.id_0036();
            this.id_0384 = true;
            return this.id_0385;
        } else {
            return this.id_0384 ? this.id_0385 : var1.id_0036();
        }
    }

    private float Cls_174() {
        int var1 = 1155473074;
        var1 = Integer.rotateLeft(var1 * 162962799, 4) ^ 393292676;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 10);
        int var2 = var1 ^ 1620626624;
        if ((var2 ^ var1) != 1620626624) {
            int var10000 = (608686706 ^ var1) + -1047885639;
        }

        return (float)(this.id_0382.nextDouble() * id_0395(-2292542642904338921L ^ -6904228661331726825L) - 1.0);
    }

    private float id_0416(float var1, float var2, float var3, float var4, float var5, float var6, float var7, boolean var8, boolean var9) {
        float var10 = Math.abs(var1);
        if (var10 <= 1.0E-5F) {
            return 0.0F;
        }

        float var11 = class_3532.method_15363(var10 / var4, 0.0F, 1.0F);
        float var12 = var11 * var11 * (3.0F - 2.0F * var11);
        float var13 = Math.min(var10, var2 + (var3 - var2) * var12);
        float var14;
        if (!var8 && var9) {
            float var15 = 0.78F + (float)this.id_0382.nextDouble() * 0.22000003F;
            var14 = class_3532.method_15363(var15 * var5 * var7 + var6, 0.65F, 1.08F);
        } else {
            var14 = class_3532.method_15363(var7 + var6 * 0.18F, 0.92F, 1.15F);
        }

        float var17;
        if (!var8 && var9) {
            var17 = Math.min(var10, Math.min(var3, var13 * var14));
        } else {
            float var16 = Math.max(var13 * var14, var10 * 0.93F);
            var17 = Math.min(var10, Math.min(var3, var16));
        }

        return Math.copySign(var17, var1);
    }

    private void id_0409(float var1) {
        if (var1 <= 1.0E-5F) {
            this.id_0386 *= 0.5F;
            this.id_0387 *= 0.5F;
            this.id_0388 = 0.0F;
            this.id_0389 = 0.0F;
        } else {
            float var2 = this.Cls_174() * (0.22F + var1 * 0.22F);
            float var3 = this.Cls_174() * (0.15F + var1 * 0.15F);
            this.id_0388 = class_3532.method_15363(this.id_0388 * 0.68F + var2, -0.65F, 0.65F);
            this.id_0389 = class_3532.method_15363(this.id_0389 * 0.68F + var3, -0.45F, 0.45F);
            this.id_0386 = class_3532.method_15363(this.id_0386 + this.id_0388, -4.1F, 4.1F);
            this.id_0387 = class_3532.method_15363(this.id_0387 + this.id_0389, -2.85F, 2.85F);
        }
    }

    private static float id_0422(int var0) {
        int var1 = -2107382862;
        var1 = Integer.rotateLeft(var1 * 461302609, 15) ^ 1599967179;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 1769149405;
        if ((var2 ^ var1) != 1769149405) {
            int var10000 = (-351211409 ^ var1) + -918454784;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_0420(int var0) {
        int var1 = -1226142979;
        var1 = Integer.rotateLeft(var1 * -141866747, 26) ^ -1490687907;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 334144538;
        if ((var2 ^ var1) != 334144538) {
            int var10000 = (-1526714649 ^ var1) + -1713463946;
        }

        return Float.intBitsToFloat(var0);
    }

    private static void id_0402(Cls_638 var0) {
        int var1 = id_0396.id_0397(60137076);
        int var2 = var1 ^ -785760382;
        if ((var2 ^ var1) != -785760382) {
            int var10000 = (Integer.rotateRight(-759193098 ^ var1, 13) - -1986905083) * -759193097;
        }

        var0.id_0426();
    }

    private static boolean id_0419() {
        int var0 = id_0396.id_0397(1598298011);
        int var1 = var0 ^ 917333106;
        if ((var1 ^ var0) != 917333106) {
            int var10000 = Integer.rotateLeft(1776907241 ^ var0, 16) + -677205902;
            var10000 = (int)(-6099037367072134321L ^ var0 ^ 5104974326083943270L);
        }

        return Cls_834.id_0021();
    }

    private static boolean id_0421(Cls_010 var0, class_1309 var1, float var2, float var3) {
        int var4 = 871451350;
        var4 = Integer.rotateLeft(var4 * 1651982051, 11) ^ 1910997955;
        var4 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var4;
        var4 = Integer.rotateRight(Float.floatToIntBits(var2) ^ var4, 11);
        int var5 = var4 ^ -1984891249;
        if ((var5 ^ var4) != -1984891249) {
            int var10000 = (-1170097063 ^ var4) + -1301024037;
        }

        return var0.id_0423(var1, var2, var3);
    }

    private static String[] id_0425(String var0) {
        int var5 = -216132922;
        var5 = Integer.rotateLeft(var5 * 764180419, 14) ^ 2034311935;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ 972111343;
        if ((var6 ^ var5) != 972111343) {
            int var10000 = (-890294487 ^ var5) - -852522848;
        }

        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String[] cqhj5nd8u(String var0) {
        return var0.split("\b\u0019", -1);
    }

    private static void id_0398(Cls_010 var0) {
        int var1 = id_0396.id_0397(1618084963);
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 2);
        int var2 = var1 ^ 239806241;
        if ((var2 ^ var1) != 239806241) {
            int var10000 = Integer.rotateRight(1849238338 ^ var1, 16) + 1565058105;
        }

        var0.id_0401();
    }

    private boolean id_0423(class_1309 var1, float var2, float var3) {
        class_238 var4 = var1.method_5829();
        double var5 = Math.min(0.0125, Math.max(0.0, var4.method_17939() * 0.25));
        double var7 = Math.min(0.0125, Math.max(0.0, var4.method_17940() * 0.25));
        double var9 = Math.min(0.0125, Math.max(0.0, var4.method_17941() * 0.25));
        class_238 var11 = new class_238(
            var4.field_1323 + var5, var4.field_1322 + var7, var4.field_1321 + var9, var4.field_1320 - var5, var4.field_1325 - var7, var4.field_1324 - var9
        );
        class_243 var12 = mc.field_1724.method_33571();
        if (var11.method_1006(var12)) {
            return true;
        }

        float var13 = var3 * 0.017453292F;
        float var14 = -var2 * 0.017453292F;
        float var15 = class_3532.method_15362(var13);
        class_243 var16 = new class_243(class_3532.method_15374(var14) * var15, -class_3532.method_15374(var13), class_3532.method_15362(var14) * var15);
        double var17 = var12.method_1022(var11.method_1005()) + Math.max(var11.method_17939(), Math.max(var11.method_17940(), var11.method_17941())) + 1.0;
        return var11.method_992(var12, var12.method_1019(var16.method_1021(var17))).isPresent();
    }
}
