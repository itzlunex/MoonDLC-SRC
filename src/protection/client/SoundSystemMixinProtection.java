package us.movy.moondlc.protection.client;

import net.minecraft.client.sound.SoundInstance;
import net.minecraft.util.Identifier;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.PlaySoundEvent;
import us.m0vy.moondlc.m0vyguard.ModuleManager;
import us.m0vy.moondlc.m0vyguard.RemovalsModule;
import us.m0vy.moondlc.m0vyguard.MultiSelectOption;
import us.movy.moondlc.Moondlc;

public class SoundSystemMixinProtection {
    public static void playSound(SoundInstance soundInstance, CallbackInfo ci) {
        RemovalsModule module = (RemovalsModule)Moondlc.getInstance().getModuleManager().getModule(RemovalsModule.class);
        if (module.isEnabled()
            && module.getBeacon().isSelected()
            && (
                soundInstance.getId().equals(SoundEvents.BLOCK_BEACON_ACTIVATE.id())
                    || soundInstance.getId().equals(SoundEvents.BLOCK_BEACON_AMBIENT.id())
                    || soundInstance.getId().equals(SoundEvents.BLOCK_BEACON_POWER_SELECT.id())
                    || soundInstance.getId().equals(SoundEvents.BLOCK_BEACON_DEACTIVATE.id())
            )) {
            ci.cancel();
        }

        if (module.isEnabled()
            && module.getWeatherSound().isSelected()
            && (
                soundInstance.getId().equals(SoundEvents.WEATHER_RAIN.id())
                    || soundInstance.getId().equals(SoundEvents.WEATHER_RAIN_ABOVE.id())
                    || soundInstance.getId().equals(SoundEvents.ENTITY_LIGHTNING_BOLT_THUNDER.id())
            )) {
            ci.cancel();
        }

        if (module.isEnabled()
            && module.getPhantoms().isSelected()
            && (
                soundInstance.getId().equals(SoundEvents.ENTITY_PARROT_IMITATE_PHANTOM.id())
                    || soundInstance.getId().equals(SoundEvents.ENTITY_PHANTOM_AMBIENT.id())
                    || soundInstance.getId().equals(SoundEvents.ENTITY_PHANTOM_BITE.id())
                    || soundInstance.getId().equals(SoundEvents.ENTITY_PHANTOM_FLAP.id())
                    || soundInstance.getId().equals(SoundEvents.ENTITY_PHANTOM_DEATH.id())
                    || soundInstance.getId().equals(SoundEvents.ENTITY_PHANTOM_HURT.id())
                    || soundInstance.getId().equals(SoundEvents.ENTITY_PHANTOM_SWOOP.id())
            )) {
            ci.cancel();
        }

        Moondlc.getInstance().getEventManager().post(new PlaySoundEvent(soundInstance));
    }
}
