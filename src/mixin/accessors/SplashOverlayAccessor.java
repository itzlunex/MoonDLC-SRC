package us.movy.moondlc.mixin.accessors;

import net.minecraft.client.MinecraftClient;
import net.minecraft.resource.ResourceReload;
import org.spongepowered.asm.mixin.gen.Accessor;

public interface SplashOverlayAccessor {
    @Accessor("reloadCompleteTime")
    void setReloadCompleteTime(long var1);

    @Accessor("reloadCompleteTime")
    long getReloadCompleteTime();

    @Accessor("reload")
    ResourceReload getReload();

    @Accessor("client")
    MinecraftClient getClient();
}
