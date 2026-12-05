package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_009 implements Cls_595 {
    private static final int id_0280 = 1910615814;
    private static final int id_0281 = -1842176523;
    private static final int lgwsqosq3jay = 1936133875;
    private static final int aoougumv962u = -1464251223;



    public static float id_0282() {
        int var2 = id_0283.id_0284(1750568564);
        int var3 = var2 ^ 395791124;
        if ((var3 ^ var2) != 395791124) {
            int var10000 = Integer.rotateLeft(2143339872 ^ var2, 18) + 2092271067;
        }

        float var0 = id_0285((Double)mc.field_1690.method_42495().method_41753()) * Float.intBitsToFloat(-581790296 - -1640432626)
            + id_0286(Integer.rotateLeft(-2037898059 ^ 1648683110, 28));
        float var1 = var0 * var0 * var0 * Float.intBitsToFloat(-1736502032 ^ -645982992);
        return var1 * Float.intBitsToFloat(-1514468222 ^ -1683843816);
    }

    private static CallSite vihzpojp(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ lgwsqosq3jay ^ var1.hashCode()) + var5 + aoougumv962u + var8 ^ lgwsqosq3jay, 8) + aoougumv962u
                );
            }

            String[] var9 = xlt9jh9hki(new String(var7));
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

    public static boolean id_0287(double var0, double var2, double var4, double var6, double var8, double var10, double var12) {
        int var24 = -654667952;
        var24 = Integer.rotateLeft(var24 * -289082569, 5) ^ 1664144084;
        var24 = Integer.rotateRight((int)Double.doubleToLongBits(var0) ^ var24, 16);
        var24 = Integer.rotateLeft((int)Double.doubleToLongBits(var2) ^ var24, 8);
        int var25 = var24 ^ 278765219;
        if ((var25 ^ var24) != 278765219) {
            int var10000 = (-932769293 ^ var24) - -1685306021;
        }

        if (var0 < var4 || var2 < var6 || var0 > var4 + var8 || var2 > var6 + var10) {
            return false;
        }

        if (var12 <= 0.0) {
            return true;
        }

        double var14 = id_0288(var4 + var12, Math.min(var0, var4 + var8 - var12));
        double var16 = Math.max(var6 + var12, Math.min(var2, var6 + var10 - var12));
        double var18 = var0 - var14;
        double var20 = var2 - var16;
        double var22 = var18 * var18 + var20 * var20;
        return var22 <= var12 * var12;
    }

    public static boolean id_0126(float var0, float var1, float var2, float var3, float var4, float var5, float var6) {
        int var12 = 574874380;
        var12 = Integer.rotateLeft(var12 * 1724687171, 25) ^ -838920495;
        var12 = Float.floatToIntBits(var0) ^ var12;
        var12 = Float.floatToIntBits(var1) ^ var12;
        int var13 = var12 ^ 736624713;
        if ((var13 ^ var12) != 736624713) {
            int var10000 = (162259781 ^ var12) - 1915285470;
        }

        if (var0 < var2 || var1 < var3 || var0 > var2 + var4 || var1 > var3 + var5) {
            return false;
        }

        if (var6 <= 0.0F) {
            return true;
        }

        float var7 = Math.max(var2 + var6, Math.min(var0, var2 + var4 - var6));
        float var8 = Math.max(var3 + var6, Math.min(var1, var3 + var5 - var6));
        float var9 = var0 - var7;
        float var10 = var1 - var8;
        float var11 = var9 * var9 + var10 * var10;
        return var11 <= var6 * var6;
    }

    public static boolean id_0289(double var0, double var2, double var4, double var6, double var8, double var10) {
        int var12 = 313026728;
        var12 = Integer.rotateLeft(var12 * -336382095, 27) ^ 2047999291;
        var12 = Integer.rotateRight((int)Double.doubleToLongBits(var10) ^ var12, 14);
        int var13 = var12 ^ 205715713;
        if ((var13 ^ var12) != 205715713) {
            int var10000 = (518689193 ^ var12) + -552729157;
        }

        return var0 >= var4 && var2 >= var6 && var0 <= var4 + var8 && var2 <= var6 + var10;
    }

    public static boolean id_0290(float var0, float var1, float var2, float var3, float var4, float var5) {
        int var6 = -897571694;
        var6 = Integer.rotateLeft(var6 * -37701711, 9) ^ 1824257423;
        var6 = Integer.rotateRight(Float.floatToIntBits(var0) ^ var6, 13);
        var6 = Integer.rotateRight(Float.floatToIntBits(var3) ^ var6, 26);
        int var7 = var6 ^ -827443275;
        if ((var7 ^ var6) != -827443275) {
            int var10000 = (70128423 ^ var6) + 931527213;
        }

        return var0 >= var2 && var1 >= var3 && var0 <= var2 + var4 && var1 <= var3 + var5;
    }

    private static CallSite id_0291(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1518678364;
            var15 = Integer.rotateLeft(var15 * 721299169, 15) ^ 2044151277;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 23);
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 5);
            int var16 = var15 ^ -797345406;
            if ((var16 ^ var15) != -797345406) {
                int var10000 = (1963177766 ^ var15) - -385013023;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_0280 ^ var1.hashCode()) + var5 + id_0281 + var8 ^ id_0280, 23) + id_0281);
            }

            String[] var9 = id_0292(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static String[] id_0292(String var0) {
        int var1 = 1520781252;
        var1 = Integer.rotateLeft(var1 * -1428447383, 26) ^ -228997675;
        int var2 = var1 ^ 1763550872;
        if ((var2 ^ var1) != 1763550872) {
            int var10000 = (867754332 ^ var1) + 153188604;
        }

        return var0.split("\u0006\u000f", -1);
    }

    private static double id_0288(double var0, double var2) {
        int var4 = 1387493979;
        var4 = Integer.rotateLeft(var4 * -1171013953, 7) ^ 1236322188;
        var4 = Integer.rotateRight((int)Double.doubleToLongBits(var0) ^ var4, 29);
        var4 = (int)Double.doubleToLongBits(var2) ^ var4;
        int var5 = var4 ^ 110227972;
        if ((var5 ^ var4) != 110227972) {
            int var10000 = (1411549279 ^ var4) + -336458315;
        }

        return Math.max(var0, var2);
    }

    private static float id_0285(Double var0) {
        int var1 = -1958246263;
        var1 = Integer.rotateLeft(var1 * -187966081, 16) ^ 822448764;
        int var2 = var1 ^ 694962745;
        if ((var2 ^ var1) != 694962745) {
            int var10000 = (-1574190416 ^ var1) + -1599068175;
        }

        return var0.floatValue();
    }

    private static float id_0286(int var0) {
        int var1 = -1301621131;
        var1 = Integer.rotateLeft(var1 * 325874017, 6) ^ -1308145267;
        int var2 = var1 ^ -1884745047;
        if ((var2 ^ var1) != -1884745047) {
            int var10000 = (1036240092 ^ var1) + -232055510;
        }

        return Float.intBitsToFloat(var0);
    }

    private static String[] xlt9jh9hki(String var0) {
        return var0.split("\u0005\u0011", -1);
    }
}
