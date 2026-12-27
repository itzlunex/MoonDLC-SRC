package us.movy.moondlc.protection.client;

import net.minecraft.class_1113;
import net.minecraft.class_2960;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.Cls_011;
import us.m0vy.moondlc.m0vyguard.Cls_250;
import us.m0vy.moondlc.m0vyguard.RemovalsModule;
import us.m0vy.moondlc.m0vyguard.Cls_658;
import us.movy.moondlc.Moondlc;

public class SoundSystemMixinProtection {
    public static void playSound(class_1113 var0, CallbackInfo var1) {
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

    private static boolean u2lnp1c54ehr9yw(class_2960 var0, Object var1) {
        return var0.equals(var1);
    }

    private static boolean qhsx4u34iol8nxj(class_2960 var0, Object var1) {
        return var0.equals(var1);
    }

    private static boolean uouhgx0j2abf(class_2960 var0, Object var1) {
        return var0.equals(var1);
    }

    private static boolean pl5noki9ikeqe(class_2960 var0, Object var1) {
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
        return var0.comp_3319();
    }

    private static class_2960 q4d6z14imgk9w(class_3414 var0) {
        return var0.comp_3319();
    }

    private static class_2960 zpzt0azg43qwizw(class_3414 var0) {
        return var0.comp_3319();
    }

    private static class_2960 xh8wm3ms9xok4(class_3414 var0) {
        return var0.comp_3319();
    }

    private static Cls_250 q36d6vijhsyeit(Moondlc var0) {
        return var0.getModuleManager();
    }

    private static void zt4z84adlrp(CallbackInfo var0) {
        var0.cancel();
    }

    private static Cls_658 r5crhve2eo(RemovalsModule var0) {
        return var0.id_8597();
    }

    private static boolean nm7f8vt1n6(Cls_658 var0) {
        return var0.id_0525();
    }

    private static Cls_658 hcm131mvz(RemovalsModule var0) {
        return var0.id_9790();
    }

    private static class_2960 gss2jnca98(class_3414 var0) {
        return var0.comp_3319();
    }

    private static class_2960 pfj2bufvl2(class_3414 var0) {
        return var0.comp_3319();
    }

    private static boolean kxckhq0x(class_2960 var0, Object var1) {
        return var0.equals(var1);
    }
}
