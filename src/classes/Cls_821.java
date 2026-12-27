package us.m0vy.moondlc.m0vyguard;

import net.fabricmc.loader.api.FabricLoader;
import us.movy.moondlc.Moondlc;

public class Cls_821 implements Cls_412 {
    private boolean id_7300 = false;
    private boolean id_8646;
    private final Cls_255<Cls_063> id_4857 = this::id_11605;
    private final Cls_255<Cls_024> id_11606 = this::id_3029;
    private static final int id_11607 = -692693910;
    private static final int id_9941 = -1803773389;

    public Cls_821() {
        Moondlc.getInstance().getEventManager().id_3618(this);
    }

    private void id_3029(Cls_024 var1) {
        if (this.id_8646) {
            if (!this.id_7300) {
                if (mc.player != null) {
                    if (mc.player.age > (100)) {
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

    private void id_11605(Cls_063 var1) {
        this.id_8646 = true;
        this.id_7300 = false;
    }
}
