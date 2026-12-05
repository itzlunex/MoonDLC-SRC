package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_2338;
import net.minecraft.class_265;
import net.minecraft.class_2680;

public class Cls_301 extends Cls_384 {
    private final class_2680 id_5577;
    private final class_2338 id_3096;
    private class_265 id_5578;
    private static final int oqjpjnozw2eyf = 1395370220;
    private static final int hd5a763et = -1722118660;

    public Cls_301(class_2680 var1, class_2338 var2, class_265 var3) {
        this.id_5577 = var1;
        this.id_3096 = var2;
        this.id_5578 = var3;
    }



    public class_265 id_2914() {
        int var1 = Cls_777.id_5579(-518037653);
        int var2 = var1 ^ -1223285283;
        if ((var2 ^ var1) != -1223285283) {
            int var10000 = (Integer.rotateRight(1443461814 ^ var1, 13) - 1870887749) * 1443461815;
        }

        return this.id_5578;
    }

    private static CallSite t2klkbyg(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ oqjpjnozw2eyf ^ var1.hashCode() ^ var5 + hd5a763et + var8 * -1219194681) + oqjpjnozw2eyf) ^ hd5a763et
                );
            }

            String[] var9 = hix1srxxd(new String(var7));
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

    private static String[] hix1srxxd(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public class_2338 id_5580() {
        int var1 = 525615308;
        var1 = Integer.rotateLeft(var1 * -1885203193, 8) ^ -661417463;
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 17);
        int var2 = var1 ^ -168827839;
        if ((var2 ^ var1) != -168827839) {
            int var10000 = (-356801395 ^ var1) + 1077705057;
        }

        return this.id_3096;
    }

    public void id_5581(class_265 var1) {
        int var2 = -765827711;
        var2 = Integer.rotateLeft(var2 * 1660217105, 3) ^ -468274775;
        int var3 = var2 ^ -1435896760;
        if ((var3 ^ var2) != -1435896760) {
            int var10000 = (2016645577 ^ var2) + 2053365443;
        }

        this.id_5578 = var1;
    }

    public class_2680 id_5582() {
        int var1 = 1954079752;
        var1 = Integer.rotateLeft(var1 * 1398694265, 14) ^ 2068663489;
        var1 = System.identityHashCode(this) ^ var1;
        int var2 = var1 ^ -1325657772;
        if ((var2 ^ var1) != -1325657772) {
            int var10000 = (-997919396 ^ var1) + -1040431576;
        }

        return this.id_5577;
    }
}
