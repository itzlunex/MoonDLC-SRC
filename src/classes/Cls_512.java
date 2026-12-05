package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public abstract class Cls_512 implements Cls_195 {
    public static final float id_8489 = 1.70158F;
    private float id_8490;
    private static final int Cls_361 = 514146440;
    private static final int id_8491 = -1224660219;
    private static final int by0osm2s4qz = -65185185;
    private static final int gwaffp9lbs8cj = -2101371679;

    public Cls_512() {
        this(Float.intBitsToFloat(Integer.rotateLeft(-1837014889 ^ 138485540, 15)));
    }

    public Cls_512(float var1) {
        this.id_8490 = var1;
    }



    public float id_1007() {
        int var1 = -1849535260;
        var1 = Integer.rotateLeft(var1 * 245302147, 7) ^ 38401493;
        int var2 = var1 ^ -1414081833;
        if ((var2 ^ var1) != -1414081833) {
            int var10000 = (980715059 ^ var1) - 50083560;
        }

        return this.id_8490;
    }

    private static String[] id_8492(String var0) {
        int var1 = -792425830;
        var1 = Integer.rotateLeft(var1 * 1443928657, 18) ^ 171231608;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 2);
        int var2 = var1 ^ -1005860404;
        if ((var2 ^ var1) != -1005860404) {
            int var10000 = (349127510 ^ var1) + 482943640;
        }

        return var0.split("\u0007\u001c", -1);
    }

    private static CallSite hqwshykc(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.reverse((var4 ^ by0osm2s4qz ^ var1.hashCode() ^ var5 + gwaffp9lbs8cj + var8 * 1223026789) + by0osm2s4qz)
                        ^ gwaffp9lbs8cj
                );
            }

            String[] var9 = w9k1xz8idtoyc(new String(var7));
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

    public void id_8493(float var1) {
        int var2 = -52451770;
        var2 = Integer.rotateLeft(var2 * -886770643, 8) ^ 154975166;
        var2 = Integer.rotateLeft(System.identityHashCode(this) ^ var2, 26);
        var2 = Integer.rotateRight(Float.floatToIntBits(var1) ^ var2, 11);
        int var3 = var2 ^ -148179253;
        if ((var3 ^ var2) != -148179253) {
            int var10000 = (200626317 ^ var2) + 399839178;
        }

        this.id_8490 = var1;
    }

    private static CallSite id_7587(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 840107742;
            var15 = Integer.rotateLeft(var15 * 346531555, 18) ^ -1810796820;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            var15 = (var2 != null ? System.identityHashCode(var2) : 0) ^ var15;
            int var16 = var15 ^ -913229606;
            if ((var16 ^ var15) != -913229606) {
                int var10000 = (-75350524 ^ var15) + -1698668891;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ Cls_361 ^ var1.hashCode() ^ var5 + id_8491 + var8 * 1227218005) + Cls_361) ^ id_8491);
            }

            String[] var9 = id_8492(new String(var7));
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

    private static String[] w9k1xz8idtoyc(String var0) {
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
