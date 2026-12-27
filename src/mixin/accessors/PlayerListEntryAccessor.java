package us.movy.moondlc.mixin.accessors;

import com.mojang.authlib.GameProfile;
import java.util.function.Supplier;
import net.minecraft.client.util.SkinTextures;

public interface PlayerListEntryAccessor {
    static Supplier<SkinTextures> callTexturesSupplier(GameProfile profile) {
        return () -> null;
    }
}
