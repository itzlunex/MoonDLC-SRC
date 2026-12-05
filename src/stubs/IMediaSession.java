package dev.redstones.mediaplayerinfo;

public interface IMediaSession {
    MediaInfo getMedia();
    String getOwner();
    default void playPause() {}
    default void previous() {}
    default void next() {}

    interface MediaInfo {
        String getTitle();
        String getArtist();
        long getPosition();
        long getDuration();
        boolean isPlaying();
        byte[] getArtworkPng();
    }
}
