package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.SplittableRandom;
import net.minecraft.class_1309;
import net.minecraft.class_3532;

public final class Cls_398 implements Cls_288 {
    private static final float id_0473 = 120.0F;
    private static final float id_5096 = 85.0F;
    private static final float id_6958 = 60.0F;
    private static final float id_6959 = 40.0F;
    private static final float id_6960 = 45.0F;
    private static final float id_6961 = 35.0F;
    private static final float id_5741 = 0.85F;
    private static final float id_6962 = 1.0E-5F;
    private final SplittableRandom id_5146 = new SplittableRandom();
    private final Cls_638 id_6963 = new Cls_638(Cls_440.id_6964);
    private final Cls_770 id_2875 = new Cls_770();
    private boolean id_6965;
    private float id_6966;
    private float id_6967;
    private float id_6968;
    private float id_3469;
    private static final int id_6969 = 1623117664;
    private static final int id_6970 = -219634771;
    private static final int f8q3gzovhugd = -718340526;
    private static final int iwie8ctung = -1579448625;



    private static float id_3465(float var0, float var1, float var2) {
        int var3 = 2051312956;
        var3 = Integer.rotateLeft(var3 * -893359641, 24) ^ 1406962750;
        var3 = Float.floatToIntBits(var0) ^ var3;
        var3 = Float.floatToIntBits(var1) ^ var3;
        int var4 = var3 ^ 1109501722;
        if ((var4 ^ var3) != 1109501722) {
            int var10000 = (946154022 ^ var3) + 440005965;
        }

        return class_3532.method_15363(var0, var1, var2);
    }

    @Override
    public void Cls_787(class_1309 var1) {
        int var2 = id_6971.id_6972(411505993);
        var2 = Integer.rotateRight(System.identityHashCode(this) ^ var2, 22);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -2143804256;
        if ((var3 ^ var2) != -2143804256) {
            int var10000 = Integer.rotateLeft(-1732300311 ^ var2, 6) + -2088457614;
            var10000 = (int)(6489018371660901199L ^ var2 ^ -4406628086922536502L);
        }

        id_6973(this);
    }

    @Override
    public void id_0401() {
        int var1 = -832732933;
        var1 = Integer.rotateLeft(var1 * -947564505, 26) ^ -1703352250;
        int var2 = var1 ^ 2066649171;
        if ((var2 ^ var1) != 2066649171) {
            int var10000 = (-1250750296 ^ var1) - 570034173;
        }

        this.id_6965 = false;
        this.id_6966 = 0.0F;
        this.id_6967 = 0.0F;
        this.id_6968 = 0.0F;
        this.id_3469 = 0.0F;
        this.id_6963.id_0426();
        Cls_785(this.id_2875);
    }

    @Override
    public Cls_772 Cls_830(Cls_772 var1, Cls_772 var2, class_1309 var3, boolean var4, boolean var5) {
        if (var1 != null && var2 != null) {
            this.Cls_270(var2);
            boolean var6 = !var5 || !var4;
            this.id_6963.id_0404();
            float var7 = var6 ? 0.5F : 0.22F;
            float var8 = id_0406.id_0407(var1.id_0036(), var2.id_0036() + this.id_6968 * var7);
            float var9 = class_3532.method_15363(var2.id_0029() + this.id_3469 * var7, -90.0F, 90.0F);
            float var10 = var8 - var1.id_0036();
            float var11 = var9 - var1.id_0029();
            float var12 = (float)Math.hypot(var10, var11);
            float var13 = this.id_6963.id_0411(var12, var4);
            float var14 = this.id_6963.id_0412(Cls_325.id_0413) * 0.04F;
            float var15 = this.id_6963.id_0412(Cls_325.id_0414) * 0.03F;
            float var16 = this.id_6963.id_0415(Cls_325.id_0413, var4);
            float var17 = this.id_6963.id_0415(Cls_325.id_0414, var4);
            double var18 = var6 ? 1.02 : 1.03 + this.id_5146.nextDouble() * 0.08;
            double var20 = var6 ? 1.05 : 1.05 + this.id_5146.nextDouble() * 0.1;
            float var22 = var6 ? 120.0F : 85.0F;
            float var23 = var6 ? 60.0F : 40.0F;
            float var24 = this.Cls_321(var10, var22, 45.0F, var18, var14, var16, var13, var4, var5);
            float var25 = this.Cls_321(var11, var23, 35.0F, var20, var15, var17, var13, var4, var5);
            if (!var4 && !var5) {
                var25 += this.id_6963.Cls_461(var24);
            }

            return new Cls_772(var1.id_0036() + var24, class_3532.method_15363(var1.id_0029() + var25, -90.0F, 90.0F));
        } else {
            return var1 != null ? var1 : var2;
        }
    }

    public Cls_772 id_6974(Cls_772 var1, Cls_772 var2) {
        return this.id_2875.id_0400(var1, var2);
    }

    private float Cls_321(float var1, float var2, float var3, double var4, float var6, float var7, float var8, boolean var9, boolean var10) {
        int var18 = id_6971.id_6972(1733157739);
        var18 = System.identityHashCode(this) ^ var18;
        var18 = Float.floatToIntBits(var2) ^ var18;
        int var19 = var18 ^ 16681721;
        if ((var19 ^ var18) != 16681721) {
            int var10000 = (Integer.rotateRight(1739811218 ^ var18, 15) + -1827182615) * 1739811219;
        }

        if (Float.isFinite(var1) && !(Math.abs(var1) <= Float.intBitsToFloat(-2004337653 + -1365276255))) {
            float var11 = Math.abs(var1);
            float var12 = class_3532.method_15363(var11 / var3, 0.0F, 1.0F);
            float var13 = (float)Math.pow(var12, var4);
            float var14;
            if (!var10) {
                var14 = class_3532.method_15363(
                    var7 + var6 * Float.intBitsToFloat(865239974 + 177296228) + Float.intBitsToFloat(-1476736632 ^ -1720006264),
                    Float.intBitsToFloat(-320752157 ^ -747800274),
                    Cls_143(Integer.reverse(782667319) ^ -741802770)
                );
            } else if (var9) {
                var14 = id_3465(
                    var7 + var6 * Float.intBitsToFloat(1783989333 - 747157384) + Float.intBitsToFloat(-286229352 - -1327423377),
                    Float.intBitsToFloat(871036826 + 194987479),
                    Float.intBitsToFloat(-474013809 ^ -602093435)
                );
            } else {
                float var15 = Float.intBitsToFloat(Integer.reverse(-208687809) ^ -1007916971)
                    + (float)this.id_5146.nextDouble() * id_6975(Integer.rotateLeft(-229377583 ^ 866333981, 5));
                var14 = class_3532.method_15363(
                    var15 * var7 * var8 + var6, Float.intBitsToFloat(153066027 - -910609467), Float.intBitsToFloat(-107572199 ^ -969501671)
                );
            }

            float var20 = !var10
                ? Math.max(var13, Float.intBitsToFloat(188306615 - -874026702))
                : (var9 ? Math.max(var13, Float.intBitsToFloat(id_6976(-918175492) ^ 3928959)) : Math.max(var13, Float.intBitsToFloat(369974896 + 688667434)));
            float var16 = var2 * var20 * var14;
            float var17 = Math.min(var11, Math.min(var2, var16));
            return Math.copySign(var17, var1);
        } else {
            return 0.0F;
        }
    }

    private static CallSite ifqndeyf297c(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ f8q3gzovhugd ^ var1.hashCode()) + var5 + iwie8ctung + var8 ^ f8q3gzovhugd, 18) + iwie8ctung
                );
            }

            String[] var9 = ds0uzc6hsl0k30(new String(var7));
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

    private static String[] ds0uzc6hsl0k30(String var0) {
        return var0.split("\b\u0018", -1);
    }

    @Override
    public float id_0417() {
        int var1 = -548225570;
        var1 = Integer.rotateLeft(var1 * 993781817, 16) ^ 946068940;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 7);
        int var2 = var1 ^ 1793222087;
        if ((var2 ^ var1) != 1793222087) {
            int var10000 = (-1246701543 ^ var1) - -1773354151;
        }

        return Float.intBitsToFloat(1470974736 - 360270608);
    }

    @Override
    public float id_0418() {
        int var1 = -639567586;
        var1 = Integer.rotateLeft(var1 * 729521143, 3) ^ 1907257192;
        int var2 = var1 ^ -726944472;
        if ((var2 ^ var1) != -726944472) {
            int var10000 = (223038518 ^ var1) + -1048198347;
        }

        return Float.intBitsToFloat(-594929833 - -1714022569);
    }

    private void Cls_270(Cls_772 var1) {
        if (!this.id_6965) {
            this.id_6966 = var1.id_0036();
            this.id_6967 = var1.id_0029();
            this.id_6968 = 0.0F;
            this.id_3469 = 0.0F;
            this.id_6965 = true;
        } else {
            float var2 = class_3532.method_15363(id_0406.id_1475(this.id_6966, var1.id_0036()), -45.0F, 45.0F);
            float var3 = class_3532.method_15363(var1.id_0029() - this.id_6967, -25.0F, 25.0F);
            this.id_6968 = class_3532.method_16439(0.55F, this.id_6968, var2);
            this.id_3469 = class_3532.method_16439(0.55F, this.id_3469, var3);
            this.id_6966 = var1.id_0036();
            this.id_6967 = var1.id_0029();
        }
    }

    private static CallSite id_6977(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -663797158;
            var15 = Integer.rotateLeft(var15 * 1176336123, 11) ^ 645830684;
            var15 = Integer.rotateRight((var6 != null ? System.identityHashCode(var6) : 0) ^ var15, 26);
            int var16 = var15 ^ -2131272861;
            if ((var16 ^ var15) != -2131272861) {
                int var10000 = (1486362937 ^ var15) - -711521756;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_6969 ^ var1.hashCode() ^ var5 + id_6970 ^ var8 * -2102630443 ^ id_6969, 3) ^ id_6970);
            }

            String[] var9 = id_6978(new String(var7));
            int var10 = Integer.parseInt(var9[1]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[4], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[4], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static void Cls_785(Cls_770 var0) {
        int var1 = -1202616190;
        var1 = Integer.rotateLeft(var1 * 735690287, 3) ^ -677583072;
        int var2 = var1 ^ -1722674000;
        if ((var2 ^ var1) != -1722674000) {
            int var10000 = (553884722 ^ var1) - 835382127;
        }

        var0.id_0403();
    }

    private static String[] id_6978(String var0) {
        int var5 = 1609272979;
        var5 = Integer.rotateLeft(var5 * 1116942645, 10) ^ 1230018334;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ 55763846;
        if ((var6 ^ var5) != 55763846) {
            int var10000 = (1555655957 ^ var5) + -234766919;
        }

        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static float Cls_143(int var0) {
        int var1 = -1618283932;
        var1 = Integer.rotateLeft(var1 * 242010055, 25) ^ -173659807;
        var1 = var0 ^ var1;
        int var2 = var1 ^ -696002232;
        if ((var2 ^ var1) != -696002232) {
            int var10000 = (1225337644 ^ var1) - 1302557587;
        }

        return Float.intBitsToFloat(var0);
    }

    private static float id_6975(int var0) {
        int var1 = -504523431;
        var1 = Integer.rotateLeft(var1 * 1360933233, 25) ^ -1096619275;
        var1 = var0 ^ var1;
        int var2 = var1 ^ 674025174;
        if ((var2 ^ var1) != 674025174) {
            int var10000 = (-910074993 ^ var1) - -822030963;
        }

        return Float.intBitsToFloat(var0);
    }

    private static int id_6976(int var0) {
        int var1 = 1791202878;
        var1 = Integer.rotateLeft(var1 * -362231761, 15) ^ -1379770682;
        int var2 = var1 ^ -1257339785;
        if ((var2 ^ var1) != -1257339785) {
            int var10000 = (-540208567 ^ var1) - 738328407;
        }

        return Integer.reverse(var0);
    }

    private static void id_6973(Cls_398 var0) {
        int var1 = -143405966;
        var1 = Integer.rotateLeft(var1 * -1095152613, 22) ^ 1273737512;
        int var2 = var1 ^ 609889748;
        if ((var2 ^ var1) != 609889748) {
            int var10000 = (-752229978 ^ var1) - -342225436;
        }

        var0.id_0401();
    }
}
