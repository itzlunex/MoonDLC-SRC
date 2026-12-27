package us.m0vy.moondlc.m0vyguard;

import dev.redstones.mediaplayerinfo.IMediaSession;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import us.movy.moondlc.Moondlc;

public class Cls_771 {
    public String id_6007;
    public String id_2834;
    public IMediaSession id_6003;

    public Cls_771() {
    }

    public AbstractTexture id_6006() {
        Cls_751 var1 = Moondlc.getInstance().getMusicTracker();
        if (var1 != null) {
            Identifier var2 = var1.Cls_107();
            if (var2 != null) {
                return MinecraftClient.getInstance().getTextureManager().getTexture(var2);
            }
        }

        return null;
    }
}
