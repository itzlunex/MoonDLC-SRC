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
import us.m0vy.moondlc.m0vyguard.SantaHatFeatureRenderer;
import us.m0vy.moondlc.m0vyguard.CapeAccessoryFeatureRenderer;
import us.m0vy.moondlc.m0vyguard.FreeCamModule;

@Mixin(PlayerEntityRenderer.class)
public abstract class PlayerEntityRendererMixin extends LivingEntityRenderer<AbstractClientPlayerEntity, PlayerEntityRenderState, PlayerEntityModel> {
    protected PlayerEntityRendererMixin(EntityRendererFactory.Context ctx, PlayerEntityModel model, float shadowRadius) {
        super(ctx, model, shadowRadius);
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void moondlc$onInit(EntityRendererFactory.Context ctx, boolean slim, CallbackInfo ci) {
        this.addFeature(new SantaHatFeatureRenderer((FeatureRendererContext<?, ?>) (Object) this));
        this.addFeature(new CapeAccessoryFeatureRenderer((FeatureRendererContext<?, ?>) (Object) this));
    }

    @Inject(method = "updateRenderState", at = @At("TAIL"))
    private void moondlc$onUpdateRenderState(AbstractClientPlayerEntity player, PlayerEntityRenderState state, float tickDelta, CallbackInfo ci) {
        CapesModule capes = CapesModule.getInstance();
        if (capes != null) {
            capes.id_1018(player, state, tickDelta);
        }
        ChamsModule chams = ChamsModule.getInstance();
        if (chams != null) {
            chams.id_6551(player, state);
        }
        FreeCamModule fc = FreeCamModule.getInstance();
        if (fc != null && fc.isEnabled() && player == MinecraftClient.getInstance().player) {
            state.yawDegrees = fc.getYaw2();
            state.pitch = 0.0F;
            state.deathTime = fc.getPitch2();
        }
    }
}
