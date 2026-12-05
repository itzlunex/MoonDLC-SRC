package us.movy.moondlc.mixin.accessors;

import java.util.Map;
import java.util.UUID;
import net.minecraft.class_345;
import org.spongepowered.asm.mixin.gen.Accessor;

public interface BossBarHudAccessor {
    @Accessor("bossBars")
    Map<UUID, class_345> getBossBars();
}
