package us.movy.moondlc.mixin.client.accessor;

import net.minecraft.class_10444;
import net.minecraft.class_4597.class_4598;
import org.spongepowered.asm.mixin.gen.Accessor;

public interface DrawContextAccessor {
    @Accessor("vertexConsumers")
    class_4598 getVertexConsumers();

    @Accessor("itemRenderState")
    class_10444 getItemRenderState();
}
