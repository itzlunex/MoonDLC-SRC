package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_243;
import net.minecraft.class_2960;

public final class Cls_497 {
    public final int id_8388;
    public final int id_1701;
    public final class_2960 id_1707;
    public final long id_8389 = System.currentTimeMillis();
    public class_243 id_8390;
    public class_243 id_8391;
    public class_243 id_8392;
    private static final int id_6494 = 617743004;
    private static final int id_8393 = 330945477;
    private static final int dcdgrda4nq = 1184687515;
    private static final int o9ylwmf = -540757255;

    public Cls_497(class_243 var1, class_243 var2, int var3, int var4, class_2960 var5) {
        this.id_8390 = var1;
        this.id_8391 = var1;
        this.id_8392 = var2;
        this.id_8388 = var3;
        this.id_1701 = var4;
        this.id_1707 = var5;
    }



    private static boolean Cls_711() {
        int var0 = -56922602;
        var0 = Integer.rotateLeft(var0 * -1787036455, 20) ^ -1101809438;
        int var1 = var0 ^ -1140291811;
        if ((var1 ^ var0) != -1140291811) {
            int var10000 = (1083435275 ^ var0) - 380975226;
        }

        return Cls_834.id_0021();
    }

    public float Cls_289(long var1) {
        try {
            int var4 = 1517221863;
            var4 = Integer.rotateLeft(var4 * -1927287557, 3) ^ 1758095350;
            var4 = Integer.rotateRight(System.identityHashCode(this) ^ var4, 14);
            var4 = Integer.rotateLeft((int)var1 ^ var4, 16);
            int var5 = var4 ^ -1273502825;
            if ((var5 ^ var4) != -1273502825) {
                int var10000 = (-294054800 ^ var4) - -162982264;
            }

            if ((163 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var6) {
            throw null;
        }

        float var3 = this.id_1686(var1);
        return (float)Math.pow(Math.max(0.0F, 1.0F - var3), Double.longBitsToDouble(-6582760382593703185L ^ -7255070478543559953L));
    }

    public float id_1686(long var1) {
        try {
            int var3 = 2103295264;
            var3 = Integer.rotateLeft(var3 * -1023743081, 25) ^ -719525726;
            var3 = System.identityHashCode(this) ^ var3;
            int var4 = var3 ^ 219106909;
            if ((var4 ^ var3) != 219106909) {
                int var10000 = (1884484477 ^ var3) - 1898345755;
            }

            if ((976 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var5) {
            throw null;
        }

        if (!Cls_711()) {
            Cls_834.id_0022();
        }

        return Math.min(1.0F, (float)(id_8394() - this.id_8389) / (float)var1);
    }

    public class_243 id_0891(float var1) {
        int var2 = 2024857759;
        var2 = Integer.rotateLeft(var2 * 1053013, 28) ^ 1338116400;
        var2 = System.identityHashCode(this) ^ var2;
        int var3 = var2 ^ 1784285469;
        if ((var3 ^ var2) != 1784285469) {
            int var10000 = (317385090 ^ var2) - 1471379160;
        }

        return new class_243(
            this.id_8390.field_1352 + (this.id_8391.field_1352 - this.id_8390.field_1352) * var1,
            this.id_8390.field_1351 + (this.id_8391.field_1351 - this.id_8390.field_1351) * var1,
            this.id_8390.field_1350 + (this.id_8391.field_1350 - this.id_8390.field_1350) * var1
        );
    }

    private static CallSite id_1869(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -672005983;
            var15 = Integer.rotateLeft(var15 * -4643801, 18) ^ -1256854054;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ -1742488731;
            if ((var16 ^ var15) != -1742488731) {
                int var10000 = (1339145156 ^ var15) + -2105506611;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ id_6494 ^ var1.hashCode() ^ var5 + id_8393 + var8 * 598984111) + id_6494) ^ id_8393);
            }

            String[] var9 = id_8395(new String(var7));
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

    private static CallSite w35qz37hkw(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ dcdgrda4nq ^ var1.hashCode() ^ var5 + o9ylwmf + var8 * 1663931335) + dcdgrda4nq) ^ o9ylwmf
                );
            }

            String[] var9 = zkvn26xpqw(new String(var7));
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

    private static String[] zkvn26xpqw(String var0) {
        return var0.split("\u0005\u0014", -1);
    }

    private static String[] id_8395(String var0) {
        int var5 = -846257672;
        var5 = Integer.rotateLeft(var5 * 605590385, 6) ^ -872718204;
        int var6 = var5 ^ -1802560337;
        if ((var6 ^ var5) != -1802560337) {
            int var10000 = (1493187927 ^ var5) + -947753155;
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

    private static long id_8394() {
        int var0 = -1010767763;
        var0 = Integer.rotateLeft(var0 * 1497922287, 22) ^ 962428496;
        int var1 = var0 ^ 1806896721;
        if ((var1 ^ var0) != 1806896721) {
            int var10000 = (-1468799428 ^ var0) + -55060364;
        }

        return System.currentTimeMillis();
    }

    public boolean id_1693(float var1, long var2, class_243 var4) {
        this.id_8390 = this.id_8391;
        this.id_8391 = this.id_8391.method_1019(this.id_8392);
        this.id_8392 = this.id_8392.method_1021(0.93).method_1031(0.0, -var1, 0.0);
        return System.currentTimeMillis() - this.id_8389 >= var2 || var4.method_1022(this.id_8391) >= 64.0;
    }
}
