package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.sound.SoundCategory;
import net.minecraft.client.sound.SoundInstance.AttenuationType;
import us.movy.moondlc.Moondlc;

public class UiSoundInstance extends PositionedSoundInstance {
    private final String text;

    public UiSoundInstance(String text, float volume) {
        super(
            Identifier.of(Moondlc.NAMESPACE + ":" + text),
            SoundCategory.MASTER,
            volume,
            1.0F,
            SoundInstance.createRandom(),
            false,
            0,
            AttenuationType.NONE,
            0.0,
            0.0,
            0.0,
            true
        );
        this.text = text;
    }

    public UiSoundInstance(String text, float volume, float pitch) {
        super(
            Identifier.of(Moondlc.NAMESPACE + ":" + text),
            SoundCategory.MASTER,
            volume,
            pitch,
            SoundInstance.createRandom(),
            false,
            0,
            AttenuationType.NONE,
            0.0,
            0.0,
            0.0,
            true
        );
        this.text = text;
    }

    public String getFileName() {
        return this.text;
    }

    public void play(float volume) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        MinecraftClient.getInstance().getSoundManager().play(new UiSoundInstance(this.text, volume));
    }

    public void play(float volume, float pitch) {
        MinecraftClient.getInstance().getSoundManager().play(new UiSoundInstance(this.text, volume, pitch));
    }
}
