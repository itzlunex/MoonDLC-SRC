package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1309;
import net.minecraft.class_243;

public final class Cls_102 {
    public final class_1309 Cls_321;
    public final double id_2019;
    public final double id_2020;
    public final double id_2021;
    public final float id_2022;
    public final int id_2023;
    public final long id_2024 = System.currentTimeMillis();
    public class_243 id_2025;
    public float id_2026;
    private static final int id_2027 = -1195310852;
    private static final int id_2028 = -1551696405;

    public Cls_102(class_1309 var1, double var2, double var4, double var6, float var8, int var9, class_243 var10) {
        this.Cls_321 = var1;
        this.id_2019 = var2;
        this.id_2020 = var4;
        this.id_2021 = var6;
        this.id_2022 = var8;
        this.id_2023 = var9;
        this.id_2025 = var10;
        this.id_2026 = var1.field_6283;
    }



    private static String[] id_2029(String var0) {
        int var5 = id_1255.id_2030(1290918319);
        int var6 = var5 ^ -1906592306;
        if ((var6 ^ var5) != -1906592306) {
            int var10000 = Integer.rotateLeft(-1029018527 ^ var5, 11) + -1761558790;
            var10000 = (int)(6969100502100815L ^ var5 ^ 8775408022390943200L);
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

    private static CallSite id_1720(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            int var15 = -678765908;
            var15 = Integer.rotateLeft(var15 * 24524589, 20) ^ -147847991;
            var15 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var15;
            var15 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var15;
            int var16 = var15 ^ -257187310;
            if ((var16 ^ var15) != -257187310) {
                int var10000 = (656505022 ^ var15) - 2110310746;
            }

            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateLeft(var4 ^ id_2027 ^ var1.hashCode() ^ var5 + id_2028 ^ var8 * 1394873591 ^ id_2027, 8) ^ id_2028);
            }

            String[] var9 = id_2029(new String(var7));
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
        } catch (Throwable var17) {
            throw new BootstrapMethodError(var17);
        }
    }
}
