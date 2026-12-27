package us.movy.moondlc.mixin.accessors;

import net.minecraft.client.network.PlayerListEntry;
import org.spongepowered.asm.mixin.gen.Invoker;

public interface AbstractClientPlayerEntityAccessor {
    @Invoker("getPlayerListEntry")
    PlayerListEntry invokeGetPlayerListEntry();
}
