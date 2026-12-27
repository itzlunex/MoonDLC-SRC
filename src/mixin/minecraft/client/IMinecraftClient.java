package us.movy.moondlc.mixin.minecraft.client;

import net.minecraft.client.session.Session;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

public interface IMinecraftClient {
    @Accessor("itemUseCooldown")
    void setUseCooldown(int var1);

    @Accessor("session")
    void setSession(Session var1);

    @Invoker("doItemUse")
    void idoItemUse();
}
