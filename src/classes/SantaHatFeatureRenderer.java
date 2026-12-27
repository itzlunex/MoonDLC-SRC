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

public class SantaHatFeatureRenderer extends FeatureRenderer {
    private final SantaHatModel santaHatModel = new SantaHatModel();
    private static final Identifier SANTA_HAT_TEXTURE = Identifier.of("moondlc", "textures/m0vy/santa_hat.png");

    public SantaHatFeatureRenderer(FeatureRendererContext context) {
        super(context);
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider vertexConsumerProvider, int light, EntityRenderState entityRenderState, float var5, float var6) {
        if (!(entityRenderState instanceof PlayerEntityRenderState state)) return;
        HatModule hatModule = HatModule.getInstance();
        if (hatModule != null && hatModule.isEnabled()) {
            if (hatModule.type.isSelected(hatModule.santaHat)) {
                if (this.shouldRenderHat(hatModule, state)) {
                    matrices.push();
                    PlayerEntityModel contextModel = (PlayerEntityModel)this.getContextModel();
                    contextModel.head.rotate(matrices);
                    float scale = hatModule.scale.getValue();
                    matrices.scale(scale, -scale, scale);
                    this.santaHatModel.drawVertexConsumerProvider(matrices, vertexConsumerProvider, light, SANTA_HAT_TEXTURE);
                    matrices.pop();
                }
            }
        }
    }

    private boolean shouldRenderHat(HatModule hatModule, PlayerEntityRenderState state) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null && client.world != null) {
            if (state.id != client.player.getId()) {
                Entity entityById = client.world.getEntityById(state.id);
                if (entityById == null) {
                    return false;
                }

                boolean friend = Moondlc.getInstance().getFriendManager().isFriend(entityById.getName().getString());
                return friend ? hatModule.onFriends.isEnabled() : hatModule.onPlayers.isEnabled();
            } else {
                return hatModule.onSelf.isEnabled() && !client.options.getPerspective().isFirstPerson();
            }
        } else {
            return false;
        }
    }
}
