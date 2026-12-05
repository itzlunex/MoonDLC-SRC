package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_757 extends Cls_395 {
    private final int id_5757;
    private final int id_9897;
    private static final int efft289g54yh = 1855627778;
    private static final int pwzdg43v = 1898945359;

    public Cls_757(int var1, int var2) {
        this.id_5757 = var1;
        this.id_9897 = var2;
    }



    public int id_2836() {
        int var1 = -1523906741;
        var1 = Integer.rotateLeft(var1 * 10928881, 26) ^ -1025769223;
        int var2 = var1 ^ 1517454928;
        if ((var2 ^ var1) != 1517454928) {
            int var10000 = (-10911461 ^ var1) + -1316115990;
        }

        return this.id_9897;
    }

    public int id_2835() {
        int var1 = Cls_045.id_1012(-1042749501);
        var1 = Integer.rotateLeft(System.identityHashCode(this) ^ var1, 6);
        int var2 = var1 ^ -681971338;
        if ((var2 ^ var1) != -681971338) {
            int var10000 = (Integer.rotateLeft(377558709 ^ var1, 5) - -1107337434) * 377558709;
            var10000 = (int)(-3155976018933257393L ^ var1 ^ -8331515162175994442L);
        }

        return this.id_5757;
    }

    private static CallSite yvx287gc(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ efft289g54yh ^ var1.hashCode()) + var5 + pwzdg43v + var8 ^ efft289g54yh, 28) + pwzdg43v
                );
            }

            String[] var9 = z52kahhge(new String(var7));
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

    private static String[] z52kahhge(String var0) {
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
