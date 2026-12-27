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

    private static String id_3456(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 461725135 ^ var2 - var5) + id_9941, 15) ^ id_11607 + var5 * -1953464359);
        }

        return new String(var4);
    }

    private void id_3029(Cls_024 var1) {
        if (this.id_8646) {
            if (!this.id_7300) {
                if (mc.field_1724 != null) {
                    if (mc.field_1724.field_6012 > (100)) {
                        if (mc.method_1558() != null) {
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

    private static String[] q3phssney(String var0) {
        return var0.split("\u0003\u001a", -1);
    }
}
