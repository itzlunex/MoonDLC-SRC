package us.m0vy.moondlc.m0vyguard;

import java.io.File;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public abstract class Cls_141 {
    public final Cls_399 id_2780 = this.getClass().getAnnotation(Cls_399.class);
    public final File id_2781 = new File(Cls_586.id_2782, this.id_2780.name() + "." + this.id_2780.fileType());
    private static final int id_2783 = -2047097193;
    private static final int id_2784 = -292134927;
    private static final int bvqgfz21g9zl = 1831139364;
    private static final int lpvsp73b1f5qo = 1359021407;



    public Cls_399 id_2785() {
        int var1 = 609123802;
        var1 = Integer.rotateLeft(var1 * 45721993, 14) ^ -331343996;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ 226566298;
        if ((var2 ^ var1) != 226566298) {
            int var10000 = (701455680 ^ var1) - 794412933;
        }

        return this.id_2780;
    }

    public File id_2786() {
        int var1 = -1831392819;
        var1 = Integer.rotateLeft(var1 * 326170177, 12) ^ -2130205288;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 11);
        int var2 = var1 ^ -1654037452;
        if ((var2 ^ var1) != -1654037452) {
            int var10000 = (264130041 ^ var1) - 923201050;
        }

        return this.id_2781;
    }

    private static CallSite w0qb6rmfwv(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ bvqgfz21g9zl ^ var1.hashCode()) + var5 + lpvsp73b1f5qo + var8 ^ bvqgfz21g9zl, 24) + lpvsp73b1f5qo
                );
            }

            String[] var9 = v4o5ql15(new String(var7));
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

    public abstract void id_2787();

    public abstract void id_1431();

    private static CallSite id_2788(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -1493741046;
            var15 = Integer.rotateLeft(var15 * 736774057, 12) ^ 262574226;
            var15 = Integer.rotateRight((var3 != null ? System.identityHashCode(var3) : 0) ^ var15, 24);
            var15 = var4 ^ var15;
            int var16 = var15 ^ 1066104384;
            if ((var16 ^ var15) != 1066104384) {
                int var10000 = (-1719917494 ^ var15) - 983999441;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_2783 ^ var1.hashCode()) + var5 + id_2784 + var8 ^ id_2783, 3) + id_2784);
            }

            String[] var9 = id_2789(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }

    private static String[] id_2789(String var0) {
        int var1 = 1589493133;
        var1 = Integer.rotateLeft(var1 * 1398960263, 14) ^ -1286711625;
        int var2 = var1 ^ 2097105395;
        if ((var2 ^ var1) != 2097105395) {
            int var10000 = (574813310 ^ var1) - 236545890;
        }

        return var0.split("\b\u000f", -1);
    }

    private static String[] v4o5ql15(String var0) {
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
