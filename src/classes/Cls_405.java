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

public class Cls_405 extends FeatureRenderer<PlayerEntityRenderState, PlayerEntityModel> {
    public Cls_405(FeatureRendererContext var1) {
        super(var1);
    }

    @Override
    public void render(MatrixStack var1, VertexConsumerProvider var2, int var3, PlayerEntityRenderState var4, float var5, float var6) {
        HatModule var7 = HatModule.id_0170();
        if (var7 != null && var7.id_0007()) {
            if (var7.type.id_0172(var7.chinaHat)) {
                if (this.shouldRender(var7, var4)) {
                    MinecraftClient var8 = MinecraftClient.getInstance();
                    PlayerEntityModel var9 = (PlayerEntityModel)this.getContextModel();
                    var1.push();
                    var9.head.rotate(var1);
                    boolean var11 = (var8.world != null ? var8.world.getEntityById(var4.id) : null) instanceof PlayerEntity var12
                        && !var12.getInventory().getStack(39).isEmpty();
                    float var39 = var11 ? 0.48F : 0.45F;
                    var1.translate(0.0F, -var39, 0.0F);
                    var1.multiply(RotationAxis.NEGATIVE_Z.rotationDegrees(180.0F));
                    var1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(90.0F));
                    Matrix4f var13 = var1.peek().getPositionMatrix();
                    VertexConsumer var14 = var2.getBuffer(RenderLayer.getDebugQuads());
                    long var15 = System.currentTimeMillis();
                    int var17 = var7.color1.id_0337().Cls_623();
                    int var18 = var7.color2.id_0337().Cls_623();
                    float var19 = var7.scale.id_0175();
                    float var20 = var7.range.id_0175();
                    int var21 = withAlpha(var17, var20);
                    int var22 = withAlpha(var18, var20);
                    double var23 = var4.width * var19;
                    if (var23 <= 0.01) {
                        var23 = 0.6 * var19;
                    }

                    for (int var25 = 0; var25 < 360; var25++) {
                        float var26 = var25 * 0.06981317F;
                        float var27 = (var25 + 1) * 0.06981317F;
                        int var28 = var25 * 8;
                        int var29 = getGradientColor(3, var28, var21, var22, var15);
                        float var30 = MathHelper.sin(var26) * (float)var23;
                        float var31 = MathHelper.cos(var26) * (float)var23;
                        float var32 = MathHelper.sin(var27) * (float)var23;
                        float var33 = MathHelper.cos(var27) * (float)var23;
                        addVertex(var14, var13, var30, 0.0F, var31, var29);
                        addVertex(var14, var13, var32, 0.0F, var33, var29);
                        addVertex(var14, var13, 0.0F, 0.3F * var19, 0.0F, var21);
                        addVertex(var14, var13, 0.0F, 0.3F * var19, 0.0F, var21);
                    }

                    float var40 = (float)var23 + 0.01F * var19;
                    float var41 = (float)var23 - 0.01F * var19;
                    float var42 = MathHelper.sin(0.0F) * var40;
                    float var43 = MathHelper.cos(0.0F) * var40;
                    float var44 = MathHelper.sin(0.0F) * var41;
                    float var45 = MathHelper.cos(0.0F) * var41;

                    for (int var46 = 1; var46 <= 180; var46++) {
                        float var47 = var46 * 0.06981317F;
                        int var48 = (var46 - 1) * 8;
                        int var34 = getGradientColor(3, var48, var21, var22, var15);
                        float var35 = MathHelper.sin(var47) * var40;
                        float var36 = MathHelper.cos(var47) * var40;
                        float var37 = MathHelper.sin(var47) * var41;
                        float var38 = MathHelper.cos(var47) * var41;
                        addVertex(var14, var13, var42, -0.01F * var19, var43, var34);
                        addVertex(var14, var13, var42, 0.0F, var43, var34);
                        addVertex(var14, var13, var35, 0.0F, var36, var34);
                        addVertex(var14, var13, var35, -0.01F * var19, var36, var34);
                        addVertex(var14, var13, var44, 0.0F, var45, var34);
                        addVertex(var14, var13, var37, 0.0F, var38, var34);
                        addVertex(var14, var13, var35, 0.0F, var36, var34);
                        addVertex(var14, var13, var42, 0.0F, var43, var34);
                        var42 = var35;
                        var43 = var36;
                        var44 = var37;
                        var45 = var38;
                    }

                    var1.pop();
                }
            }
        }
    }

    private static int getGradientColor(int var0, int var1, int var2, int var3, long var4) {
        float var6 = (float)((var1 + var4 / (10L)) % (360L));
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
        return blendColors(var2, var3, var8);
    }

    private static int eykdfcqaqybq0z(int var0) {
        return Integer.reverse(var0);
    }

    private static int blendColors(int var0, int var1, float var2) {
        int var3 = var0 >> 24 & 255;
        int var4 = var0 >> 16 & 255;
        int var5 = var0 >> (8) & (zb1yvv9f7(509502063) ^ -163153273);
        int var6 = var0 & 255;
        int var7 = var1 >> (24) & 255;
        int var8 = var1 >> 16 & 255;
        int var9 = var1 >> 8 & 255;
        int var10 = var1 & 255;
        int var11 = (int)(var3 + (var7 - var3) * var2);
        int var12 = (int)(var4 + (var8 - var4) * var2);
        int var13 = (int)(var5 + (var9 - var5) * var2);
        int var14 = (int)(var6 + (var10 - var6) * var2);
        return var11 << 24 | var12 << (16) | var13 << 8 | var14;
    }

    private static int fvhji901yit(float var0) {
        return Math.round(var0);
    }

    private boolean shouldRender(HatModule var1, PlayerEntityRenderState var2) {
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

    private static int withAlpha(int var0, float var1) {
        int var2 = MathHelper.clamp(
            fvhji901yit((var0 >>> 24 & (eykdfcqaqybq0z(837638372) ^ 656062323)) * MathHelper.clamp(var1, 0.0F, 1.0F)),
            0,
            255
        );
        return var2 << 24 | var0 & 16777215;
    }

    private static void addVertex(VertexConsumer var0, Matrix4f var1, float var2, float var3, float var4, int var5) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        int var6 = var5 >> 16 & 255;
        int var7 = var5 >> (8) & 255;
        int var8 = var5 & (255);
        int var9 = var5 >> 24 & (255);
        var0.vertex(var1, var2, var3, var4).color(var6, var7, var8, var9);
    }

    private static int zb1yvv9f7(int var0) {
        return Integer.reverse(var0);
    }

    private static String[] eyp40qcsh(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
