package dev.redstones.mediaplayerinfo;

import java.util.Collections;
import java.util.List;

public final class MediaPlayerInfo {
    public static final MediaPlayerInfo INSTANCE = new MediaPlayerInfo();

    private MediaPlayerInfo() {}

    public List<IMediaSession> getMediaSessions() {
        return Collections.emptyList();
    }
}
