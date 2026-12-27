package us.movy.moondlc.mixin;

import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.CapesModule;
import us.m0vy.moondlc.m0vyguard.ChamsModule;
import us.m0vy.moondlc.m0vyguard.Cls_006;
import us.m0vy.moondlc.m0vyguard.Cls_405;
import us.m0vy.moondlc.m0vyguard.FreeCamModule;

@Mixin(PlayerEntityRenderer.class)
public abstract class PlayerEntityRendererMixin extends LivingEntityRenderer<AbstractClientPlayerEntity, PlayerEntityRenderState, PlayerEntityModel> {
    protected PlayerEntityRendererMixin(EntityRendererFactory.Context ctx, PlayerEntityModel model, float shadowRadius) {
        super(ctx, model, shadowRadius);
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void moondlc$onInit(EntityRendererFactory.Context ctx, boolean slim, CallbackInfo ci) {
        this.addFeature(new Cls_006((FeatureRendererContext<?, ?>) (Object) this));
        this.addFeature(new Cls_405((FeatureRendererContext<?, ?>) (Object) this));
    }

    @Inject(method = "updateRenderState", at = @At("TAIL"))
    private void moondlc$onUpdateRenderState(AbstractClientPlayerEntity player, PlayerEntityRenderState state, float tickDelta, CallbackInfo ci) {
        CapesModule capes = CapesModule.id_2331();
        if (capes != null) {
            capes.id_1018(player, state, tickDelta);
        }
        ChamsModule chams = ChamsModule.id_0960();
        if (chams != null) {
            chams.id_6551(player, state);
        }
        FreeCamModule fc = FreeCamModule.id_1990();
        if (fc != null && fc.id_0007() && player == MinecraftClient.getInstance().player) {
            state.yawDegrees = fc.id_2146();
            state.pitch = 0.0F;
            state.deathTime = fc.id_2142();
        }
    }
}
