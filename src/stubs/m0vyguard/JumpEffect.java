package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.BuiltBuffer;
import org.joml.Matrix4f;

public class JumpEffect {
    public final JumpEffectModule owner;
    public final BlockPos pos;
    public final long time;

    public JumpEffect(JumpEffectModule owner, BlockPos pos, long time) {
        this.owner = owner;
        this.pos = pos;
        this.time = time;
    }

    public boolean id_11706() {
        return System.currentTimeMillis() - this.time > 2000L;
    }

    public void render(Render3DEvent event) {
        if (event == null || this.pos == null) {
            return;
        }
        float progress = (System.currentTimeMillis() - this.time) / 2000.0F;
        if (progress < 0.0F || progress >= 1.0F) {
            return;
        }

        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.gameRenderer == null || mc.gameRenderer.getCamera() == null) {
            return;
        }

        Vec3d cam = mc.gameRenderer.getCamera().getPos();
        float ease = 1.0F - (1.0F - progress) * (1.0F - progress);
        float alpha = (1.0F - progress) * 0.75F;
        float expand = ease * 0.45F;

        ClientColor themeColor = ThemeColorSetting.AutoToolModule();
        int r = themeColor != null ? (int) themeColor.getRed() : 140;
        int g = themeColor != null ? (int) themeColor.getGreen() : 200;
        int b = themeColor != null ? (int) themeColor.getBlue() : 255;
        int fillA = Math.max(0, Math.min(255, (int) (alpha * 90.0F)));
        int lineA = Math.max(0, Math.min(255, (int) (alpha * 255.0F)));

        double x1 = this.pos.getX() - expand - cam.x;
        double y = this.pos.getY() + 1.01 + ease * 0.15 - cam.y;
        double z1 = this.pos.getZ() - expand - cam.z;
        double x2 = this.pos.getX() + 1.0 + expand - cam.x;
        double z2 = this.pos.getZ() + 1.0 + expand - cam.z;

        MatrixStack matrices = event.getMatrices();
        Matrix4f mat = matrices.peek().getPositionMatrix();

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.depthMask(false);
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);

        BufferBuilder fill = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        fill.vertex(mat, (float) x1, (float) y, (float) z1).color(r, g, b, fillA);
        fill.vertex(mat, (float) x2, (float) y, (float) z1).color(r, g, b, fillA);
        fill.vertex(mat, (float) x2, (float) y, (float) z2).color(r, g, b, fillA);
        fill.vertex(mat, (float) x1, (float) y, (float) z2).color(r, g, b, fillA);
        BuiltBuffer builtFill = fill.endNullable();
        if (builtFill != null) {
            BufferRenderer.drawWithGlobalProgram(builtFill);
        }

        RenderSystem.lineWidth(2.0F);
        BufferBuilder lines = Tessellator.getInstance().begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);
        lines.vertex(mat, (float) x1, (float) y, (float) z1).color(r, g, b, lineA);
        lines.vertex(mat, (float) x2, (float) y, (float) z1).color(r, g, b, lineA);
        lines.vertex(mat, (float) x2, (float) y, (float) z1).color(r, g, b, lineA);
        lines.vertex(mat, (float) x2, (float) y, (float) z2).color(r, g, b, lineA);
        lines.vertex(mat, (float) x2, (float) y, (float) z2).color(r, g, b, lineA);
        lines.vertex(mat, (float) x1, (float) y, (float) z2).color(r, g, b, lineA);
        lines.vertex(mat, (float) x1, (float) y, (float) z2).color(r, g, b, lineA);
        lines.vertex(mat, (float) x1, (float) y, (float) z1).color(r, g, b, lineA);
        BuiltBuffer builtLines = lines.endNullable();
        if (builtLines != null) {
            BufferRenderer.drawWithGlobalProgram(builtLines);
        }

        RenderSystem.lineWidth(1.0F);
        RenderSystem.depthMask(true);
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }
}
