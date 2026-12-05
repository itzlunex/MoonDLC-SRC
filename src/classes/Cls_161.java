package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;

public class Cls_161 extends Cls_627 {
    private static Cls_161 id_1356 = new Cls_161();
    private static final int vn04gjuws0va = 1432251235;
    private static final int ijhs23n7uj = 1320915239;



    public static Cls_161 id_1681() {
        int var0 = -1889207218;
        var0 = Integer.rotateLeft(var0 * -454332795, 15) ^ 280352525;
        int var1 = var0 ^ 1806238675;
        if ((var1 ^ var0) != 1806238675) {
            int var10000 = (-456261731 ^ var0) - 491914785;
        }

        return id_1356;
    }

    public boolean id_3018(Cls_732 var1) {
        int var2 = -2139999263;
        var2 = Integer.rotateLeft(var2 * -72614601, 20) ^ 296572760;
        int var3 = var2 ^ -1674831428;
        if ((var3 ^ var2) != -1674831428) {
            int var10000 = (475933277 ^ var2) + 29221652;
        }

        id_3019(var1, false);
        super.id_3018(var1);
        return var1.id_3020();
    }

    private static String[] fe2fd0wj(String var0) {
        return var0.split("\u0004\u0015", -1);
    }

    private static CallSite e84xtfrfii27(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ vn04gjuws0va ^ var1.hashCode()) + var5 + ijhs23n7uj + var8 ^ vn04gjuws0va, 3) + ijhs23n7uj
                );
            }

            String[] var9 = fe2fd0wj(new String(var7));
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
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static void id_3019(Cls_732 var0, boolean var1) {
        int var2 = Cls_594.id_3021(280223475);
        var2 = Integer.rotateRight((var1 ? 1 : 0) ^ var2, 29);
        int var3 = var2 ^ 1636560045;
        if ((var3 ^ var2) != 1636560045) {
            int var10000 = (Integer.rotateRight(1899508318 ^ var2, 17) - -1171539811) * 1899508319;
        }

        var0.id_3022((boolean)var1);
    }
}
