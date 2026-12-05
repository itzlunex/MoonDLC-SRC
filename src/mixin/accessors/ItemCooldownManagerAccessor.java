package us.movy.moondlc.mixin.accessors;

import java.util.Map;
import org.spongepowered.asm.mixin.gen.Accessor;

public interface ItemCooldownManagerAccessor {
    @Accessor("entries")
    Map<?, ?> getEntries();

    @Accessor("tick")
    int getTick();
}
