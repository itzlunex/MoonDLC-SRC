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

@ModuleInfo(name = "Visual Range", category = ModuleCategory.RENDER, desc = "Renders range circles around selected players")
public class VisualRangeModule extends ModuleBase {
    private final BooleanSetting showSelf = new BooleanSetting(this, "Show Self").defaultValue(false);
    private final BooleanSetting showPlayers = new BooleanSetting(this, "Show Players").defaultValue(true);
    private final BooleanSetting showFriends = new BooleanSetting(this, "Show Friends").defaultValue(false);
    private final SliderSetting range = new SliderSetting(this, "Range")
        .min(1.0F)
        .max(8.0F)
        .step(0.1F)
        .defaultValue(3.0F);
    private final SliderSetting lineWidth = new SliderSetting(this, "Line Width")
        .min(0.0F)
        .max(6.0F)
        .step(0.25F)
        .defaultValue(2.0F);
    private final SliderSetting fillAlpha = new SliderSetting(this, "Fill Alpha")
        .min(0.0F)
        .max(160.0F)
        .step(5.0F)
        .defaultValue(45.0F);
    private final SliderSetting yOffset = new SliderSetting(this, "YOffset")
        .min(0.0F)
        .max(0.5F)
        .step(0.01F)
        .defaultValue(0.05F);
    private final SliderSetting quality = new SliderSetting(this, "Quality")
        .min(16.0F)
        .max(120.0F)
        .step(4.0F)
        .defaultValue(56.0F);
    private final ColorSetting outsideColor = new ColorSetting(this, "Outside Color")
        .defaultColor(
            new ClientColor(
                255.0F,
                70.0F,
                70.0F,
                210.0F
            )
        );
    private final ColorSetting insideColor = new ColorSetting(this, "Inside Color")
        .defaultColor(
            new ClientColor(
                70.0F,
                255.0F,
                145.0F,
                220.0F
            )
        );
    private final BooleanSetting pulse = new BooleanSetting(this, "Pulse").defaultValue(true);
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private static final int id_9025 = 918085149;
    private static final int id_9026 = -266629092;

    private void onRender3D(Render3DEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (mc.player != null && mc.world != null) {
            if (!(this.lineWidth.getValue() <= 0.0F)) {
                Camera camera = mc.gameRenderer.getCamera();
                Vec3d pos = camera.getPos();
                float delta = event.getTickDelta();
                int quality = Math.round(this.quality.getValue());
                RenderSystem.enableBlend();
                RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE_MINUS_SRC_ALPHA);
                RenderSystem.disableCull();
                RenderSystem.disableDepthTest();
                RenderSystem.depthMask(false);
                RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
                RenderSystem.lineWidth(this.lineWidth.getValue());
                MatrixStack matrices = event.getMatrices();
                Matrix4f positionMatrix = matrices.peek().getPositionMatrix();

                for (PlayerEntity player : mc.world.getPlayers()) {
                    if (this.id_9031(player)) {
                        double x = MathHelper.lerp(delta, player.prevX, player.getX()) - pos.x;
                        double y = MathHelper.lerp(delta, player.prevY, player.getY()) - pos.y + this.yOffset.getValue();
                        double z = MathHelper.lerp(delta, player.prevZ, player.getZ()) - pos.z;
                        boolean var16 = this.id_9032(player);
                        Color color = new Color((var16 ? this.insideColor.getColor() : this.outsideColor.getColor()).toArgb(), true);
                        float var18 = this.range.getValue() + player.getWidth() * 0.5F;
                        if (this.pulse.isEnabled()) {
                            var18 += (float)Math.sin(
                                    (System.currentTimeMillis() + player.getId() * 85L)
                                        / 175.0
                                )
                                * 0.035F;
                        }

                        this.id_9033(positionMatrix, x, y, z, var18, color, quality);
                        this.id_9034(positionMatrix, x, y, z, var18, color, quality);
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

    private boolean id_9031(PlayerEntity player) {
        if (player == null || !player.isAlive() || player.isSpectator()) {
            return false;
        } else if (player == mc.player) {
            return this.showSelf.isEnabled();
        } else {
            return Moondlc.getInstance().getFriendManager().isFriend(player.getName().getString()) ? this.showFriends.isEnabled() : this.showPlayers.isEnabled();
        }
    }

    private boolean Cls_687(PlayerEntity player2, PlayerEntity player, float var3) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        double var4 = player2.getX() - player.getX();
        double var6 = player2.getZ() - player.getZ();
        return var4 * var4 + var6 * var6 <= var3 * var3;
    }

    private boolean id_9032(PlayerEntity player2) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        float var2 = this.range.getValue() + player2.getWidth() * 0.5F;
        if (player2 != mc.player) {
            return this.Cls_687(player2, mc.player, var2);
        }

        for (PlayerEntity player : getPlayers(mc.world)) {
            if (player != mc.player
                && player.isAlive()
                && !player.isSpectator()
                && (Moondlc.getInstance().getFriendManager().isFriend(player.getName().getString()) ? this.showFriends.isEnabled() : this.showPlayers.isEnabled())
                && this.Cls_687(player2, player, var2)) {
                return true;
            }
        }

        return false;
    }

    private void id_9034(Matrix4f matrix, double x2, double y, double z2, float var8, Color color, int quality) {
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.DEBUG_LINE_STRIP, VertexFormats.POSITION_COLOR);

        for (int i = 0; i <= quality; i++) {
            double var13 = 6.283185307179586 * i / quality;
            float x = (float)(x2 + Math.cos(var13) * var8);
            float z = (float)(z2 + Math.sin(var13) * var8);
            buffer.vertex(matrix, x, (float)y, z).color(color.getRGB());
        }

        BufferRenderer.drawWithGlobalProgram(buffer.end());
    }

    private void id_9033(Matrix4f matrix, double x, double y, double z, float var8, Color color2, int quality) {
        int fillAlpha = Math.max(0, Math.min(255, Math.round(this.fillAlpha.getValue())));
        Color color = new Color(color2.getRed(), color2.getGreen(), color2.getBlue(), fillAlpha);
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.TRIANGLE_FAN, VertexFormats.POSITION_COLOR);
        buffer.vertex(matrix, (float)x, (float)y, (float)z).color(color.getRGB());

        for (int i = 0; i <= quality; i++) {
            double var15 = 6.283185307179586 * i / quality;
            float x2 = (float)(x + Math.cos(var15) * var8);
            float z2 = (float)(z + Math.sin(var15) * var8);
            buffer.vertex(matrix, x2, (float)y, z2).color(color.getRGB());
        }

        BufferRenderer.drawWithGlobalProgram(buffer.end());
    }

    private static List<net.minecraft.client.network.AbstractClientPlayerEntity> getPlayers(ClientWorld world) {
        return world.getPlayers();
    }
}
