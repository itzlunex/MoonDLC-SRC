package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.List;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Visual Range", category = ModuleCategory.Cls_213, desc = "Renders range circles around selected players")
public class VisualRangeModule extends ModuleBase {
    private final Cls_214 DamageMarkersModule = new Cls_214(this, "Show Self").id_0305(false);
    private final Cls_214 id_9021 = new Cls_214(this, "Show Players").id_0305(true);
    private final Cls_214 id_4339 = new Cls_214(this, "Show Friends").id_0305(false);
    private final Cls_366 id_8995 = new Cls_366(this, "Range")
        .id_0154(1.0F)
        .id_0155(8.0F)
        .id_0156(0.1F)
        .id_0157(3.0F);
    private final Cls_366 id_9022 = new Cls_366(this, "Line Width")
        .id_0154(0.0F)
        .id_0155(6.0F)
        .id_0156(0.25F)
        .id_0157(2.0F);
    private final Cls_366 id_9023 = new Cls_366(this, "Fill Alpha")
        .id_0154(0.0F)
        .id_0155(160.0F)
        .id_0156(5.0F)
        .id_0157(45.0F);
    private final Cls_366 HUDModule = new Cls_366(this, "YOffset")
        .id_0154(0.0F)
        .id_0155(0.5F)
        .id_0156(0.01F)
        .id_0157(0.05F);
    private final Cls_366 id_9024 = new Cls_366(this, "Quality")
        .id_0154(16.0F)
        .id_0155(120.0F)
        .id_0156(4.0F)
        .id_0157(56.0F);
    private final Cls_208 id_2945 = new Cls_208(this, "Outside Color")
        .id_0303(
            new Cls_349(
                255.0F,
                70.0F,
                70.0F,
                210.0F
            )
        );
    private final Cls_208 Cls_048 = new Cls_208(this, "Inside Color")
        .id_0303(
            new Cls_349(
                70.0F,
                255.0F,
                145.0F,
                220.0F
            )
        );
    private final Cls_214 id_8414 = new Cls_214(this, "Pulse").id_0305(true);
    private final Cls_255<Cls_657> id_5545 = this::id_2759;
    private static final int id_9025 = 918085149;
    private static final int id_9026 = -266629092;

    private void id_2759(Cls_657 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.player != null && mc.world != null) {
            if (!(this.id_9022.id_0175() <= 0.0F)) {
                Camera var2 = mc.gameRenderer.getCamera();
                Vec3d var3 = var2.getPos();
                float var4 = var1.id_0333();
                int var5 = Math.round(this.id_9024.id_0175());
                RenderSystem.enableBlend();
                RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE_MINUS_SRC_ALPHA);
                RenderSystem.disableCull();
                RenderSystem.disableDepthTest();
                RenderSystem.depthMask(false);
                RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
                RenderSystem.lineWidth(this.id_9022.id_0175());
                MatrixStack var6 = var1.id_0335();
                Matrix4f var7 = var6.peek().getPositionMatrix();

                for (PlayerEntity var9 : mc.world.getPlayers()) {
                    if (this.id_9031(var9)) {
                        double var10 = MathHelper.lerp(var4, var9.prevX, var9.getX()) - var3.x;
                        double var12 = MathHelper.lerp(var4, var9.prevY, var9.getY()) - var3.y + this.HUDModule.id_0175();
                        double var14 = MathHelper.lerp(var4, var9.prevZ, var9.getZ()) - var3.z;
                        boolean var16 = this.id_9032(var9);
                        Color var17 = new Color((var16 ? this.Cls_048.id_0337() : this.id_2945.id_0337()).Cls_623(), true);
                        float var18 = this.id_8995.id_0175() + var9.getWidth() * 0.5F;
                        if (this.id_8414.id_0179()) {
                            var18 += (float)Math.sin(
                                    (System.currentTimeMillis() + var9.getId() * (85L))
                                        / 175.0
                                )
                                * 0.035F;
                        }

                        this.id_9033(var7, var10, var12, var14, var18, var17, var5);
                        this.id_9034(var7, var10, var12, var14, var18, var17, var5);
                    }
                }

                RenderSystem.lineWidth(1.0F);
                RenderSystem.depthMask(true);
                RenderSystem.enableDepthTest();
                RenderSystem.enableCull();
                RenderSystem.disableBlend();
            }
        }
    }

    private boolean id_9031(PlayerEntity var1) {
        if (var1 == null || !var1.isAlive() || var1.isSpectator()) {
            return false;
        } else if (var1 == mc.player) {
            return this.DamageMarkersModule.id_0179();
        } else {
            return Moondlc.getInstance().getFriendManager().id_0177(var1.getName().getString()) ? this.id_4339.id_0179() : this.id_9021.id_0179();
        }
    }

    private boolean Cls_687(PlayerEntity var1, PlayerEntity var2, float var3) {
        if (id_9037()) {
            throw null;
        }

        double var4 = var1.getX() - var2.getX();
        double var6 = var1.getZ() - var2.getZ();
        return var4 * var4 + var6 * var6 <= var3 * var3;
    }

    private boolean id_9032(PlayerEntity var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        float var2 = id_9038(this.id_8995) + id_9039(var1) * 0.5F;
        if (var1 != mc.player) {
            return this.Cls_687(var1, mc.player, var2);
        }

        for (PlayerEntity var4 : id_9040(mc.world)) {
            if (var4 != mc.player
                && var4.isAlive()
                && !var4.isSpectator()
                && (id_2418(id_9041(id_9042()), var4.getName().getString()) ? id_9043(this.id_4339) : id_9044(this.id_9021))
                && this.Cls_687(var1, var4, var2)) {
                return true;
            }
        }

        return false;
    }

    private void id_9034(Matrix4f var1, double var2, double var4, double var6, float var8, Color var9, int var10) {
        BufferBuilder var11 = Tessellator.getInstance().begin(DrawMode.DEBUG_LINE_STRIP, VertexFormats.POSITION_COLOR);

        for (int var12 = 0; var12 <= var10; var12++) {
            double var13 = 6.283185307179586 * var12 / var10;
            float var15 = (float)(var2 + Math.cos(var13) * var8);
            float var16 = (float)(var6 + Math.sin(var13) * var8);
            var11.vertex(var1, var15, (float)var4, var16).color(var9.getRGB());
        }

        BufferRenderer.drawWithGlobalProgram(var11.end());
    }

    private static String id_6256(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -667330051) + var5 ^ id_9025, 20) ^ var2 + id_9026);
        }

        return new String(var4);
    }

    private void id_9033(Matrix4f var1, double var2, double var4, double var6, float var8, Color var9, int var10) {
        int var11 = Math.max(0, Math.min(255, Math.round(this.id_9023.id_0175())));
        Color var12 = new Color(var9.getRed(), var9.getGreen(), var9.getBlue(), var11);
        BufferBuilder var13 = Tessellator.getInstance().begin(DrawMode.TRIANGLE_FAN, VertexFormats.POSITION_COLOR);
        var13.vertex(var1, (float)var2, (float)var4, (float)var6).color(var12.getRGB());

        for (int var14 = 0; var14 <= var10; var14++) {
            double var15 = 6.283185307179586 * var14 / var10;
            float var17 = (float)(var2 + Math.cos(var15) * var8);
            float var18 = (float)(var6 + Math.sin(var15) * var8);
            var13.vertex(var1, var17, (float)var4, var18).color(var12.getRGB());
        }

        BufferRenderer.drawWithGlobalProgram(var13.end());
    }

    private static float id_9038(Cls_366 var0) {
        return var0.id_0175();
    }

    private static Moondlc id_9042() {
        return Moondlc.getInstance();
    }

    private static Cls_769 id_9041(Moondlc var0) {
        return var0.getFriendManager();
    }

    private static boolean id_9044(Cls_214 var0) {
        return var0.id_0179();
    }

    private static boolean id_9043(Cls_214 var0) {
        return var0.id_0179();
    }

    private static boolean id_9037() {
        return Cls_834.id_0025();
    }

    private static String[] id_9030(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static List<net.minecraft.client.network.AbstractClientPlayerEntity> id_9040(ClientWorld var0) {
        return var0.getPlayers();
    }

    private static float id_9039(PlayerEntity var0) {
        return var0.getWidth();
    }

    private static boolean id_2418(Cls_769 var0, String var1) {
        return var0.id_0177(var1);
    }
}
