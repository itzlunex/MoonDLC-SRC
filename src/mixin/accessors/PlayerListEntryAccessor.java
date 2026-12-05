package us.movy.moondlc.mixin.accessors;

import com.mojang.authlib.GameProfile;
import java.util.function.Supplier;
import net.minecraft.class_8685;

public interface PlayerListEntryAccessor {
    static Supplier<class_8685> callTexturesSupplier(GameProfile profile) {
        return () -> null;
    }
}
