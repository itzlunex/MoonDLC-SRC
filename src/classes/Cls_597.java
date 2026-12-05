package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_597 {
    private static Cls_597 id_9352 = new Cls_597();
    private final Cls_389 Cls_803 = new Cls_389();
    private static final int id_8739 = -1726006674;
    private static final int id_9353 = -1364224564;
    private static final int n55e7tnwjq5n = -470031780;
    private static final int vftdlikakpse = 1025677983;



    public Cls_389 id_3401() {
        int var1 = 1659579759;
        var1 = Integer.rotateLeft(var1 * -1085552215, 5) ^ -1355788459;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 15);
        int var2 = var1 ^ -1790507820;
        if ((var2 ^ var1) != -1790507820) {
            int var10000 = (-139712069 ^ var1) - -61839213;
        }

        return this.Cls_803;
    }

    public static Cls_597 id_9354() {
        int var0 = 918472899;
        var0 = Integer.rotateLeft(var0 * 1097539711, 11) ^ 1879529734;
        int var1 = var0 ^ 1077499114;
        if ((var1 ^ var0) != 1077499114) {
            int var10000 = (1988598825 ^ var0) - -1607350958;
        }

        return id_9352;
    }

    public float id_7764() {
        int var1 = 1962784627;
        var1 = Integer.rotateLeft(var1 * -329068777, 24) ^ 386334924;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 1591096181;
        if ((var2 ^ var1) != 1591096181) {
            int var10000 = (707494918 ^ var1) - -1052863045;
        }

        return id_9355(this.Cls_803) != null ? (Float)this.Cls_803.id_4105() : 1.0F;
    }

    private static CallSite id_0217(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1771396230;
            var15 = Integer.rotateLeft(var15 * 667563995, 15) ^ -979319681;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 29);
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 21);
            int var16 = var15 ^ -1341404315;
            if ((var16 ^ var15) != -1341404315) {
                int var10000 = (643917855 ^ var15) - -1011420602;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_8739 ^ var1.hashCode()) + var5 + id_9353 + var8 ^ id_8739, 19) + id_9353);
            }

            String[] var9 = id_7359(new String(var7));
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

    public void id_6894(float var1, Cls_084 var2, Cls_005 var3, int var4) {
        int var5 = id_4134.id_9356(-1067040150);
        var5 = Integer.rotateLeft(var4 ^ var5, 9);
        int var6 = var5 ^ -667115398;
        if ((var6 ^ var5) != -667115398) {
            int var10000 = (Integer.rotateLeft(408609296 ^ var5, 6) + -144769237) * 408609297;
        }

        this.Cls_803.id_6729(new Cls_007(var4, id_9357(var2), var3, var1));
    }

    private static int id_9357(Cls_084 var0) {
        int var1 = 1367908;
        var1 = Integer.rotateLeft(var1 * 1623684231, 26) ^ 762498096;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 62789089;
        if ((var2 ^ var1) != 62789089) {
            int var10000 = (61524613 ^ var1) + -257798138;
        }

        return var0.getPriority();
    }

    private static Object id_9355(Cls_389 var0) {
        int var1 = 470977103;
        var1 = Integer.rotateLeft(var1 * -511886685, 9) ^ -780576604;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 13);
        int var2 = var1 ^ 385973892;
        if ((var2 ^ var1) != 385973892) {
            int var10000 = (185857227 ^ var1) + 245466990;
        }

        return var0.id_4105();
    }

    private static CallSite dqucm7bjb1h5(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ n55e7tnwjq5n ^ var1.hashCode() ^ var5 + vftdlikakpse ^ var8 * -1760849759 ^ n55e7tnwjq5n, 7)
                        ^ vftdlikakpse
                );
            }

            String[] var9 = ffyn4gjeuq00fv(new String(var7));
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

    private static String[] ffyn4gjeuq00fv(String var0) {
        return var0.split("\u0003\u0010", -1);
    }

    private static String[] id_7359(String var0) {
        int var5 = 464952395;
        var5 = Integer.rotateLeft(var5 * -523260367, 9) ^ -273004758;
        int var6 = var5 ^ -1059766677;
        if ((var6 ^ var5) != -1059766677) {
            int var10000 = (-614227424 ^ var5) + -2135269360;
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
}
