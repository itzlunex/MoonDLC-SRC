package us.movy.moondlc.protection.client;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_1113;
import net.minecraft.class_2960;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.Cls_011;
import us.m0vy.moondlc.m0vyguard.Cls_250;
import us.m0vy.moondlc.m0vyguard.RemovalsModule;
import us.m0vy.moondlc.m0vyguard.Cls_658;
import us.m0vy.moondlc.m0vyguard.Cls_694;
import us.movy.moondlc.Moondlc;

public class SoundSystemMixinProtection {
    private static final int ae8psoihku8d = -726858127;
    private static final int gn4305hvl268 = -300971623;



    public static void playSound(class_1113 var0, CallbackInfo var1) {
        int var3 = 1728586490;
        var3 = Integer.rotateLeft(var3 * -1046003131, 26) ^ -2105600053;
        var3 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var3, 18);
        int var4 = var3 ^ 806538693;
        if ((var4 ^ var3) != 806538693) {
            int var10000 = (1461382975 ^ var3) + -1533648676;
        }

        RemovalsModule var2 = (RemovalsModule)q36d6vijhsyeit(Moondlc.getInstance()).id_0006(RemovalsModule.class);
        if (var2.id_0007()
            && nm7f8vt1n6(r5crhve2eo(var2))
            && (
                var0.method_4775().equals(q4d6z14imgk9w(class_3417.field_14703))
                    || var0.method_4775().equals(class_3417.field_15045.comp_3319())
                    || var0.method_4775().equals(class_3417.field_14891.comp_3319())
                    || var0.method_4775().equals(xh8wm3ms9xok4(class_3417.field_19344))
            )) {
            var1.cancel();
        }

        if (var2.id_0007()
            && hcm131mvz(var2).id_0525()
            && (
                pl5noki9ikeqe(var0.method_4775(), class_3417.field_14946.comp_3319())
                    || var0.method_4775().equals(zpzt0azg43qwizw(class_3417.field_15020))
                    || qhsx4u34iol8nxj(var0.method_4775(), class_3417.field_14865.comp_3319())
            )) {
            var1.cancel();
        }

        if (var2.id_0007()
            && var2.id_9453().id_0525()
            && (
                var0.method_4775().equals(gss2jnca98(class_3417.field_14957))
                    || uouhgx0j2abf(var0.method_4775(), class_3417.field_14813.comp_3319())
                    || var0.method_4775().equals(class_3417.field_14729.comp_3319())
                    || var0.method_4775().equals(v0qt17z4ogkcq3v(class_3417.field_14869))
                    || var0.method_4775().equals(class_3417.field_14974.comp_3319())
                    || u2lnp1c54ehr9yw(var0.method_4775(), class_3417.field_15149.comp_3319())
                    || kxckhq0x(var0.method_4775(), pfj2bufvl2(class_3417.field_15238))
            )) {
            zt4z84adlrp(var1);
        }

        Moondlc.getInstance().getEventManager().id_9397(new Cls_011(var0));
    }

    private static CallSite km5wjcif9eun1z(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.reverse((var4 ^ ae8psoihku8d ^ var1.hashCode() ^ var5 + gn4305hvl268 + var8 * -889447953) + ae8psoihku8d)
                        ^ gn4305hvl268
                );
            }

            String[] var9 = ri5mqi35ku29(new String(var7));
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

    private static boolean u2lnp1c54ehr9yw(class_2960 var0, Object var1) {
        int var2 = Cls_694.id_4293(1961052190);
        var2 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var2, 21);
        int var3 = var2 ^ -1017157267;
        if ((var3 ^ var2) != -1017157267) {
            int var10000 = (Integer.rotateRight(-1212407437 ^ var2, 9) + 1143319592) * -1212407437;
        }

        return var0.equals(var1);
    }

    private static boolean qhsx4u34iol8nxj(class_2960 var0, Object var1) {
        int var2 = 2129615712;
        var2 = Integer.rotateLeft(var2 * -1827960639, 6) ^ -2125411637;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 2038094618;
        if ((var3 ^ var2) != 2038094618) {
            int var10000 = (127238266 ^ var2) - 6598687;
        }

        return var0.equals(var1);
    }

    private static boolean uouhgx0j2abf(class_2960 var0, Object var1) {
        int var2 = Cls_694.id_4293(662311608);
        int var3 = var2 ^ 1982758604;
        if ((var3 ^ var2) != 1982758604) {
            int var10000 = (Integer.rotateLeft(1364487284 ^ var2, 13) - -577322681) * 1364487285;
        }

        return var0.equals(var1);
    }

    private static boolean pl5noki9ikeqe(class_2960 var0, Object var1) {
        int var2 = 1165346238;
        var2 = Integer.rotateLeft(var2 * -1795698659, 27) ^ 1745061523;
        var2 = (var1 != null ? System.identityHashCode(var1) : 0) ^ var2;
        int var3 = var2 ^ 1749790451;
        if ((var3 ^ var2) != 1749790451) {
            int var10000 = (759065421 ^ var2) - 1194805678;
        }

        return var0.equals(var1);
    }

    private static String[] ri5mqi35ku29(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static class_2960 v0qt17z4ogkcq3v(class_3414 var0) {
        int var1 = -1291648594;
        var1 = Integer.rotateLeft(var1 * 2005763547, 16) ^ -1141714141;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 14);
        int var2 = var1 ^ 420131433;
        if ((var2 ^ var1) != 420131433) {
            int var10000 = (-1442204729 ^ var1) + 785955656;
        }

        return var0.comp_3319();
    }

    private static class_2960 q4d6z14imgk9w(class_3414 var0) {
        int var1 = Cls_694.id_4293(-450410747);
        int var2 = var1 ^ 308103039;
        if ((var2 ^ var1) != 308103039) {
            int var10000 = (Integer.rotateRight(-142999430 ^ var1, 17) + -64770559) * -142999429;
        }

        return var0.comp_3319();
    }

    private static class_2960 zpzt0azg43qwizw(class_3414 var0) {
        int var1 = -276240468;
        var1 = Integer.rotateLeft(var1 * -748760117, 3) ^ 734255397;
        int var2 = var1 ^ 100989782;
        if ((var2 ^ var1) != 100989782) {
            int var10000 = (-376693510 ^ var1) + 208573977;
        }

        return var0.comp_3319();
    }

    private static class_2960 xh8wm3ms9xok4(class_3414 var0) {
        int var1 = Cls_694.id_4293(-1536633508);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 1644165500;
        if ((var2 ^ var1) != 1644165500) {
            int var10000 = Integer.rotateLeft(-979948512 ^ var1, 11) + -240388325;
        }

        return var0.comp_3319();
    }

    private static Cls_250 q36d6vijhsyeit(Moondlc var0) {
        int var1 = Cls_694.id_4293(-974690707);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 544286563;
        if ((var2 ^ var1) != 544286563) {
            int var10000 = Integer.rotateRight(-443137778 ^ var1, 15) - -779124755;
        }

        return var0.getModuleManager();
    }

    private static void zt4z84adlrp(CallbackInfo var0) {
        int var1 = 23890499;
        var1 = Integer.rotateLeft(var1 * -1501062239, 22) ^ 118026003;
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 991530468;
        if ((var2 ^ var1) != 991530468) {
            int var10000 = (980748199 ^ var1) + 551725028;
        }

        var0.cancel();
    }

    private static Cls_658 r5crhve2eo(RemovalsModule var0) {
        int var1 = 607562961;
        var1 = Integer.rotateLeft(var1 * 533892251, 21) ^ 1815115476;
        int var2 = var1 ^ -676892453;
        if ((var2 ^ var1) != -676892453) {
            int var10000 = (-208544758 ^ var1) + 2017228418;
        }

        return var0.id_8597();
    }

    private static boolean nm7f8vt1n6(Cls_658 var0) {
        int var1 = Cls_694.id_4293(-1198648796);
        var1 = (var0 != null ? System.identityHashCode(var0) : 0) ^ var1;
        int var2 = var1 ^ 755460574;
        if ((var2 ^ var1) != 755460574) {
            int var10000 = (Integer.rotateRight(-1786151942 ^ var1, 5) + 537109121) * -1786151941;
        }

        return var0.id_0525();
    }

    private static Cls_658 hcm131mvz(RemovalsModule var0) {
        int var1 = Cls_694.id_4293(1172153779);
        int var2 = var1 ^ -1938297867;
        if ((var2 ^ var1) != -1938297867) {
            int var10000 = Integer.rotateRight(-911585722 ^ var1, 12) - 1878858165;
        }

        return var0.id_9790();
    }

    private static class_2960 gss2jnca98(class_3414 var0) {
        int var1 = -1927874448;
        var1 = Integer.rotateLeft(var1 * 1388182273, 18) ^ -1944077353;
        var1 = Integer.rotateLeft((var0 != null ? System.identityHashCode(var0) : 0) ^ var1, 26);
        int var2 = var1 ^ 252043780;
        if ((var2 ^ var1) != 252043780) {
            int var10000 = (-2112677260 ^ var1) + -497895386;
        }

        return var0.comp_3319();
    }

    private static class_2960 pfj2bufvl2(class_3414 var0) {
        int var1 = -1143785961;
        var1 = Integer.rotateLeft(var1 * 151471907, 13) ^ -834286191;
        int var2 = var1 ^ 21577962;
        if ((var2 ^ var1) != 21577962) {
            int var10000 = (-1164282115 ^ var1) + 721289410;
        }

        return var0.comp_3319();
    }

    private static boolean kxckhq0x(class_2960 var0, Object var1) {
        int var2 = -230345328;
        var2 = Integer.rotateLeft(var2 * 1024369969, 27) ^ 1718411783;
        var2 = Integer.rotateRight((var1 != null ? System.identityHashCode(var1) : 0) ^ var2, 25);
        int var3 = var2 ^ -369741891;
        if ((var3 ^ var2) != -369741891) {
            int var10000 = (464722477 ^ var2) + -1886783641;
        }

        return var0.equals(var1);
    }
}
