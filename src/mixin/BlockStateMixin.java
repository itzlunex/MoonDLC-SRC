package us.movy.moondlc.mixin;

import net.minecraft.world.BlockView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.EntityShapeContext;
import net.minecraft.block.AbstractBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import us.m0vy.moondlc.m0vyguard.BlockCollisionShapeEvent;
import us.movy.moondlc.MoondlcClientHooks;

@Mixin(AbstractBlock.AbstractBlockState.class)
public abstract class BlockStateMixin {
    /** Lets modules replace the shape the local player collides with. */
    @Inject(
        method = "getCollisionShape(Lnet/minecraft/world/BlockView;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/ShapeContext;)Lnet/minecraft/util/shape/VoxelShape;",
        at = @At("RETURN"),
        cancellable = true
    )
    private void moondlc$onCollisionShape(BlockView world, BlockPos pos, ShapeContext context, CallbackInfoReturnable<VoxelShape> cir) {
        if (!(context instanceof EntityShapeContext entityContext)) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.player == null || entityContext.getEntity() != client.player) {
            return;
        }
        BlockCollisionShapeEvent event = new BlockCollisionShapeEvent((BlockState)(Object)this, pos, cir.getReturnValue());
        MoondlcClientHooks.post(event);
        if (event.isCancelled()) {
            cir.setReturnValue(VoxelShapes.empty());
        } else if (event.getVoxelShape() != cir.getReturnValue()) {
            cir.setReturnValue(event.getVoxelShape());
        }
    }
}
