package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;

public class Cls_545 implements Cls_677 {
    public final Cls_677 id_8175;
    public final Cls_142 id_0882;
    private static final int id_4998 = -1720145936;
    private static final int id_8051 = 915699204;
    private static final int awq3tq9xi = -14298028;
    private static final int qi2ul4fnm = -1985672481;

    public Cls_545(Cls_142 var1, Cls_677 var2) {
        this.id_0882 = var1;
        this.id_8175 = var2;
    }



    @Override
    public Cls_714 validate(String var1) {
        int var2 = 1466435121;
        var2 = Integer.rotateLeft(var2 * 591842957, 5) ^ -1075485297;
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 8);
        int var3 = var2 ^ 1824786929;
        if ((var3 ^ var2) != 1824786929) {
            int var10000 = (1001131968 ^ var2) + 1733962198;
        }

        return this.id_8175.validate(var1);
    }

    @Override
    public List suggestions(String var1) {
        int var3 = 27746663;
        var3 = Integer.rotateLeft(var3 * 1778596669, 27) ^ -1045379628;
        var3 = System.identityHashCode(this) ^ var3;
        var3 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var3, 4);
        int var4 = var3 ^ 1593534619;
        if ((var4 ^ var3) != 1593534619) {
            int var10000 = (1599867388 ^ var3) - 1145839904;
        }

        String var2 = var1.toLowerCase();
        return this.id_0882.id_2800.stream().filter(s -> Cls_545.id_8783(var2, s)).toList();
    }

    private static boolean id_8783(String var0, String var1) {
        int var2 = -2139751623;
        var2 = Integer.rotateLeft(var2 * -1964802299, 22) ^ 534872265;
        int var3 = var2 ^ 1843601361;
        if ((var3 ^ var2) != 1843601361) {
            int var10000 = (-308878104 ^ var2) + 2054336890;
        }

        return var1.toLowerCase().startsWith(var0);
    }

    private static String[] id_8784(String var0) {
        int var5 = id_2479.id_2797(-118856735);
        int var6 = var5 ^ -919137656;
        if ((var6 ^ var5) != -919137656) {
            int var10000 = Integer.rotateLeft(836596073 ^ var5, 9) + 237918962;
            var10000 = (int)(-905259447539668145L ^ var5 ^ 4888801543970114318L);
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

    private static CallSite id_8785(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1405008960;
            var15 = Integer.rotateLeft(var15 * -1419756123, 20) ^ -1069131610;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 21);
            var15 = Integer.rotateLeft((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 7);
            int var16 = var15 ^ -976477655;
            if ((var16 ^ var15) != -976477655) {
                int var10000 = (1770873321 ^ var15) + -1810479173;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_4998 ^ var1.hashCode() ^ var5 + id_8051 + var8 * -1015654201) + id_4998) ^ id_8051);
            }

            String[] var9 = id_8784(new String(var7));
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

    private static String[] y9ak6sm4y8(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite jahdtkmb59pk24(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ awq3tq9xi ^ var1.hashCode()) + var5 + qi2ul4fnm + var8 ^ awq3tq9xi, 20) + qi2ul4fnm
                );
            }

            String[] var9 = y9ak6sm4y8(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
