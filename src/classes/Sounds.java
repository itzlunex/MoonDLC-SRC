package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.sound.SoundManager;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.sound.SoundEvent;
import net.minecraft.registry.Registries;

public class Sounds {
    private static Identifier identifier;
    public static SoundEvent event;
    private static Identifier identifier2;
    public static SoundEvent event2;
    private static Identifier identifier3;
    public static SoundEvent event3;
    private static Identifier identifier4;
    public static SoundEvent event4;
    private static Identifier identifier5;
    public static SoundEvent event5;
    private static Identifier identifier6;
    public static SoundEvent event6;
    private static Identifier identifier7;
    public static SoundEvent event7;
    private static Identifier identifier8;
    public static SoundEvent event8;
    private static Identifier identifier9;
    public static SoundEvent event9;
    private static Identifier identifier10;
    public static SoundEvent event10;
    private static Identifier identifier11;
    public static SoundEvent event11;
    private static Identifier identifier12;
    public static SoundEvent event12;
    private static Identifier identifier13;
    public static SoundEvent event13;
    private static Identifier identifier14;
    public static SoundEvent event14;
    private static Identifier identifier15;
    public static SoundEvent event15;
    private static Identifier identifier16;
    public static SoundEvent event16;
    private static Identifier identifier17;
    public static SoundEvent sound3;
    private static Identifier identifier18;
    public static SoundEvent sound;
    private static Identifier identifier19;
    public static SoundEvent sound5;
    private static Identifier identifier20;
    public static SoundEvent event17;
    private static Identifier identifier21;
    public static SoundEvent sound2;
    private static Identifier identifier22;
    public static SoundEvent sound4;
    private static Identifier identifier23;
    public static SoundEvent sound7;
    private static Identifier identifier24;
    public static SoundEvent event18;
    private static Identifier identifier25;
    public static SoundEvent sound6;
    private static Identifier identifier26;
    public static SoundEvent event19;
    private static Identifier identifier27;
    public static SoundEvent event20;
    private static final int Cls_309 = -60474471;
    private static final int id_9262 = 529922540;

    private static void id_5683(String text, int vol) {
    }

    private static void id_9266(String text, int vol) {
    }

    private static void id_9274(String text, int vol) {
    }

    private static void id_9277(String text, int var1) {
    }

    public static void play(SoundEvent sound, float volume, float pitch) {
        if (sound != null) {
            float var3 = ToggleSoundsModule.getInstance() != null && ToggleSoundsModule.getInstance().isEnabled() ? ToggleSoundsModule.getInstance().volume.getCurrentValue() / 100.0F : 1.0F;
            float volume2 = Math.max(0.0F, var3 * Math.max(0.0F, volume));
            int vol = (int)(volume2 * 100.0F);
            if (sound == event16) {
                id_9277("mewoww.wav", Math.max(1, (int)(vol * 0.4F)));
            } else if (sound == event13) {
                id_9274("module_enable_6.wav", vol);
            } else if (sound == event14) {
            } else if (sound == event19) {
                id_5683(
                    "target.wav",
                    vol
                );
            } else if (sound == event18) {
                LegacySoundPlayer.id_9265("guicolorclose.wav", vol);
            } else if (sound == event20) {
                id_9266("hit4.wav", vol);
            } else {
                MinecraftClient.getInstance().getSoundManager().play(PositionedSoundInstance.master(sound, Math.max(0.01F, pitch), volume2));
            }
        }
    }

    public static void play(SoundEvent sound) {
        play(sound, 1.0F, 1.0F);
    }

    public static void play(float pitch) {
        play(sound7, 0.45F, pitch);
    }

    public static void id_3035(SoundEvent sound) {
        play(sound, 1.0F, 1.0F);
    }

    public static void play() {
        play(1.0F);
    }

    public static void id_8885() {
        Registry.register(Registries.SOUND_EVENT, identifier, event);
        Registry.register(Registries.SOUND_EVENT, identifier2, event2);
        Registry.register(Registries.SOUND_EVENT, identifier3, event3);
        Registry.register(Registries.SOUND_EVENT, identifier4, event4);
        Registry.register(Registries.SOUND_EVENT, identifier5, event5);
        Registry.register(Registries.SOUND_EVENT, identifier6, event6);
        Registry.register(Registries.SOUND_EVENT, identifier7, event7);
        Registry.register(Registries.SOUND_EVENT, identifier8, event8);
        Registry.register(Registries.SOUND_EVENT, identifier9, event9);
        Registry.register(Registries.SOUND_EVENT, identifier10, event10);
        Registry.register(Registries.SOUND_EVENT, identifier11, event11);
        Registry.register(Registries.SOUND_EVENT, identifier12, event12);
        Registry.register(Registries.SOUND_EVENT, identifier13, event13);
        Registry.register(Registries.SOUND_EVENT, identifier14, event14);
        Registry.register(Registries.SOUND_EVENT, identifier15, event15);
        Registry.register(Registries.SOUND_EVENT, identifier16, event16);
        Registry.register(Registries.SOUND_EVENT, identifier17, sound3);
        Registry.register(Registries.SOUND_EVENT, identifier18, sound);
        Registry.register(Registries.SOUND_EVENT, identifier19, sound5);
        Registry.register(Registries.SOUND_EVENT, identifier20, event17);
        Registry.register(Registries.SOUND_EVENT, identifier21, sound2);
        Registry.register(Registries.SOUND_EVENT, identifier22, sound4);
        Registry.register(Registries.SOUND_EVENT, identifier23, sound7);
        Registry.register(Registries.SOUND_EVENT, identifier24, event18);
        Registry.register(Registries.SOUND_EVENT, identifier25, sound6);
        Registry.register(Registries.SOUND_EVENT, identifier26, event19);
        Registry.register(Registries.SOUND_EVENT, identifier27, event20);
    }
}
