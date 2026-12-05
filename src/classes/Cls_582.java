package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public final class Cls_582 {
    public static Cls_129 id_7604 = new Cls_129("ui", 1.0F);
    public static Cls_129 id_0350 = new Cls_129("ui", 1.0F);
    public static Cls_129 id_3001 = new Cls_129("ui", 1.0F);
    public static Cls_129 id_1290 = new Cls_129("ui", 1.0F);
    public static Cls_129 id_0263 = new Cls_129("ui", 1.0F);
    public static Cls_129 id_7623 = new Cls_129("ui", 1.0F);
    public static Cls_129 id_7294 = new Cls_129("ui", 1.0F);
    public static Cls_129 id_8602 = new Cls_129("ui", 1.0F);
    public static Cls_129 id_1508 = new Cls_129("ui", 1.0F);
    public static Cls_129 id_3603 = new Cls_129("ui", 1.0F);
    public static Cls_129 id_3963 = new Cls_129("ui", 1.0F);
    public static Cls_129 id_4257 = new Cls_129("ui", 1.0F);
    public static Cls_129 id_5425 = new Cls_129("ui", 1.0F);
    public static Cls_129 id_9288 = new Cls_129("ui", 1.0F);
    private static final int id_8953 = -1653081492;
    private static final int id_9289 = -1406372634;
    private static final int id_6846 = -1987801912;
    private static final int id_7714 = -1154725359;
    private static final int apvr6zz3 = -1040834427;
    private static final int lgplzhcsvm = -1418960841;

    private Cls_582() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }



    private static String[] id_9290(String var0) {
        int var5 = -687540574;
        var5 = Integer.rotateLeft(var5 * 1853329309, 21) ^ -51646196;
        int var6 = var5 ^ -306073522;
        if ((var6 ^ var5) != -306073522) {
            int var10000 = (986007276 ^ var5) + -602337334;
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

    private static String id_9291(String var0, int var1, int var2, int var3) {
        int var6 = id_9292.id_9293(-2087533324);
        var6 = Integer.rotateRight(var1 ^ var6, 16);
        var6 = var3 ^ var6;
        int var7 = var6 ^ -627225542;
        if ((var7 ^ var6) != -627225542) {
            int var10000 = Integer.rotateRight(1494190286 ^ var6, 14) - -851496915;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -887903222) + id_8953 ^ Integer.reverse(var2 + var5 * -1568890049), 7) - id_9289);
        }

        return new String(var4);
    }

    private static CallSite id_9294(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 986957158;
            var15 = Integer.rotateLeft(var15 * 1056629557, 18) ^ 1432956239;
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 22);
            var15 = Integer.rotateRight((var2 != null ? System.identityHashCode(var2) : 0) ^ var15, 11);
            int var16 = var15 ^ -1031075367;
            if ((var16 ^ var15) != -1031075367) {
                int var10000 = (-128398145 ^ var15) - -1651629180;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_6846 ^ var1.hashCode() ^ var5 + id_7714 + var8 * 32180537) + id_6846) ^ id_7714);
            }

            String[] var9 = id_9290(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static CallSite uz9utdbtru(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ apvr6zz3 ^ var1.hashCode() ^ var5 + lgplzhcsvm ^ var8 * 197074501 ^ apvr6zz3, 10) ^ lgplzhcsvm
                );
            }

            String[] var9 = aeu8w3sq(new String(var7));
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

    private static String[] aeu8w3sq(String var0) {
        return var0.split("\u0005\u0015", -1);
    }
}
