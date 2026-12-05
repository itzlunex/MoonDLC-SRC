package us.movy.moondlc.mixin.accessors;

import net.minecraft.class_310;
import net.minecraft.class_4011;
import org.spongepowered.asm.mixin.gen.Accessor;

public interface SplashOverlayAccessor {
    @Accessor("reloadCompleteTime")
    void setReloadCompleteTime(long var1);

    @Accessor("reloadCompleteTime")
    long getReloadCompleteTime();

    @Accessor("reload")
    class_4011 getReload();

    @Accessor("client")
    class_310 getClient();
}
