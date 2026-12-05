package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_280 {
    private static Cls_280 INSTANCE = new Cls_280();
    private float id_5446 = 1.0F;
    private static final int yck722zv9 = -256097242;
    private static final int isgqjr0ea = -232037916;



    public float id_5447(float var1) {
        int var2 = Cls_226.BlockESPModule(1573023888);
        var2 = System.identityHashCode(this) ^ var2;
        var2 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var2, 23);
        int var3 = var2 ^ 1319476014;
        if ((var3 ^ var2) != 1319476014) {
            int var10000 = (Integer.rotateRight(325577662 ^ var2, 5) - 1576217405) * 325577663;
        }

        return var1 * this.id_5446;
    }

    private static CallSite txej2y3ej1ubi(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ yck722zv9 ^ var1.hashCode() ^ var5 + isgqjr0ea ^ var8 * -1087165071 ^ yck722zv9, 5) ^ isgqjr0ea
                );
            }

            String[] var9 = xrh65r3opz7(new String(var7));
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

    private static String[] xrh65r3opz7(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public static Cls_280 id_5448() {
        int var0 = 1993437675;
        var0 = Integer.rotateLeft(var0 * -1307301137, 9) ^ -44249430;
        int var1 = var0 ^ 302418134;
        if ((var1 ^ var0) != 302418134) {
            int var10000 = (1691875645 ^ var0) - -454995689;
        }

        return INSTANCE;
    }

    public float id_5449() {
        int var1 = -1965134973;
        var1 = Integer.rotateLeft(var1 * -737114891, 4) ^ 941305491;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 777162127;
        if ((var2 ^ var1) != 777162127) {
            int var10000 = (-1534269940 ^ var1) + -1229702607;
        }

        return this.id_5446;
    }

    public void id_5450(float var1) {
        int var2 = Cls_226.BlockESPModule(1982827842);
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 6);
        var2 = Float.floatToIntBits(var1) ^ var2;
        int var3 = var2 ^ -663640434;
        if ((var3 ^ var2) != -663640434) {
            int var10000 = Integer.rotateLeft(-1369560116 ^ var2, 8) - 566553839;
        }

        this.id_5446 = var1;
    }
}
