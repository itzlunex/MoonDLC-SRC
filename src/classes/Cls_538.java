package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_538 extends Cls_395 {
    private final float id_8710;
    private final float id_8711;
    private final int id_0167;
    private static final int wlg5rt6hspco = -1637978660;
    private static final int x3fyh65g8g = -221006693;

    public Cls_538(float var1, float var2, int var3) {
        this.id_8710 = var1;
        this.id_8711 = var2;
        this.id_0167 = var3;
    }



    public int id_8712() {
        int var1 = -584450634;
        var1 = Integer.rotateLeft(var1 * -576158967, 12) ^ 1183373178;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 4);
        int var2 = var1 ^ 89122760;
        if ((var2 ^ var1) != 89122760) {
            int var10000 = (-664397186 ^ var1) - -1951827510;
        }

        return this.id_0167;
    }

    public float id_8332() {
        int var1 = 1000474749;
        var1 = Integer.rotateLeft(var1 * 2098641691, 24) ^ -1526733776;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 29);
        int var2 = var1 ^ 477203739;
        if ((var2 ^ var1) != 477203739) {
            int var10000 = (668173670 ^ var1) - -2087293408;
        }

        return this.id_8711;
    }

    private static String[] ow59vxcpwun6(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite v8a1orzd9u4(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ wlg5rt6hspco ^ var1.hashCode() ^ var5 + x3fyh65g8g ^ var8 * 1586059561 ^ wlg5rt6hspco, 25)
                        ^ x3fyh65g8g
                );
            }

            String[] var9 = ow59vxcpwun6(new String(var7));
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

    public float Cls_803() {
        int var1 = -1159450456;
        var1 = Integer.rotateLeft(var1 * 1040333217, 18) ^ -1387428097;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 11);
        int var2 = var1 ^ 557584555;
        if ((var2 ^ var1) != 557584555) {
            int var10000 = (-1680334845 ^ var1) - 1055910974;
        }

        return this.id_8710;
    }
}
