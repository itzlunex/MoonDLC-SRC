package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import net.minecraft.class_310;
import sun.misc.Unsafe;

public final class Cls_077 {
    private static final Unsafe id_1529 = id_0488();
    private static final Object HitSoundModule = null;
    private static final long id_1530 = 0L;
    private static final int id_1531 = -1907304219;
    private static final int id_1532 = 1235556275;
    private static final int id_1533 = 1329364312;
    private static final int id_1534 = -1565922471;
    private static final int lbox1e8k3 = -1696122494;
    private static final int q1gmg2s = -970767100;

    private Cls_077() {
    }



    private static void id_1535() {
        int var0 = Cls_296.id_1536(-2087675410);
        int var1 = var0 ^ -1371887190;
        if ((var1 ^ var0) != -1371887190) {
            int var10000 = Integer.rotateLeft(766128196 ^ var0, 8) - -1946585225;
        }

        Cls_834.id_0022();
    }

    private static String[] id_1149(String var0) {
        int var5 = -523115461;
        var5 = Integer.rotateLeft(var5 * -1135124357, 25) ^ -194048598;
        int var6 = var5 ^ 1505343122;
        if ((var6 ^ var5) != 1505343122) {
            int var10000 = (-1184345431 ^ var5) + 769226333;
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

    private static String id_1537(String var0, int var1, int var2, int var3) {
        int var4 = Cls_296.id_1536(604867300);
        var4 = var1 ^ var4;
        int var5 = var4 ^ 1381555075;
        if ((var5 ^ var4) != 1381555075) {
            int var10000 = Integer.rotateRight(1985302887 ^ var4, 17) - 1488091828;
        }

        return id_1538(var0, var1, var2, var3);
    }

    private static String id_1538(String var0, int var1, int var2, int var3) {
        try {
            int var6 = -1363925706;
            var6 = Integer.rotateLeft(var6 * 1382040609, 7) ^ 1308532848;
            int var7 = var6 ^ -1913234430;
            if ((var7 ^ var6) != -1913234430) {
                int var10000 = (591558964 ^ var6) + -87805411;
            }

            if ((196 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var8) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 1712602714) + var2 ^ var5 * 146580665) ^ id_1531) + id_1532);
        }

        return new String(var4);
    }

    private static Unsafe id_0488() {
        try {
            int var1 = 143732799;
            var1 = Integer.rotateLeft(var1 * 1582453677, 8) ^ -1933228601;
            int var2 = var1 ^ 292660960;
            if ((var2 ^ var1) != 292660960) {
                int var10000 = (434149087 ^ var1) - -1736665197;
            }

            if (!Cls_834.id_0021()) {
                id_1535();
            }

            Field var0 = Unsafe.class.getDeclaredField("theUnsafe");
            var0.setAccessible(true);
            return (Unsafe)var0.get(null);
        } catch (ReflectiveOperationException var3) {
            throw new IllegalStateException("Failed to ac".concat("cess Unsafe"), var3);
        }
    }

    private static String[] ey32c4ex2qay(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite qz5c2z5x5rc8lc(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ lbox1e8k3 ^ var1.hashCode()) + var5 + q1gmg2s + var8 ^ lbox1e8k3, 8) + q1gmg2s);
            }

            String[] var9 = ey32c4ex2qay(new String(var7));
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

    private static CallSite id_1539(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 163323148;
            var15 = Integer.rotateLeft(var15 * 889066469, 19) ^ -753857601;
            var15 = (var3 != null ? System.identityHashCode(var3) : 0) ^ var15;
            int var16 = var15 ^ -1553043187;
            if ((var16 ^ var15) != -1553043187) {
                int var10000 = (-1429050367 ^ var15) + 721505396;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_1533 ^ var1.hashCode() ^ var5 + id_1534 ^ var8 * -1090701247 ^ id_1533, 3) ^ id_1534);
            }

            String[] var9 = id_1149(new String(var7));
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

    public static void id_1546(class_310 var0) {
        int var1 = Cls_296.id_1536(-1397040932);
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 12);
        int var2 = var1 ^ 1735744920;
        if ((var2 ^ var1) != 1735744920) {
            int var10000 = Integer.rotateLeft(-875592380 ^ var1, 12) - -1300315529;
        }

        id_1529.putObjectVolatile(HitSoundModule, id_1530, var0);
    }
}
