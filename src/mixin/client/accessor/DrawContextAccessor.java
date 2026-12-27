package us.movy.moondlc.mixin.client.accessor;

import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import org.spongepowered.asm.mixin.gen.Accessor;

public interface DrawContextAccessor {
    @Accessor("vertexConsumers")
    Immediate getVertexConsumers();

    @Accessor("itemRenderState")
    ItemRenderState getItemRenderState();
}
