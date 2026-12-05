package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1799;

public class Cls_340 extends Cls_395 {
    public class_1799 id_6082;
    public int id_1496;
    private static final int doyn7veag = -2111215523;
    private static final int jy0eyvq = -1359801860;

    public Cls_340(class_1799 var1, int var2) {
        this.id_6082 = var1;
        this.id_1496 = var2;
    }



    public class_1799 id_6083() {
        int var1 = id_6084.id_6085(69590919);
        int var2 = var1 ^ 54127125;
        if ((var2 ^ var1) != 54127125) {
            int var10000 = (Integer.rotateRight(119289234 ^ var1, 3) + -523756567) * 119289235;
        }

        return this.id_6082;
    }

    public int id_6086() {
        int var1 = id_6084.id_6085(-2062703196);
        int var2 = var1 ^ 222710018;
        if ((var2 ^ var1) != 222710018) {
            int var10000 = Integer.rotateRight(-2008290138 ^ var1, 4) - -2054207659;
        }

        return this.id_1496;
    }

    private static String[] n2v1549ne(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite zg6ni6pao(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ doyn7veag ^ var1.hashCode() ^ var5 + jy0eyvq + var8 * 1026630939) + doyn7veag) ^ jy0eyvq
                );
            }

            String[] var9 = n2v1549ne(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
