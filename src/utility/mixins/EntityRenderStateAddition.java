package us.movy.moondlc.utility.mixins;

import net.minecraft.entity.Entity;

public interface EntityRenderStateAddition {
    void moondlc$setEntity(Entity entity);

    Entity moondlc$getEntity();
}
