package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;

public final class Cls_803 {
    private final String id_2255;
    private final long id_6678;
    private final long id_4626;
    private final String id_4370;
    private final String id_8773;
    private final boolean id_11396;
    private final String id_4194;

    public Cls_803(String name, long createdAt, long updatedAt, String serverName, String serverAddress, boolean singleplayer, String serverIconBase64) {
        this.id_2255 = name;
        this.id_6678 = createdAt;
        this.id_4626 = updatedAt;
        this.id_4370 = serverName;
        this.id_8773 = serverAddress;
        this.id_11396 = singleplayer;
        this.id_4194 = serverIconBase64;
    }



    public String name() {
        return this.id_2255;
    }

    public String serverName() {
        return this.id_4370;
    }

    public long createdAt() {
        return this.id_6678;
    }

    public long updatedAt() {
        return this.id_4626;
    }

    public String serverAddress() {
        return this.id_8773;
    }

    public boolean singleplayer() {
        return this.id_11396;
    }

    public String serverIconBase64() {
        return this.id_4194;
    }
}
