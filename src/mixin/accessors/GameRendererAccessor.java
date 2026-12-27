package us.movy.moondlc.mixin.accessors;

import net.minecraft.client.render.Camera;
import net.minecraft.client.render.BufferBuilderStorage;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.LightmapTextureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(GameRenderer.class)
public interface GameRendererAccessor {
    @Accessor("buffers")
    BufferBuilderStorage buffers();

    @Accessor("lightmapTextureManager")
    LightmapTextureManager lightmapTextureManager();

    @Invoker("getFov")
    float callGetFov(Camera camera, float tickDelta, boolean var3);
}
