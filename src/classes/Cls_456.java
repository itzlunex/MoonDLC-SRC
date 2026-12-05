package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_310;

public class Cls_456 {
    private long id_7085;
    private int id_4899;
    private final boolean id_4092;
    private int id_0428 = 0;
    private long id_6397 = 0L;
    private static final int id_6572 = -1052183881;
    private static final int id_3088 = 84723474;
    private static final int yvontu8i8d62 = -547357716;
    private static final int saym79l = -528989410;

    public Cls_456(boolean var1) {
        this.id_7085 = System.nanoTime();
        this.id_4092 = var1;
        this.id_4899 = 0;
    }



    private static void id_2915() {
        int var0 = Cls_787.Cls_515(-1369764479);
        int var1 = var0 ^ -1839581383;
        if ((var1 ^ var0) != -1839581383) {
            int var10000 = (Integer.rotateLeft(1006713528 ^ var0, 10) + 1216592771) * 1006713529;
        }

        Cls_834.id_0022();
    }

    private static CallSite id_3044(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = 553941541;
            var15 = Integer.rotateLeft(var15 * 1394433381, 9) ^ 2097082800;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 11);
            var15 = Integer.rotateLeft((var1 != null ? System.identityHashCode(var1) : 0) ^ var15, 6);
            int var16 = var15 ^ -1879376547;
            if ((var16 ^ var15) != -1879376547) {
                int var10000 = (-1359050888 ^ var15) - 1850027589;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ id_6572 ^ var1.hashCode()) + var5 + id_3088 + var8 ^ id_6572, 6) + id_3088);
            }

            String[] var9 = id_7895(new String(var7));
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

    public void id_7335(int var1, Cls_702... var2) {
        try {
            int var11 = 1861485445;
            var11 = Integer.rotateLeft(var11 * 729649999, 12) ^ -835481989;
            var11 = System.identityHashCode(this) ^ var11;
            var11 = Integer.rotateLeft(var1 ^ var11, 11);
            int var12 = var11 ^ 101217623;
            if ((var12 ^ var11) != 101217623) {
                int var10000 = (1761375954 ^ var11) - 858596368;
            }

            if ((726 & 0) != 0) {
                throw new RuntimeException();
            }
        } catch (RuntimeException var13) {
            throw null;
        }

        if (!Cls_834.id_0021()) {
            id_2915();
            throw null;
        }

        if (this.id_0428 != var1) {
            this.id_6397 = (6111109525533054355L ^ 6111109526515982227L) / var1;
            this.id_0428 = var1;
        }

        long var3 = System.nanoTime();
        long var5 = var3 - this.id_7085;
        this.id_4899 = this.id_4899 + (int)(var5 / this.id_6397);
        this.id_7085 = this.id_7085 + this.id_4899 * this.id_6397;

        for (this.id_4899 = id_2347(this.id_4899, this.id_4092 ? Math.min(this.id_0428, id_7896(class_310.method_1551())) : this.id_0428); this.id_4899 > 0; this.id_4899--) {
            for (Cls_702 var10 : var2) {
                var10.execute();
            }
        }
    }

    private static int id_7896(class_310 var0) {
        int var1 = -378517698;
        var1 = Integer.rotateLeft(var1 * 672256935, 7) ^ 1088927793;
        var1 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 26);
        int var2 = var1 ^ 84744870;
        if ((var2 ^ var1) != 84744870) {
            int var10000 = (-327328360 ^ var1) - -1278966478;
        }

        return var0.method_47599();
    }

    private static String[] id_7895(String var0) {
        int var1 = 1235246979;
        var1 = Integer.rotateLeft(var1 * 751988595, 13) ^ -1878659999;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1252099231;
        if ((var2 ^ var1) != 1252099231) {
            int var10000 = (50453276 ^ var1) - -61837761;
        }

        return var0.split("\u0007\u0014", -1);
    }

    private static String[] neh4fdyear(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static int id_2347(int var0, int var1) {
        int var2 = Cls_787.Cls_515(-1596294132);
        int var3 = var2 ^ -687548268;
        if ((var3 ^ var2) != -687548268) {
            int var10000 = (Integer.rotateLeft(2011079832 ^ var2, 17) + -2007790173) * 2011079833;
        }

        return Math.min(var0, var1);
    }

    private static CallSite pzdq9yzs57ybp(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ yvontu8i8d62 ^ var1.hashCode() ^ var5 + saym79l + var8 * -1971612239) + yvontu8i8d62) ^ saym79l
                );
            }

            String[] var9 = neh4fdyear(new String(var7));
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
}
