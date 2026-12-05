package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_452 extends Cls_627 {
    private static Cls_452 id_6804 = new Cls_452();
    private static final int vuaeunad = 711265383;
    private static final int qguswkk3sa2a = -674845207;



    private static String[] ysis7vbm5vi(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite hl4hu407w(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ vuaeunad ^ var1.hashCode() ^ var5 + qguswkk3sa2a + var8 * 1246662853) + vuaeunad) ^ qguswkk3sa2a
                );
            }

            String[] var9 = ysis7vbm5vi(new String(var7));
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

    public static Cls_452 id_3666() {
        int var0 = 1153775835;
        var0 = Integer.rotateLeft(var0 * 1381982391, 7) ^ 23616777;
        int var1 = var0 ^ 586678290;
        if ((var1 ^ var0) != 586678290) {
            int var10000 = (1715288265 ^ var0) - 1833605244;
        }

        return id_6804;
    }
}
