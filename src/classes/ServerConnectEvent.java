package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.network.CookieStorage;

public class ServerConnectEvent extends Event {
    private final ServerAddress serverAddress;
    private final ServerInfo serverInfo;
    private final CookieStorage cookieStorage;

    public ServerConnectEvent(ServerAddress address, ServerInfo info, CookieStorage cookies) {
        this.serverAddress = address;
        this.serverInfo = info;
        this.cookieStorage = cookies;
    }

    public ServerInfo getServerInfo() {
        return this.serverInfo;
    }

    public CookieStorage getCookieStorage() {
        return this.cookieStorage;
    }

    public ServerAddress getServerAddress() {
        return this.serverAddress;
    }
}
