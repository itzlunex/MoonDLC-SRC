package us.movy.moondlc.mixin.client.accessor;

import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import org.spongepowered.asm.mixin.gen.Accessor;

public interface IDrawContextVertexConsumerAccessor {
    @Accessor("vertexConsumers")
    Immediate getVertexConsumers();
}
