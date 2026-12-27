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
        RemovalsModule var2 = (RemovalsModule)Moondlc.getInstance().getModuleManager().id_0006(RemovalsModule.class);
        if (var2.id_0007()
            && var2.id_8597().id_0525()
            && (
                var0.getId().equals(SoundEvents.BLOCK_BEACON_ACTIVATE.id())
                    || var0.getId().equals(SoundEvents.BLOCK_BEACON_AMBIENT.id())
                    || var0.getId().equals(SoundEvents.BLOCK_BEACON_POWER_SELECT.id())
                    || var0.getId().equals(SoundEvents.BLOCK_BEACON_DEACTIVATE.id())
            )) {
            var1.cancel();
        }

        if (var2.id_0007()
            && var2.id_9790().id_0525()
            && (
                var0.getId().equals(SoundEvents.WEATHER_RAIN.id())
                    || var0.getId().equals(SoundEvents.WEATHER_RAIN_ABOVE.id())
                    || var0.getId().equals(SoundEvents.ENTITY_LIGHTNING_BOLT_THUNDER.id())
            )) {
            var1.cancel();
        }

        if (var2.id_0007()
            && var2.id_9453().id_0525()
            && (
                var0.getId().equals(SoundEvents.ENTITY_PARROT_IMITATE_PHANTOM.id())
                    || var0.getId().equals(SoundEvents.ENTITY_PHANTOM_AMBIENT.id())
                    || var0.getId().equals(SoundEvents.ENTITY_PHANTOM_BITE.id())
                    || var0.getId().equals(SoundEvents.ENTITY_PHANTOM_FLAP.id())
                    || var0.getId().equals(SoundEvents.ENTITY_PHANTOM_DEATH.id())
                    || var0.getId().equals(SoundEvents.ENTITY_PHANTOM_HURT.id())
                    || var0.getId().equals(SoundEvents.ENTITY_PHANTOM_SWOOP.id())
            )) {
            var1.cancel();
        }

        Moondlc.getInstance().getEventManager().id_9397(new Cls_011(var0));
    }
}
