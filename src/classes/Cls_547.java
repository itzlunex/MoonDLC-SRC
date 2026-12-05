package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Arrays;
import java.util.List;

public class Cls_547 implements Cls_677 {
    public final String[] id_8800;
    public final String id_8801;
    private static final int id_1893 = 1567637097;
    private static final int Cls_757 = 255492365;
    private static final int svgxmdsg6 = -1178378061;
    private static final int eyf2u4cr2ijdh = -1116948668;

    public Cls_547(Cls_142 var1, String[] var2, String var3) {
        this.id_8800 = var2;
        this.id_8801 = var3;
    }



    @Override
    public Cls_714 validate(String var1) {
        int var6 = id_7587.id_8802(-1098931630);
        var6 = Integer.rotateRight(System.identityHashCode(this) ^ var6, 18);
        int var7 = var6 ^ -1889421090;
        if ((var7 ^ var6) != -1889421090) {
            int var10000 = Integer.rotateLeft(824056460 ^ var6, 9) - -150809041;
        }

        for (String var5 : this.id_8800) {
            if (var5.equalsIgnoreCase(var1)) {
                return Cls_714.Cls_521(var1);
            }
        }

        return Cls_714.id_0857("Expected one of: " + this.id_8801);
    }

    @Override
    public List suggestions(String var1) {
        int var2 = 744097910;
        var2 = Integer.rotateLeft(var2 * 436117353, 7) ^ 966301041;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 985424738;
        if ((var3 ^ var2) != 985424738) {
            int var10000 = (384199444 ^ var2) - 155829561;
        }

        return Arrays.stream(this.id_8800).filter(s -> Cls_547.id_8803(var1, s)).toList();
    }

    private static CallSite id_7660(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -725493513;
            var15 = Integer.rotateLeft(var15 * -324389511, 6) ^ -935030027;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ -1051474869;
            if ((var16 ^ var15) != -1051474869) {
                int var10000 = (361897148 ^ var15) - -1936069762;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_1893 ^ var1.hashCode() ^ var5 + Cls_757 ^ var8 * -870764363 ^ id_1893, 11) ^ Cls_757);
            }

            String[] var9 = id_8804(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static String[] id_8804(String var0) {
        int var5 = 1489181955;
        var5 = Integer.rotateLeft(var5 * -1834563809, 16) ^ -2013089275;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ 418672024;
        if ((var6 ^ var5) != 418672024) {
            int var10000 = (1077375131 ^ var5) - -182618114;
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

    private static boolean id_8803(String var0, String var1) {
        int var2 = -1234045367;
        var2 = Integer.rotateLeft(var2 * 1978339475, 26) ^ -173065266;
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 6);
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ -113468445;
        if ((var3 ^ var2) != -113468445) {
            int var10000 = (1330474410 ^ var2) - 904437474;
        }

        return var1.toLowerCase().startsWith(var0.toLowerCase());
    }

    private static String[] s4v1ipqu(String var0) {
        return var0.split("\u0007\u000e", -1);
    }

    private static CallSite dtkkwmsehoe(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ svgxmdsg6 ^ var1.hashCode()) + var5 + eyf2u4cr2ijdh + var8 ^ svgxmdsg6, 26) + eyf2u4cr2ijdh
                );
            }

            String[] var9 = s4v1ipqu(new String(var7));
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
