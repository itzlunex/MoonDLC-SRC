package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.sound.SoundInstance;

public class PlaySoundEvent extends Event {
    public SoundInstance soundInstance;

    public PlaySoundEvent(SoundInstance soundInstance) {
        this.soundInstance = soundInstance;
    }

    public SoundInstance getSoundInstance() {
        return this.soundInstance;
    }
}
