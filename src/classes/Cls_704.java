package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_704 extends Cls_776 {
    private static final int Cls_540 = -993256036;
    private static final int id_0657 = -642436552;
    private static final int bwwnwq0bexs54 = -1629803144;
    private static final int l3r9bjk0 = -2126444221;

    public Cls_704(float var1, float var2) {
        super(var1, var2);
    }

    public Cls_704() {
    }



    private static float Cls_498(int var0) {
        int var1 = id_1357.id_5553(1277985904);
        var1 = Integer.rotateRight(var0 ^ var1, 14);
        int var2 = var1 ^ 929692544;
        if ((var2 ^ var1) != 929692544) {
            int var10000 = (Integer.rotateLeft(2068152304 ^ var1, 18) + -238543541) * 2068152305;
        }

        return Float.intBitsToFloat(var0);
    }

    @Override
    public float ease(float var1, float var2, float var3, float var4) {
        int var8 = 64238683;
        var8 = Integer.rotateLeft(var8 * 2087017631, 26) ^ 814105240;
        var8 = System.identityHashCode(this) ^ var8;
        var8 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var8, 3);
        int var9 = var8 ^ 1186665274;
        if ((var9 ^ var8) != 1186665274) {
            int var10000 = (1164912481 ^ var8) - 415898362;
        }

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        float var5 = this.id_0905();
        float var6 = this.id_0906();
        if (var1 == 0.0F) {
            return var2;
        }

        if ((var1 = var1 / (var4 / 2.0F)) == 2.0F) {
            return var2 + var3;
        }

        if (var6 == 0.0F) {
            var6 = var4 * Float.intBitsToFloat(1798790986 - 743504099);
        }

        float var7 = 0.0F;
        if (var5 < Math.abs(var3)) {
            var5 = var3;
            var7 = var6 / Float.intBitsToFloat(656539062 ^ 1738669494);
        } else {
            var7 = var6 / Float.intBitsToFloat(1211546737 - 124628118) * (float)Math.asin(var3 / var5);
        }

        return var1 < 1.0F
            ? Float.intBitsToFloat(Integer.reverse(840406933) ^ 384428108)
                    * (
                        var5
                            * (float)Math.pow(
                                Double.longBitsToDouble(1470076721800525456L ^ 6081762740227913360L),
                                Float.intBitsToFloat(Integer.reverse(873697311) ^ -1188444116) * --var1
                            )
                            * (float)Cls_728.id_0904((var1 * var4 - var7) * Double.longBitsToDouble(-46564344275662246L ^ -4664691263905978558L) / var6)
                    )
                + var2
            : var5
                    * (float)Math.pow(
                        Double.longBitsToDouble(-7000637778007308605L ^ -2388951759579920701L), Cls_498(Integer.rotateLeft(1445561049 ^ 1445564107, 20)) * --var1
                    )
                    * (float)Cls_728.id_0904((var1 * var4 - var7) * Double.longBitsToDouble(-4029184257012971790L ^ -8643437105397011478L) / var6)
                    * Float.intBitsToFloat(91762425 ^ 980954873)
                + var3
                + var2;
    }

    private static CallSite id_0545(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 1562883469;
            var15 = Integer.rotateLeft(var15 * -1462230935, 23) ^ 579448670;
            var15 = var5 ^ var15;
            int var16 = var15 ^ 297191682;
            if ((var16 ^ var15) != 297191682) {
                int var10000 = (1284603023 ^ var15) - -1994067265;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ Cls_540 ^ var1.hashCode()) + var5 + id_0657 + var8 ^ Cls_540, 21) + id_0657);
            }

            String[] var9 = id_10387(new String(var7));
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

    private static CallSite p681tjmn(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ bwwnwq0bexs54 ^ var1.hashCode() ^ var5 + l3r9bjk0 ^ var8 * -1908343379 ^ bwwnwq0bexs54, 13)
                        ^ l3r9bjk0
                );
            }

            String[] var9 = q0ae9e2t90t(new String(var7));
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

    private static String[] id_10387(String var0) {
        int var5 = 1679636394;
        var5 = Integer.rotateLeft(var5 * 1314364643, 19) ^ -955616331;
        var5 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 25);
        int var6 = var5 ^ 2037997686;
        if ((var6 ^ var5) != 2037997686) {
            int var10000 = (493115356 ^ var5) + 1795288843;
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

    private static String[] q0ae9e2t90t(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
