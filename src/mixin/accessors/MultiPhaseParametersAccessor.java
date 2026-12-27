package us.movy.moondlc.mixin.accessors;

import net.minecraft.client.render.RenderLayer.MultiPhaseParameters;
import net.minecraft.client.render.RenderPhase.TextureBase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(MultiPhaseParameters.class)
public interface MultiPhaseParametersAccessor {
    @Accessor("texture")
    TextureBase getTexture();
}
