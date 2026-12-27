package us.m0vy.moondlc.m0vyguard;

import net.fabricmc.loader.api.FabricLoader;
import us.movy.moondlc.Moondlc;

public class ServerConnectionHandler implements ClientAccess {
    private boolean id_7300 = false;
    private boolean id_8646;
    private final EventListener<ServerConnectEvent> serverConnectListener = this::onServerConnect;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int id_11607 = -692693910;
    private static final int id_9941 = -1803773389;

    public ServerConnectionHandler() {
        Moondlc.getInstance().getEventManager().register(this);
    }

    private void onTick(TickEvent event) {
        if (this.id_8646) {
            if (!this.id_7300) {
                if (mc.player != null) {
                    if (mc.player.age > 100) {
                        if (mc.getCurrentServerEntry() != null) {
                            if (!FabricLoader.getInstance().isModLoaded("viafabricplus")) {
                            }
                        }
                    }
                }
            } else {
                return;
            }
        }
    }

    private void onServerConnect(ServerConnectEvent event) {
        this.id_8646 = true;
        this.id_7300 = false;
    }
}
