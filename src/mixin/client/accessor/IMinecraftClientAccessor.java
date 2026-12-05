package us.movy.moondlc.mixin.client.accessor;

import net.minecraft.class_320;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

public interface IMinecraftClientAccessor {
    @Accessor("session")
    @Mutable
    void setSession(class_320 var1);
}
