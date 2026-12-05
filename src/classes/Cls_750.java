package us.m0vy.moondlc.m0vyguard;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public enum Cls_750 {
    id_4796("Combat", "0"),
    id_8500("Movement", "1"),
    id_8501("Player", "2"),
    id_2421("Render", "3"),
    id_8499("Misc", "4"),
    id_10831("Themes", "G"),
    id_10207("Configs", "5"),
    id_7914("Friends", "2");

    private final String id_10832;
    private final String id_2138;
    private static final Cls_750[] id_10833 = $values$();
    private static final int id_10834 = 2007735710;
    private static final int id_2308 = -1582249573;
    private static final int uuuagz1z0x = -692628208;
    private static final int gaict3yp84 = 1410977395;

    public String getName() {
        int var1 = -1939012969;
        var1 = Integer.rotateLeft(var1 * 1663443041, 17) ^ 1024804203;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 9);
        int var2 = var1 ^ 2077554349;
        if ((var2 ^ var1) != 2077554349) {
            int var10000 = (-138808262 ^ var1) + -634530477;
        }

        return this.id_10832;
    }

    Cls_750(String var3, String var4) {
        this.id_10832 = var3;
        this.id_2138 = var4;
    }

    private static Cls_750[] $values() {
        int var0 = id_3233.id_10713(1255291075);
        int var1 = var0 ^ 1253480904;
        if ((var1 ^ var0) != 1253480904) {
            int var10000 = Integer.rotateRight(6594827 ^ var0, 3) + 277684112;
        }

        Cls_750[] var2 = new Cls_750[Integer.rotateLeft(-665882711 ^ -632328279, 10)];
        var2[0] = id_4796;
        var2[1] = id_8500;
        var2[2] = id_8501;
        var2[3] = id_2421;
        var2[4] = id_8499;
        var2[5] = id_10831;
        var2[1996313984 - 1996313978] = id_10207;
        var2[Integer.rotateLeft(262814175 ^ 261241311, 13)] = id_7914;
        return var2;
    }

    private static CallSite gk22u8x2rj7sc(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ uuuagz1z0x ^ var1.hashCode() ^ var5 + gaict3yp84 + var8 * -1418407685) + uuuagz1z0x) ^ gaict3yp84
                );
            }

            String[] var9 = hgw0gt9q(new String(var7));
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

    private static String[] gpbqwmmu8ledoz(String var0) {
        int var1 = id_3233.id_10713(-308835577);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1346055194;
        if ((var2 ^ var1) != 1346055194) {
            int var10000 = (Integer.rotateLeft(-1112758499 ^ var1, 10) - -62530626) * -1112758499;
            var10000 = (int)(9159768725830036303L ^ var1 ^ -1211324151303154707L);
        }

        return var0.split("\u0005\u0013", -1);
    }

    private static CallSite i2bfnzigv53fem(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -157051128;
            var15 = Integer.rotateLeft(var15 * -258404199, 11) ^ -1801382702;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ -1050812450;
            if ((var16 ^ var15) != -1050812450) {
                int var10000 = (939411670 ^ var15) + -474286955;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_10834 ^ var1.hashCode()) + var5 + id_2308 + var8 ^ id_10834, 24) + id_2308);
            }

            String[] var9 = gpbqwmmu8ledoz(new String(var7));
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

    private static String[] hgw0gt9q(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static Cls_750[] $values$() {
        int var0 = -300549313;
        var0 = Integer.rotateLeft(var0 * -1560749639, 28) ^ -1103100070;
        int var1 = var0 ^ 1043341133;
        if ((var1 ^ var0) != 1043341133) {
            int var10000 = (-802823054 ^ var0) + 205524365;
        }

        Cls_750[] var3 = new Cls_750[1197341934 ^ 1197341926];
        var3[0] = id_4796;
        var3[1] = id_8500;
        var3[2] = id_8501;
        var3[3] = id_2421;
        var3[4] = id_8499;
        var3[5] = id_10831;
        var3[1630744968 - 1630744962] = id_10207;
        var3[Integer.reverse(116580488) ^ 285691751] = id_7914;
        return var3;
    }

    public String getIcon() {
        int var1 = -1989815953;
        var1 = Integer.rotateLeft(var1 * -685556783, 28) ^ -1297825649;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 14);
        int var2 = var1 ^ 1388055048;
        if ((var2 ^ var1) != 1388055048) {
            int var10000 = (-606479513 ^ var1) + 389433898;
        }

        return this.id_2138;
    }
}
