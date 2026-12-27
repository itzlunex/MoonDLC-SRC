package us.m0vy.moondlc.m0vyguard;

public final class WorldSessionInfo {
    private final String name;
    private final long createdAt;
    private final long updatedAt;
    private final String serverName;
    private final String serverAddress;
    private final boolean singleplayer;
    private final String serverIconBase64;

    public WorldSessionInfo(String name, long createdAt, long updatedAt, String serverName, String serverAddress, boolean singleplayer, String serverIconBase64) {
        this.name = name;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.serverName = serverName;
        this.serverAddress = serverAddress;
        this.singleplayer = singleplayer;
        this.serverIconBase64 = serverIconBase64;
    }

    public String name() {
        return this.name;
    }

    public String serverName() {
        return this.serverName;
    }

    public long createdAt() {
        return this.createdAt;
    }

    public long updatedAt() {
        return this.updatedAt;
    }

    public String serverAddress() {
        return this.serverAddress;
    }

    public boolean singleplayer() {
        return this.singleplayer;
    }

    public String serverIconBase64() {
        return this.serverIconBase64;
    }
}
