package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public abstract class Cls_776 implements Cls_195 {
    private float id_11183;
    private float id_10054;
    private static final int Cls_569 = -1639012958;
    private static final int id_6972 = -2040736552;
    private static final int f2zy0lnr63 = -1011753695;
    private static final int p96vx3cwsg = 1008873766;

    public Cls_776(float var1, float var2) {
        this.id_11183 = var1;
        this.id_10054 = var2;
    }

    public Cls_776() {
        this(Float.intBitsToFloat(-242605353 - 839525079), 0.0F);
    }



    public void id_3025(float var1) {
        int var2 = 1630239670;
        var2 = Integer.rotateLeft(var2 * -1548986059, 25) ^ 493576850;
        int var3 = var2 ^ 2024423142;
        if ((var3 ^ var2) != 2024423142) {
            int var10000 = (427902288 ^ var2) + 1569934411;
        }

        this.id_10054 = var1;
    }

    private static String[] Cls_159(String var0) {
        int var5 = 1797747507;
        var5 = Integer.rotateLeft(var5 * 1834850619, 10) ^ -1046326115;
        var5 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var5;
        int var6 = var5 ^ -974585062;
        if ((var6 ^ var5) != -974585062) {
            int var10000 = (-1362202583 ^ var5) - 1136663871;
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

    public float id_0905() {
        int var1 = -150906213;
        var1 = Integer.rotateLeft(var1 * -1419566709, 8) ^ 1632834382;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 14);
        int var2 = var1 ^ 1618363718;
        if ((var2 ^ var1) != 1618363718) {
            int var10000 = (-1753800739 ^ var1) + 867704201;
        }

        return this.id_11183;
    }

    public float id_0906() {
        int var1 = -529518104;
        var1 = Integer.rotateLeft(var1 * -44057105, 24) ^ 1413697112;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -2107412315;
        if ((var2 ^ var1) != -2107412315) {
            int var10000 = (1645429069 ^ var1) + -2055751052;
        }

        return this.id_10054;
    }

    private static String[] xplk3pt06(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public void id_11184(float var1) {
        int var2 = id_2529.id_11185(-615307129);
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Float.floatToIntBits(var1) ^ var2;
        int var3 = var2 ^ -1921970750;
        if ((var3 ^ var2) != -1921970750) {
            int var10000 = Integer.rotateLeft(1445078341 ^ var2, 13) - 1921000086;
            var10000 = (int)(-7741534411269280945L ^ var2 ^ -1477036529318066960L);
        }

        this.id_11183 = var1;
    }

    private static CallSite slnwzkl35e(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ f2zy0lnr63 ^ var1.hashCode() ^ var5 + p96vx3cwsg ^ var8 * 1087942529 ^ f2zy0lnr63, 19) ^ p96vx3cwsg
                );
            }

            String[] var9 = xplk3pt06(new String(var7));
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

    private static CallSite id_11186(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1068167455;
            var15 = Integer.rotateLeft(var15 * 1712391877, 12) ^ 642746641;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 6);
            int var16 = var15 ^ -2042881865;
            if ((var16 ^ var15) != -2042881865) {
                int var10000 = (1181292118 ^ var15) + -1876460182;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ Cls_569 ^ var1.hashCode() ^ var5 + id_6972 ^ var8 * 533891847 ^ Cls_569, 6) ^ id_6972);
            }

            String[] var9 = Cls_159(new String(var7));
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
}
