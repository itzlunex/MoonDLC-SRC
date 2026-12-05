package us.m0vy.moondlc.m0vyguard;

import com.google.gson.annotations.SerializedName;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;

public final class Cls_819 {
    private Cls_837 atlas;
    private Cls_306 metrics;
    private List<Cls_491> glyphs;
    @SerializedName("kerning")
    private List<Cls_234> kernings;
    private static final int qahbw7m79 = 1571626559;
    private static final int hht1vfumv2m = 1289659337;



    public Cls_306 metrics() {
        int var1 = Cls_196.id_3875(-1902238130);
        int var2 = var1 ^ -1030773524;
        if ((var2 ^ var1) != -1030773524) {
            int var10000 = Integer.rotateRight(1276215970 ^ var1, 12) + 981233881;
        }

        return this.metrics;
    }

    public Cls_837 atlas() {
        int var1 = Cls_196.id_3875(-118404288);
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -766119210;
        if ((var2 ^ var1) != -766119210) {
            int var10000 = (Integer.rotateRight(715438486 ^ var1, 8) - 777001061) * 715438487;
        }

        return this.atlas;
    }

    private static String[] anb6char(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite hn3dxkskl5jr(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ qahbw7m79 ^ var1.hashCode() ^ var5 + hht1vfumv2m + var8 * 466020899) + qahbw7m79) ^ hht1vfumv2m
                );
            }

            String[] var9 = anb6char(new String(var7));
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

    public List glyphs() {
        int var1 = -1075910746;
        var1 = Integer.rotateLeft(var1 * -272114555, 24) ^ -772384321;
        var1 = Integer.rotateRight(System.identityHashCode(this) ^ var1, 14);
        int var2 = var1 ^ -333407534;
        if ((var2 ^ var1) != -333407534) {
            int var10000 = (1409187188 ^ var1) + -667572294;
        }

        return this.glyphs;
    }

    public List kernings() {
        int var1 = Cls_196.id_3875(-454832584);
        int var2 = var1 ^ 1492934520;
        if ((var2 ^ var1) != 1492934520) {
            int var10000 = Integer.rotateLeft(-1138781888 ^ var1, 10) + -869255685;
        }

        return this.kernings;
    }
}
