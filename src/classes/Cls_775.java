package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.function.Consumer;

public class Cls_775<T> implements Comparable<Cls_775<T>> {
    private static int id_11179;
    private final int id_2228;
    private final Consumer<T> id_9907;
    private final long id_1967;
    private static final int id_11180 = -1035840668;
    private static final int id_2423 = 1696721032;
    private static final int lsjjupgo9ewt = -802963577;
    private static final int a2j22xpsbjo25 = -1503069741;

    public Cls_775(int var1, Consumer<T> var2) {
        this.id_2228 = var1;
        this.id_9907 = var2;
        this.id_1967 = id_11179++;
    }

    public Cls_775(Consumer<T> var1) {
        this(0, var1);
    }



    public int compareTo(Cls_775<T> var1) {
        int var3 = 50178831;
        var3 = Integer.rotateLeft(var3 * -1772688023, 8) ^ 1249124462;
        var3 = Integer.rotateRight(System.identityHashCode(this) ^ var3, 7);
        var3 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var3;
        int var4 = var3 ^ -136211201;
        if ((var4 ^ var3) != -136211201) {
            int var10000 = (-182698000 ^ var3) + 1834472363;
        }

        int var2 = Integer.compare(var1.id_2228, this.id_2228);
        return var2 != 0 ? var2 : Long.compare(this.id_1967, var1.id_1967);
    }

    public int getPriority() {
        int var1 = id_11181.id_11182(1717796141);
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 24);
        int var2 = var1 ^ -341542839;
        if ((var2 ^ var1) != -341542839) {
            int var10000 = Integer.rotateLeft(-1916336796 ^ var1, 4) - 796345943;
        }

        return this.id_2228;
    }

    public Consumer getHandler() {
        int var1 = -1094774719;
        var1 = Integer.rotateLeft(var1 * 149880877, 6) ^ -822362119;
        int var2 = var1 ^ 871417266;
        if ((var2 ^ var1) != 871417266) {
            int var10000 = (-1924147725 ^ var1) - -2125065627;
        }

        return this.id_9907;
    }

    private static CallSite c41bjqjc7du(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.reverse((var4 ^ lsjjupgo9ewt ^ var1.hashCode() ^ var5 + a2j22xpsbjo25 + var8 * -1649366549) + lsjjupgo9ewt)
                        ^ a2j22xpsbjo25
                );
            }

            String[] var9 = izj1a9at2(new String(var7));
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

    private static CallSite dldua6717y7(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -2123620670;
            var15 = Integer.rotateLeft(var15 * -1282073059, 12) ^ -358829546;
            var15 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 27);
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ 2092800090;
            if ((var16 ^ var15) != 2092800090) {
                int var10000 = (-36600168 ^ var15) - 269557138;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_11180 ^ var1.hashCode()) + var5 + id_2423 + var8 ^ id_11180, 3) + id_2423);
            }

            String[] var9 = awxbs6za1(new String(var7));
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

    private static String[] awxbs6za1(String var0) {
        int var1 = 791177272;
        var1 = Integer.rotateLeft(var1 * -451604363, 3) ^ 891057923;
        int var2 = var1 ^ 1054839962;
        if ((var2 ^ var1) != 1054839962) {
            int var10000 = (301464738 ^ var1) - -443564112;
        }

        return var0.split("\u0001\u001c", -1);
    }

    private static String[] izj1a9at2(String var0) {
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
