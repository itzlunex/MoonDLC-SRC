package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import us.movy.moondlc.Moondlc;

public class Cls_006 extends FeatureRenderer {
    private final Cls_572 id_0168 = new Cls_572();
    private static final Identifier id_0169 = Identifier.of("moondlc", "textures/m0vy/santa_hat.png");

    public Cls_006(FeatureRendererContext var1) {
        super(var1);
    }

    @Override
    public void render(MatrixStack var1, VertexConsumerProvider var2, int var3, EntityRenderState var4, float var5, float var6) {
        if (!(var4 instanceof PlayerEntityRenderState state)) return;
        HatModule var7 = HatModule.getInstance();
        if (var7 != null && var7.id_0007()) {
            if (var7.type.id_0172(var7.santaHat)) {
                if (this.shouldRenderHat(var7, state)) {
                    var1.push();
                    PlayerEntityModel var8 = (PlayerEntityModel)this.getContextModel();
                    var8.head.rotate(var1);
                    float var9 = var7.scale.id_0175();
                    var1.scale(var9, -var9, var9);
                    this.id_0168.id_0176(var1, var2, var3, id_0169);
                    var1.pop();
                }
            }
        }
    }

    private boolean shouldRenderHat(HatModule var1, PlayerEntityRenderState var2) {
        MinecraftClient var3 = MinecraftClient.getInstance();
        if (var3.player != null && var3.world != null) {
            if (var2.id != var3.player.getId()) {
                Entity var4 = var3.world.getEntityById(var2.id);
                if (var4 == null) {
                    return false;
                }

                boolean var5 = Moondlc.getInstance().getFriendManager().id_0177(var4.getName().getString());
                return var5 ? var1.onFriends.id_0179() : var1.onPlayers.id_0179();
            } else {
                return var1.onSelf.id_0179() && !var3.options.getPerspective().isFirstPerson();
            }
        } else {
            return false;
        }
    }
}
