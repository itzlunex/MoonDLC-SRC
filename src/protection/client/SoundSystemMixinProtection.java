package us.movy.moondlc.protection.client;

import net.minecraft.client.sound.SoundInstance;
import net.minecraft.util.Identifier;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.Cls_011;
import us.m0vy.moondlc.m0vyguard.Cls_250;
import us.m0vy.moondlc.m0vyguard.RemovalsModule;
import us.m0vy.moondlc.m0vyguard.Cls_658;
import us.movy.moondlc.Moondlc;

public class SoundSystemMixinProtection {
    public static void playSound(SoundInstance var0, CallbackInfo var1) {
        RemovalsModule var2 = (RemovalsModule)q36d6vijhsyeit(Moondlc.getInstance()).id_0006(RemovalsModule.class);
        if (var2.id_0007()
            && nm7f8vt1n6(r5crhve2eo(var2))
            && (
                var0.getId().equals(q4d6z14imgk9w(SoundEvents.BLOCK_BEACON_ACTIVATE))
                    || var0.getId().equals(SoundEvents.BLOCK_BEACON_AMBIENT.id())
                    || var0.getId().equals(SoundEvents.BLOCK_BEACON_POWER_SELECT.id())
                    || var0.getId().equals(xh8wm3ms9xok4(SoundEvents.BLOCK_BEACON_DEACTIVATE))
            )) {
            var1.cancel();
        }

        if (var2.id_0007()
            && hcm131mvz(var2).id_0525()
            && (
                pl5noki9ikeqe(var0.getId(), SoundEvents.WEATHER_RAIN.id())
                    || var0.getId().equals(zpzt0azg43qwizw(SoundEvents.WEATHER_RAIN_ABOVE))
                    || qhsx4u34iol8nxj(var0.getId(), SoundEvents.ENTITY_LIGHTNING_BOLT_THUNDER.id())
            )) {
            var1.cancel();
        }

        if (var2.id_0007()
            && var2.id_9453().id_0525()
            && (
                var0.getId().equals(gss2jnca98(SoundEvents.ENTITY_PARROT_IMITATE_PHANTOM))
                    || uouhgx0j2abf(var0.getId(), SoundEvents.ENTITY_PHANTOM_AMBIENT.id())
                    || var0.getId().equals(SoundEvents.ENTITY_PHANTOM_BITE.id())
                    || var0.getId().equals(v0qt17z4ogkcq3v(SoundEvents.ENTITY_PHANTOM_FLAP))
                    || var0.getId().equals(SoundEvents.ENTITY_PHANTOM_DEATH.id())
                    || u2lnp1c54ehr9yw(var0.getId(), SoundEvents.ENTITY_PHANTOM_HURT.id())
                    || kxckhq0x(var0.getId(), pfj2bufvl2(SoundEvents.ENTITY_PHANTOM_SWOOP))
            )) {
            zt4z84adlrp(var1);
        }

        Moondlc.getInstance().getEventManager().id_9397(new Cls_011(var0));
    }

    private static boolean u2lnp1c54ehr9yw(Identifier var0, Object var1) {
        return var0.equals(var1);
    }

    private static boolean qhsx4u34iol8nxj(Identifier var0, Object var1) {
        return var0.equals(var1);
    }

    private static boolean uouhgx0j2abf(Identifier var0, Object var1) {
        return var0.equals(var1);
    }

    private static boolean pl5noki9ikeqe(Identifier var0, Object var1) {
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

    private static Identifier v0qt17z4ogkcq3v(SoundEvent var0) {
        return var0.id();
    }

    private static Identifier q4d6z14imgk9w(SoundEvent var0) {
        return var0.id();
    }

    private static Identifier zpzt0azg43qwizw(SoundEvent var0) {
        return var0.id();
    }

    private static Identifier xh8wm3ms9xok4(SoundEvent var0) {
        return var0.id();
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

    private static Identifier gss2jnca98(SoundEvent var0) {
        return var0.id();
    }

    private static Identifier pfj2bufvl2(SoundEvent var0) {
        return var0.id();
    }

    private static boolean kxckhq0x(Identifier var0, Object var1) {
        return var0.equals(var1);
    }
}
