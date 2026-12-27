package us.m0vy.moondlc.m0vyguard;

import dev.redstones.mediaplayerinfo.IMediaSession;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import us.movy.moondlc.Moondlc;

public class TrackInfo {
    public String title;
    public String artist;
    public IMediaSession mediaSession;

    public TrackInfo() {
    }

    public AbstractTexture getAbstractTexture() {
        MusicTracker musicTracker = Moondlc.getInstance().getMusicTracker();
        if (musicTracker != null) {
            Identifier id = musicTracker.getIdentifier();
            if (id != null) {
                return MinecraftClient.getInstance().getTextureManager().getTexture(id);
            }
        }

        return null;
    }
}
