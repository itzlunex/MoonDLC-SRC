package us.movy.moondlc.mixin.client.accessor;

import net.minecraft.client.session.Session;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

public interface IMinecraftClientAccessor {
    @Accessor("session")
    @Mutable
    void setSession(Session session);
}
