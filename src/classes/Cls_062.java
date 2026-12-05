package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_062 extends RuntimeException {
    private final String id_1305;
    private static final int id_1306 = -216525867;
    private static final int id_1108 = -292298089;
    private static final int id_0585 = 1717821851;
    private static final int id_1307 = -1516684862;
    private static final int eq1rhroi = 106781603;
    private static final int cldn2rtncuxi = 1832966567;

    public Cls_062(String var1) {
        super("%s is not".concat(" found!").formatted(var1));
        this.id_1305 = var1;
    }



    public String getModuleName() {
        int var1 = 1733566939;
        var1 = Integer.rotateLeft(var1 * 2097913377, 4) ^ -79616950;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 2053535635;
        if ((var2 ^ var1) != 2053535635) {
            int var10000 = (489838152 ^ var1) + -694245772;
        }

        return this.id_1305;
    }

    private static CallSite rs8m0sl947kb04(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ eq1rhroi ^ var1.hashCode() ^ var5 + cldn2rtncuxi ^ var8 * -1615102287 ^ eq1rhroi, 5) ^ cldn2rtncuxi
                );
            }

            String[] var9 = ku0q3o9k2i9(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] ku0q3o9k2i9(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String byczf51d9js8m(String var0, int var1, int var2, int var3) {
        int var6 = 1355341906;
        var6 = Integer.rotateLeft(var6 * 435432075, 16) ^ 1433088749;
        var6 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var6, 6);
        var6 = Integer.rotateLeft(var2 ^ var6, 26);
        int var7 = var6 ^ -101281644;
        if ((var7 ^ var6) != -101281644) {
            int var10000 = (-1455525690 ^ var6) + 1534539543;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1381656042 ^ var2 - var5) + id_1108, 10) ^ id_1306 + var5 * -1172062861);
        }

        return new String(var4);
    }

    private static CallSite paxwrv0i2(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1105171909;
            var15 = Integer.rotateLeft(var15 * -1118444177, 20) ^ 449277729;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            var15 = var4 ^ var15;
            int var16 = var15 ^ -1736827930;
            if ((var16 ^ var15) != -1736827930) {
                int var10000 = (-643461597 ^ var15) + -1663185070;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_0585 ^ var1.hashCode() ^ var5 + id_1307 + var8 * 1756606181) + id_0585) ^ id_1307);
            }

            String[] var9 = fvtvv96es1(new String(var7));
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

    private static String[] fvtvv96es1(String var0) {
        int var5 = 520012547;
        var5 = Integer.rotateLeft(var5 * -633193459, 10) ^ 1064476533;
        var5 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 15);
        int var6 = var5 ^ 77622788;
        if ((var6 ^ var5) != 77622788) {
            int var10000 = (442412295 ^ var5) + 537939541;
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
}
