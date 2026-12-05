package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_243;

public class Cls_065 {
    public class_243 id_1318;
    public class_243 id_1319;
    public class_243 id_1320;
    public class_243 id_1321;
    public class_243 id_1322;
    public class_243 id_1323;
    public final long id_1324;
    public final long id_1325 = 7996637732524050253L ^ 7996637732524050105L;
    public final long id_1326 = -6606258501817617372L ^ -6606258501817616944L;
    public float id_1327;
    public float id_1328 = 0.0F;
    public final long id_1329;
    private static final int Cls_383 = 1364001225;
    private static final int id_1330 = 809753721;
    private static final int jxyjxsien424 = -1108168181;
    private static final int tyigfhdw84 = -710119410;

    public Cls_065(class_243 var1, class_243 var2, class_243 var3, class_243 var4, long var5, float var7) {
        this.id_1320 = var1;
        this.id_1321 = var2;
        this.id_1322 = var3.method_1021(Double.longBitsToDouble(1660328005083963172L ^ 2931510649354160991L));
        this.id_1323 = var4.method_1021(Double.longBitsToDouble(-8853491061435841419L ^ -5006192814163537906L));
        this.id_1324 = var5;
        this.id_1327 = var7;
        this.id_1319 = var2;
        this.id_1318 = var1;
        this.id_1329 = System.currentTimeMillis();
    }



    private static String[] id_1331(String var0) {
        int var5 = -1413527442;
        var5 = Integer.rotateLeft(var5 * -455367363, 18) ^ 494196289;
        var5 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 24);
        int var6 = var5 ^ -1207251480;
        if ((var6 ^ var5) != -1207251480) {
            int var10000 = (330663302 ^ var5) + 292647594;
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

    public void id_1332() {
        long var1 = this.id_1333();
        if (var1 < 500L) {
            this.id_1328 = Math.min(1.0F, (float)var1 / 500.0F);
        } else if (var1 > this.id_1324 - 500L) {
            long var3 = this.id_1324 - var1;
            this.id_1328 = Math.max(0.0F, (float)var3 / 500.0F);
        } else {
            this.id_1328 = 1.0F;
        }
    }

    public void id_1334() {
        this.id_1318 = this.id_1320;
        this.id_1319 = this.id_1321;
        this.id_1320 = this.id_1320.method_1019(this.id_1322);
        this.id_1321 = this.id_1321.method_1019(this.id_1323);
        this.id_1322 = this.id_1322.method_1021(0.98);
        this.id_1323 = this.id_1323.method_1021(0.98);
    }

    public long id_1333() {
        int var1 = -142056914;
        var1 = Integer.rotateLeft(var1 * -1361154699, 14) ^ -1900503425;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1184302999;
        if ((var2 ^ var1) != -1184302999) {
            int var10000 = (1323342407 ^ var1) + -1497778573;
        }

        return id_1335() - this.id_1329;
    }

    private static long id_1335() {
        int var0 = -245046415;
        var0 = Integer.rotateLeft(var0 * -68116127, 3) ^ -636336499;
        int var1 = var0 ^ -1213391469;
        if ((var1 ^ var0) != -1213391469) {
            int var10000 = (1187643106 ^ var0) - 818925178;
        }

        return System.currentTimeMillis();
    }

    private static String[] t82oms49hw11k(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite x1zupqoy8z(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ jxyjxsien424 ^ var1.hashCode()) + var5 + tyigfhdw84 + var8 ^ jxyjxsien424, 26) + tyigfhdw84
                );
            }

            String[] var9 = t82oms49hw11k(new String(var7));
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

    private static CallSite id_1336(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -57231376;
            var15 = Integer.rotateLeft(var15 * 231176201, 18) ^ 1662361532;
            var15 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var15, 23);
            var15 = var4 ^ var15;
            int var16 = var15 ^ -401687268;
            if ((var16 ^ var15) != -401687268) {
                int var10000 = (345508588 ^ var15) + 870757353;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ Cls_383 ^ var1.hashCode() ^ var5 + id_1330 + var8 * -2100553677) + Cls_383) ^ id_1330);
            }

            String[] var9 = id_1331(new String(var7));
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
}
