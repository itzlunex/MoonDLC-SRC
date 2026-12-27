package us.movy.moondlc.mixin.accessors;

import net.minecraft.client.render.RenderLayer.MultiPhase;
import net.minecraft.client.render.RenderLayer.MultiPhaseParameters;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(MultiPhase.class)
public interface MultiPhaseAccessor {
    @Accessor("phases")
    MultiPhaseParameters getPhases();
}
