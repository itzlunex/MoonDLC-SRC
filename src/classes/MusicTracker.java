package us.m0vy.moondlc.m0vyguard;

import dev.redstones.mediaplayerinfo.IMediaSession;
import dev.redstones.mediaplayerinfo.MediaPlayerInfo;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import us.movy.moondlc.Moondlc;

public class MusicTracker implements ClientAccess {
    private final Thread thread;
    private IMediaSession first;
    private ClientColor black = ClientColor.BLACK;
    private final Map map = new ConcurrentHashMap();
    private final Map map2 = new ConcurrentHashMap();
    private static final Random RANDOM = new Random();
    private String Cls_296 = "";
    private String text = "";
    private long position = -1L;
    private long id_8928 = 0L;
    private long lastTime = 0L;
    private boolean playing = false;
    private static final int id_10856 = -2030872550;
    private static final int id_10857 = -1356125983;

    public MusicTracker() {
        this.thread = new Thread(this::Cls_766);
        this.thread.setDaemon(true);
        this.thread.start();
    }

    public boolean id_10858(Object object) {
        if (object != null && this.getClass() == object.getClass()) {
            MusicTracker musicTracker = (MusicTracker)object;
            return Objects.equals(this.thread, musicTracker.thread)
                && Objects.equals(this.first, musicTracker.first)
                && Objects.equals(this.black, musicTracker.black)
                && Objects.equals(this.map, musicTracker.map)
                && Objects.equals(this.map2, musicTracker.map2)
                && Objects.equals(this.Cls_296, musicTracker.Cls_296)
                && Objects.equals(this.text, musicTracker.text);
        } else {
            return false;
        }
    }

    private void Cls_766() {
        while (true) {
            try {
                if (!LauncherSession.isVerified()) {
                    LauncherSession.markUnverified();
                    throw null;
                }

                Thread.sleep(100L);
                this.id_10860();
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public boolean id_4771() {
        int var6 = this.first != null && this.playing ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var6 ^= 54;
        }

        return var6 != 0;
    }

    public long id_4758() {
        if (this.first == null || this.first.getMedia() == null) {
            return 0L;
        }

        if (!this.playing) {
            return this.id_8928;
        }

        long var1 = System.currentTimeMillis() - this.lastTime;
        long var3 = this.id_8928 + Math.min(2000L, Math.max(0L, var1));
        long var5 = this.first.getMedia().getDuration() * 1000L;
        return var5 > 0L ? Math.min(var5, var3) : var3;
    }

    public LyricsParser getLyricsParser() {
        return LyricsFetcher.getInstance().getMap2();
    }

    private void id_10860() {
        try {
            if (!LauncherSession.isVerified()) {
                LauncherSession.markUnverified();
            }

            List<IMediaSession> mediaSessions = MediaPlayerInfo.INSTANCE.getMediaSessions();
            if (mediaSessions == null || mediaSessions.isEmpty()) {
                this.first = null;
                this.playing = false;
                return;
            }

            this.first = (IMediaSession)mediaSessions.stream().filter(MusicTracker::id_10864).sorted(MusicTracker::id_6180).findFirst().orElse(null);
            if (this.first != null && this.first.getMedia() != null) {
                String title = this.first.getMedia().getTitle();
                String artist = this.first.getMedia().getArtist();
                long position = this.first.getMedia().getPosition();
                long duration = this.first.getMedia().getDuration();
                long var8 = duration * 1000L;
                boolean playing = this.first.getMedia().isPlaying();
                if (position != this.position || playing != this.playing) {
                    this.position = position;
                    this.id_8928 = position * 1000L;
                    this.lastTime = System.currentTimeMillis();
                    this.playing = playing;
                }

                String text = artist + " - " + title;
                if (!text.equals(this.text)) {
                    this.text = text;
                    this.Cls_296 = "";
                    LyricsFetcher.getInstance().id_10498(title, artist, var8);
                }
            } else {
                this.playing = false;
            }
        } catch (Throwable throwable) {
        }
    }

    private static boolean id_10864(IMediaSession mediaSession) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return mediaSession != null && mediaSession.getMedia() != null && (!mediaSession.getMedia().getTitle().isEmpty() || !mediaSession.getMedia().getArtist().isEmpty());
    }

    public Identifier getIdentifier() {
        try {
            if (!LauncherSession.isVerified()) {
                LauncherSession.markUnverified();
                throw null;
            }

            if (this.map.size() > 10) {
                this.map.clear();
                this.map2.clear();
            }

            boolean var1 = this.first.getOwner().toLowerCase().contains("spotify");
            byte[] artworkPng = this.first.getMedia().getArtworkPng();
            int var3 = Arrays.hashCode(artworkPng);
            if (this.map.containsKey((Integer)var3)) {
                this.black = (ClientColor)this.map2.get(var3);
                return (Identifier)this.map.get(var3);
            }

            Identifier tempTexture = Moondlc.id("temp/" + getBuilder());
            NativeImage nativeImage2 = computeNativeImage(artworkPng);
            NativeImage nativeImage = nativeImage2;
            if (var1) {
                int width = nativeImage2.getWidth();
                int height = nativeImage2.getHeight();
                int var9 = (int)(width * 0.11);
                int var10 = (int)(width * 0.11);
                int var11 = (int)(height * 0.22);
                int width2 = width - var9 - var10;
                int height2 = height - var11;
                if (width2 > 0 && height2 > 0) {
                    nativeImage = new NativeImage(nativeImage2.getFormat(), width2, height2, false);

                    for (int y = 0; y < height2; y++) {
                        for (int x2 = 0; x2 < width2; x2++) {
                            int x = x2 + var9;
                            int colorArgb = nativeImage2.getColorArgb(x, y);
                            nativeImage.setColorArgb(x2, y, colorArgb);
                        }
                    }

                    nativeImage2.close();
                }
            }

            NativeImage image = nativeImage;
            mc.execute(() -> id_3427(tempTexture, image));
            this.black = this.computeColor(nativeImage, 1);
            this.map2.put(var3, this.black);
            this.map.put(var3, tempTexture);
            return tempTexture;
        } catch (Exception exception) {
            return null;
        }
    }

    private static int id_6180(IMediaSession mediaSession, IMediaSession mediaSession2) {
        boolean playing = mediaSession.getMedia().isPlaying();
        boolean playing2 = mediaSession2.getMedia().isPlaying();
        return Boolean.compare(playing2, playing);
    }

    private static String getBuilder() {
        StringBuilder builder = new StringBuilder(32);

        for (int i = 0; i < (32); i++) {
            char var2 = (char)(97 + RANDOM.nextInt(26));
            builder.append(var2);
        }

        return builder.toString();
    }

    public boolean hasSession() {
        int var6 = this.first != null ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var6 ^= 13481;
        }

        return var6 != 0;
    }

    public IMediaSession getFirst() {
        return this.first;
    }

    public ClientColor computeColor(NativeImage nativeImage, int var2) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        int width = nativeImage.getWidth();
        int height = nativeImage.getHeight();
        long var7 = 0L;
        long var9 = 0L;
        long var11 = 0L;
        int var13 = 0;
        int y = 0;

        while (y < height) {
            for (int x = 0; x < width; x += var2) {
                int colorArgb = nativeImage.getColorArgb(x, y);
                int var17 = colorArgb >> 24 & 255;
                if (var17 != 0) {
                    var7 += colorArgb >> 16 & 255;
                    var9 += colorArgb >> 8 & 255;
                    var11 += colorArgb & 255;
                    var13++;
                }
            }

            y += var2;
        }

        if (var13 == 0) {
            return ClientColor.BLACK;
        }

        float var20 = 50.0F;
        return new ClientColor((float)var7 / var13 + var20, (float)var9 / var13 + var20, (float)var11 / var13 + var20);
    }

    public Thread getThread() {
        return this.thread;
    }

    public ClientColor getBlack() {
        return this.black;
    }

    public int id_10875() {
        Object[] objects = new Object[7];
        objects[0] = this.thread;
        objects[1] = this.first;
        objects[2] = this.black;
        objects[3] = this.map;
        objects[4] = this.map2;
        objects[5] = this.Cls_296;
        objects[6] = this.text;
        return Objects.hash(objects);
    }

    private static void id_3427(Identifier id, NativeImage image) {
        if (!LauncherSession.isTampered()) {
            mc.getTextureManager().registerTexture(id, new NativeImageBackedTexture(image));
            return;
        }

        throw null;
    }

    public Map getMap() {
        return this.map;
    }

    private static NativeImage computeNativeImage(byte[] bytes) {
        try {
            return NativeImage.read(bytes);
        } catch (java.io.IOException e) {
            throw new RuntimeException(e);
        }
    }

    public String id_10877() {
        return this.Cls_296;
    }

    public Map getMap2() {
        return this.map2;
    }

    public String getText() {
        return this.text;
    }
}
