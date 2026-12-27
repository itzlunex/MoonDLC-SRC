package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

public class CapeAccessoryFeatureRenderer extends FeatureRenderer<PlayerEntityRenderState, PlayerEntityModel> {
    public CapeAccessoryFeatureRenderer(FeatureRendererContext context) {
        super(context);
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider vertexConsumerProvider, int var3, PlayerEntityRenderState playerEntityRenderState, float var5, float var6) {
        HatModule hatModule = HatModule.id_0170();
        if (hatModule != null && hatModule.isEnabled()) {
            if (hatModule.type.isSelected(hatModule.chinaHat)) {
                if (this.shouldRender(hatModule, playerEntityRenderState)) {
                    MinecraftClient client = MinecraftClient.getInstance();
                    PlayerEntityModel contextModel = (PlayerEntityModel)this.getContextModel();
                    matrices.push();
                    contextModel.head.rotate(matrices);
                    boolean var11 = (client.world != null ? client.world.getEntityById(playerEntityRenderState.id) : null) instanceof PlayerEntity player
                        && !player.getInventory().getStack(39).isEmpty();
                    float var39 = var11 ? 0.48F : 0.45F;
                    matrices.translate(0.0F, -var39, 0.0F);
                    matrices.multiply(RotationAxis.NEGATIVE_Z.rotationDegrees(180.0F));
                    matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(90.0F));
                    Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
                    VertexConsumer buffer = vertexConsumerProvider.getBuffer(RenderLayer.getDebugQuads());
                    long now = System.currentTimeMillis();
                    int color = hatModule.color1.getColor().toArgb();
                    int color2 = hatModule.color2.getColor().toArgb();
                    float scale = hatModule.scale.getValue();
                    float range = hatModule.range.getValue();
                    int gradientColor2 = withAlpha(color, range);
                    int var22 = withAlpha(color2, range);
                    double var23 = playerEntityRenderState.width * scale;
                    if (var23 <= 0.01) {
                        var23 = 0.6 * scale;
                    }

                    for (int i = 0; i < 360; i++) {
                        float value = i * 0.06981317F;
                        float value2 = (i + 1) * 0.06981317F;
                        int var28 = i * 8;
                        int gradientColor = getGradientColor(3, var28, gradientColor2, var22, now);
                        float x = MathHelper.sin(value) * (float)var23;
                        float z = MathHelper.cos(value) * (float)var23;
                        float x2 = MathHelper.sin(value2) * (float)var23;
                        float z2 = MathHelper.cos(value2) * (float)var23;
                        addVertex(buffer, positionMatrix, x, 0.0F, z, gradientColor);
                        addVertex(buffer, positionMatrix, x2, 0.0F, z2, gradientColor);
                        addVertex(buffer, positionMatrix, 0.0F, 0.3F * scale, 0.0F, gradientColor2);
                        addVertex(buffer, positionMatrix, 0.0F, 0.3F * scale, 0.0F, gradientColor2);
                    }

                    float var40 = (float)var23 + 0.01F * scale;
                    float var41 = (float)var23 - 0.01F * scale;
                    float x = MathHelper.sin(0.0F) * var40;
                    float z = MathHelper.cos(0.0F) * var40;
                    float x3 = MathHelper.sin(0.0F) * var41;
                    float z3 = MathHelper.cos(0.0F) * var41;

                    for (int i = 1; i <= 180; i++) {
                        float value = i * 0.06981317F;
                        int var48 = (i - 1) * 8;
                        int gradientColor = getGradientColor(3, var48, gradientColor2, var22, now);
                        float x2 = MathHelper.sin(value) * var40;
                        float z2 = MathHelper.cos(value) * var40;
                        float x4 = MathHelper.sin(value) * var41;
                        float z4 = MathHelper.cos(value) * var41;
                        addVertex(buffer, positionMatrix, x, -0.01F * scale, z, gradientColor);
                        addVertex(buffer, positionMatrix, x, 0.0F, z, gradientColor);
                        addVertex(buffer, positionMatrix, x2, 0.0F, z2, gradientColor);
                        addVertex(buffer, positionMatrix, x2, -0.01F * scale, z2, gradientColor);
                        addVertex(buffer, positionMatrix, x3, 0.0F, z3, gradientColor);
                        addVertex(buffer, positionMatrix, x4, 0.0F, z4, gradientColor);
                        addVertex(buffer, positionMatrix, x2, 0.0F, z2, gradientColor);
                        addVertex(buffer, positionMatrix, x, 0.0F, z, gradientColor);
                        x = x2;
                        z = z2;
                        x3 = x4;
                        z3 = z4;
                    }

                    matrices.pop();
                }
            }
        }
    }

    private static int getGradientColor(int var0, int var1, int gradientColor2, int var3, long now) {
        float var6 = (float)((var1 + now / 10L) % 360L);
        float var7 = var6 / 360.0F;
        float var8 = (float)(
            (
                    Math.sin(
                            var7
                                * 3.141592653589793
                                * 2.0
                                * var0
                        )
                        + 1.0
                )
                / 2.0
        );
        return blendColors(gradientColor2, var3, var8);
    }

    private static int blendColors(int gradientColor2, int var1, float var2) {
        int var3 = gradientColor2 >> 24 & 255;
        int var4 = gradientColor2 >> 16 & 255;
        int var5 = gradientColor2 >> 8 & (255);
        int var6 = gradientColor2 & 255;
        int var7 = var1 >> 24 & 255;
        int var8 = var1 >> 16 & 255;
        int var9 = var1 >> 8 & 255;
        int var10 = var1 & 255;
        int var11 = (int)(var3 + (var7 - var3) * var2);
        int var12 = (int)(var4 + (var8 - var4) * var2);
        int var13 = (int)(var5 + (var9 - var5) * var2);
        int var14 = (int)(var6 + (var10 - var6) * var2);
        return var11 << 24 | var12 << 16 | var13 << 8 | var14;
    }

    private boolean shouldRender(HatModule hatModule, PlayerEntityRenderState playerEntityRenderState) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null && client.world != null) {
            if (playerEntityRenderState.id != client.player.getId()) {
                Entity entityById = client.world.getEntityById(playerEntityRenderState.id);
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

    private static int withAlpha(int color, float value) {
        int var2 = MathHelper.clamp(
            Math.round((color >>> 24 & (255)) * MathHelper.clamp(value, 0.0F, 1.0F)),
            0,
            255
        );
        return var2 << 24 | color & 16777215;
    }

    private static void addVertex(VertexConsumer buffer, Matrix4f matrix, float x, float y, float z, int gradientColor) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        int red = gradientColor >> 16 & 255;
        int green = gradientColor >> 8 & 255;
        int blue = gradientColor & 255;
        int alpha = gradientColor >> 24 & 255;
        buffer.vertex(matrix, x, y, z).color(red, green, blue, alpha);
    }
}
