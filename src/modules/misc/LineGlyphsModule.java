package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;

@ModuleInfo(name = "Line Glyphs", category = ModuleCategory.MISC, desc = "Floating angular glyph lines in front of the player")
public class LineGlyphsModule extends ModuleBase {
    private static LineGlyphsModule instance;
    private final SliderSetting count = new SliderSetting(this, "Count")
        .min(10.0F)
        .max(200.0F)
        .step(5.0F)
        .defaultValue(70.0F);
    public final BooleanSetting slowSpeed = new BooleanSetting(this, "Slow Speed").defaultValue(false);
    private final ModeSetting color = new ModeSetting(this, "Color");
    private final ModeOption theme = new ModeOption(this.color, "Theme").select();
    private final ModeOption rainbow = new ModeOption(this.color, "Rainbow");
    private final ModeOption single = new ModeOption(this.color, "Single");
    private final List<LineGlyph> lineGlyphs = new ArrayList<>();
    public final Random random = new Random(93882L);
    private final EventListener<TickEvent> tickListener = this::onTick;
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private static final int id_7766 = 519026664;
    private static final int id_0706 = 1212293091;

    public LineGlyphsModule() {
        instance = this;
    }

    @Override
    public void onEnable() {
        this.lineGlyphs.clear();
    }

    @Override
    public void onDisable() {
        this.lineGlyphs.clear();
    }

    public int[] id_7771() {
        return new int[]{this.random.nextInt(0, 4) * 90, this.random.nextInt(-1, 2) * 90};
    }

    private int[] getValues() {
        double fov = 0.0;
        int var3 = 0;
        int var4 = 0;
        double var5 = 0.0;
        double var7 = 0.0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int[] values = null;

        fov = ((Number)mc.options.getFov().getValue()).doubleValue();
        var3 = Math.round((float)(mc.player.getYaw() - fov * 0.75));
        var4 = Math.round((float)(mc.player.getYaw() + fov * 0.75)) + 1;
        if (var4 <= var3) {
            var4 = var3 + 1;
        }

        var5 = Math.toRadians(this.random.nextInt(var3, var4));
        var7 = this.random.nextInt(6, 24);
        var9 = (int)(-(Math.sin(var5) * var7));
        var10 = this.random.nextInt(0, 12);
        var11 = (int)(Math.cos(var5) * var7);
        Vec3d eyePos = mc.player.getEyePos();
        values = new int[]{(int)eyePos.x + var9, (int)eyePos.y + var10, (int)eyePos.z + var11};
        return values;
    }

    public int[] id_1664(int[] values, int[] values2, int var3) {
        double var4 = 0.0;
        double var6 = 0.0;
        double var8 = 0.0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int[] values3 = null;

        var4 = Math.toRadians(values2[0]);
        var6 = Math.toRadians((double)values2[1]);
        var8 = var3;
        var10 = (int)(Math.sin(var6) * var8);
        if (var6 != 0.0) {
            var8 = 0.0;
        }

        var11 = (int)(-(Math.sin(var4) * var8));
        var12 = (int)(Math.cos(var4) * var8);
        values3 = new int[]{values[0] + var11, values[1] + var10, values[2] + var12};
        return values3;
    }

    private void drawList(MatrixStack matrices, List list, LineGlyph lineGlyph, Vec3d pos, int var5, float width, float var7) {
        if (!(width <= 0.01F)) {
            RenderSystem.lineWidth(width);
            BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.DEBUG_LINE_STRIP, VertexFormats.POSITION_COLOR);
            Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
            int var10 = var5;

            for (int i = 0; i < list.size(); i++) {
                Vec3d position = (Vec3d)list.get(i);
                float var13 = lineGlyph.getAnimation() * (0.25F + (float)i / list.size() / 1.75F) * var7;
                Color color = this.computeColor(var10, var13);
                buffer.vertex(
                        positionMatrix,
                        (float)(position.x - pos.x),
                        (float)(position.y - pos.y),
                        (float)(position.z - pos.z)
                    )
                    .color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
                var10 += 180;
            }

            BuiltBuffer endNullable = buffer.endNullable();
            if (endNullable != null) {
                BufferRenderer.drawWithGlobalProgram(endNullable);
            }
        }
    }

    private Color computeColor(int var1, float var2) {
        String name = this.color.getSelected().getName();
        byte var5 = -1;
        switch (name.hashCode()) {
            case -1818398616:
                if (name.equals("Single")) {
                    var5 = 1;
                }
                break;
            case -1656737386:
                if (name.equals("Rainbow")) {
                    var5 = 0;
                }
        }
        Color color = switch (var5) {
            case 0 -> {
                float var6 = ((float)System.currentTimeMillis() / 20.0F + var1 * 2.0F)
                    % 360.0F
                    / 360.0F;
                yield Color.getHSBColor(var6, 1.0F, 1.0F);
            }
            case 1 -> ThemeColorUtil.getThemeColor();
            default -> ThemeColorUtil.getCycledColor(var1);
        };
        int var9 = Math.max(0, Math.min(255, (int)(var2 * 255.0F)));
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), var9);
    }

    private void id_7786() {
        if (mc.player != null && mc.world != null) {
            this.lineGlyphs.removeIf(LineGlyph::isFinished);
            int count = (int)this.count.getCurrentValue();

            while (this.lineGlyphs.size() > count) {
                this.lineGlyphs.removeFirst();
            }

            int var2 = 8;

            while (var2-- > 0 && this.lineGlyphs.size() < count) {
                this.lineGlyphs.add(new LineGlyph(this, this.getValues(), this.random.nextInt(7, 13)));
            }

            this.lineGlyphs.forEach(LineGlyph::Cls_073);
        } else {
            this.lineGlyphs.clear();
        }
    }

    private void drawList(MatrixStack matrices, float tickDelta) {
        if (!this.lineGlyphs.isEmpty() && mc.gameRenderer != null) {
            Vec3d pos = mc.gameRenderer.getCamera().getPos();
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
            RenderSystem.disableCull();
            RenderSystem.disableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
            int var4 = 0;

            for (LineGlyph lineGlyph : this.lineGlyphs) {
                List list = lineGlyph.id_7788(tickDelta);
                if (list.size() < 2) {
                    var4++;
                } else {
                    float width = this.getLineWidth(lineGlyph, pos);
                    this.drawList(matrices, list, lineGlyph, pos, var4, width * 3.0F, 0.35F);
                    this.drawList(matrices, list, lineGlyph, pos, var4, width, 1.0F);
                    var4++;
                }
            }

            RenderSystem.lineWidth(1.0F);
            RenderSystem.depthMask(true);
            RenderSystem.enableDepthTest();
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
            RenderSystem.defaultBlendFunc();
        }
    }

    private void onRender3D(Render3DEvent event) {
        this.drawList(event.getMatrices(), event.getTickDelta());
    }

    private void onTick(TickEvent event) {
        this.id_7786();
    }

    private float getLineWidth(LineGlyph lineGlyph, Vec3d pos) {
        double var5 = 0.0;
        float var7 = 0.0F;
        float var8 = 0.0F;

        if (lineGlyph.list.isEmpty()) {
            var8 = 1.0F;
        } else {
            int[] values = (int[])lineGlyph.list.getFirst();
            Vec3d position = new Vec3d(values[0], values[1], values[2]);
            var5 = pos.distanceTo(position);
            var7 = (float)Math.max(0.0, Math.min(1.0, 1.0 - var5 / 20.0));
            var8 = 0.15F + 2.85F * var7;
        }

        return var8;
    }

    public int[] id_7791(int[] values) {
        int value = values[0];
        int value2 = values[1];
        int value22 = value2;

        for (int i = 150; i > 0 && Math.abs(value22 - value2) != 90; i--) {
            value22 = this.random.nextInt(-2, 2) * 90;
        }

        int value3 = value;

        for (int i = 5; i > 0 && Math.abs(value3 - value) != 90; i--) {
            value3 = this.random.nextInt(0, 4) * 90;
        }

        return new int[]{value3, value22};
    }

    public static LineGlyphsModule getInstance() {
        return instance;
    }
}
