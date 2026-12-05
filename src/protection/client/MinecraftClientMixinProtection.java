package us.movy.moondlc.protection.client;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import us.m0vy.moondlc.m0vyguard.Cls_799;
import us.m0vy.moondlc.m0vyguard.Cls_808;
import us.movy.moondlc.Moondlc;

public class MinecraftClientMixinProtection {
    private static final int yp47r5zn2i7vo = 1667061810;
    private static final int i8s3240 = -1522457178;



    public static void shutdown() {
        int var0 = -1331598341;
        var0 = Integer.rotateLeft(var0 * -1494693029, 21) ^ 1264526049;
        int var1 = var0 ^ 1919016003;
        if ((var1 ^ var0) != 1919016003) {
            int var10000 = (-1027557448 ^ var0) + -437786800;
        }

        uj7w77lg4zs2(Moondlc.INSTANCE);
    }

    public static void init() {
        int var0 = 190101563;
        var0 = Integer.rotateLeft(var0 * -1611137291, 28) ^ -745686114;
        int var1 = var0 ^ 1188221504;
        if ((var1 ^ var0) != 1188221504) {
            int var10000 = (1300654715 ^ var0) - -1095472469;
        }

        Cls_808.id_5260();
        Moondlc.INSTANCE.initialize();
    }

    public static void updateTitle(CallbackInfoReturnable var0) {
        if (!Moondlc.INSTANCE.isPanic()) {
            var0.setReturnValue(Cls_799.id_11347());
        }
    }

    private static CallSite pl1vn3u7tozdh(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ yp47r5zn2i7vo ^ var1.hashCode() ^ var5 + i8s3240 + var8 * -171720131) + yp47r5zn2i7vo) ^ i8s3240
                );
            }

            String[] var9 = qyjapyrlss(new String(var7));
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

    private static void uj7w77lg4zs2(Moondlc var0) {
        int var1 = 1231577091;
        var1 = Integer.rotateLeft(var1 * 134827909, 9) ^ 1759154107;
        int var2 = var1 ^ -299372035;
        if ((var2 ^ var1) != -299372035) {
            int var10000 = (-1487957506 ^ var1) - -1085045744;
        }

        var0.shutdown();
    }

    private static String[] qyjapyrlss(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
