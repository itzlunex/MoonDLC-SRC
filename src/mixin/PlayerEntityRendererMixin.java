package us.movy.moondlc.mixin;

import net.minecraft.class_10055;
import net.minecraft.class_1007;
import net.minecraft.class_310;
import net.minecraft.class_3883;
import net.minecraft.class_5617;
import net.minecraft.class_591;
import net.minecraft.class_742;
import net.minecraft.class_922;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import us.m0vy.moondlc.m0vyguard.CapesModule;
import us.m0vy.moondlc.m0vyguard.ChamsModule;
import us.m0vy.moondlc.m0vyguard.Cls_006;
import us.m0vy.moondlc.m0vyguard.Cls_405;
import us.m0vy.moondlc.m0vyguard.FreeCamModule;

@Mixin(class_1007.class)
public abstract class PlayerEntityRendererMixin extends class_922<class_742, class_10055, class_591> {
    protected PlayerEntityRendererMixin(class_5617.class_5618 ctx, class_591 model, float shadowRadius) {
        super(ctx, model, shadowRadius);
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void moondlc$onInit(class_5617.class_5618 ctx, boolean slim, CallbackInfo ci) {
        this.method_4046(new Cls_006((class_3883<?, ?>) (Object) this));
        this.method_4046(new Cls_405((class_3883<?, ?>) (Object) this));
    }

    @Inject(method = "method_62604", at = @At("TAIL"))
    private void moondlc$onUpdateRenderState(class_742 player, class_10055 state, float tickDelta, CallbackInfo ci) {
        CapesModule capes = CapesModule.id_2331();
        if (capes != null) {
            capes.id_1018(player, state, tickDelta);
        }
        ChamsModule chams = ChamsModule.id_0960();
        if (chams != null) {
            chams.id_6551(player, state);
        }
        FreeCamModule fc = FreeCamModule.id_1990();
        if (fc != null && fc.id_0007() && player == class_310.method_1551().field_1724) {
            state.field_53447 = fc.id_2146();
            state.field_53448 = 0.0F;
            state.field_53449 = fc.id_2142();
        }
    }
}
