package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import org.lwjgl.glfw.GLFW;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Click Effect", category = ModuleCategory.RENDER, desc = "Pop animation on left click")
public class ClickEffectModule extends ModuleBase {
    private final ModeSetting mode = new ModeSetting(this, "Mode");
    private final ModeOption circle = new ModeOption(this.mode, "Circle");
    private final ModeOption ring = new ModeOption(this.mode, "Ring");
    private final ModeOption bloom = new ModeOption(this.mode, "Bloom");
    private final SliderSetting size = new SliderSetting(this, "Size")
        .min(5.0F)
        .max(100.0F)
        .step(1.0F)
        .defaultValue(20.0F);
    private final SliderSetting duration = new SliderSetting(this, "Duration")
        .min(200.0F)
        .max(1500.0F)
        .step(50.0F)
        .defaultValue(400.0F);
    private final SliderSetting thickness = new SliderSetting(this, "Thickness", this::id_10837)
        .min(0.5F)
        .max(15.0F)
        .step(0.5F)
        .defaultValue(2.5F);
    private final SliderSetting opacity = new SliderSetting(this, "Opacity")
        .min(50.0F)
        .max(255.0F)
        .step(5.0F)
        .defaultValue(220.0F);
    private final BooleanSetting onAttack = new BooleanSetting(this, "On Attack").defaultValue(true);
    private final BooleanSetting themeColor = new BooleanSetting(this, "Theme Color").defaultValue(true);
    private final ColorSetting color1 = new ColorSetting(this, "Color 1", this::isThemeColor)
        .defaultColor(
            new ClientColor(
                255.0F,
                50.0F,
                150.0F,
                255.0F
            )
        );
    private final ColorSetting color2 = new ColorSetting(this, "Color 2", this::id_10842)
        .defaultColor(
            new ClientColor(
                50.0F,
                150.0F,
                255.0F,
                255.0F
            )
        );
    private final CopyOnWriteArrayList<ClickRipple> clickRipples = new CopyOnWriteArrayList<>();
    private boolean id_10843 = false;
    private final EventListener<TickEvent> tickListener = this::onTick;
    private final EventListener<AttackEntityEvent> attackEntityListener = this::onAttackEntity;
    private final EventListener<Render2DEvent> render2DListener = this::onRender2D;
    private static final int id_10845 = 1449885775;
    private static final int Cls_755 = 545901644;

    @Override
    public void onDisable() {
        this.clickRipples.clear();
    }

    private boolean isThemeColor() {
        return this.themeColor.isEnabled();
    }

    private boolean id_10837() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.ring.isSelected();
        }
    }

    private int id_10848(int var1) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (this.themeColor.isEnabled()) {
            return ThemeColorSetting.AutoToolModule().toArgb();
        }

        float var2 = (float)(
            (
                    Math.sin(
                            var1 * 0.02
                                + System.currentTimeMillis() * 0.002
                        )
                        + 1.0
                )
                / 2.0
        );
        int var3 = (int)(this.color1.getColor().getRed() * (1.0F - var2) + this.color2.getColor().getRed() * var2);
        int var4 = (int)(this.color1.getColor().getGreen() * (1.0F - var2) + this.color2.getColor().getGreen() * var2);
        int var5 = (int)(this.color1.getColor().getBlue() * (1.0F - var2) + this.color2.getColor().getBlue() * var2);
        return new Color(var3, var4, var5).getRGB();
    }

    private void onRender2D(Render2DEvent event) {
        long now = System.currentTimeMillis();
        int duration = (int)this.duration.getValue();
        this.clickRipples.removeIf(varE -> ClickEffectModule.id_9190(now, duration, varE));
        if (!this.clickRipples.isEmpty()) {
            MatrixStack matrices = event.getContext().getMatrices();
            float size = this.size.getValue();

            for (ClickRipple clickRipple : this.clickRipples) {
                float var9 = (float)(now - clickRipple.lastTime) / duration;
                float topLeftRadius = size * (1.0F - (float)Math.pow(1.0F - var9, 3.0));
                float var11 = (1.0F - var9) * (this.opacity.getValue() / 255.0F);
                int var12 = this.id_10848((int)(clickRipple.id_10851 + clickRipple.id_3370) % 360);
                int red = var12 >> 16 & 255;
                int green = var12 >> 8 & 255;
                int blue = var12 & 255;
                int alpha = (int)(var11 * 255.0F);
                ClientColor color = new ClientColor(red, green, blue, alpha);
                float width = topLeftRadius * 2.0F;
                if (this.circle.isSelected()) {
                    RenderUtil.drawRoundedRect(matrices, clickRipple.id_10851 - topLeftRadius, clickRipple.id_3370 - topLeftRadius, width, width, BorderRadius.all(topLeftRadius), color);
                } else if (this.ring.isSelected()) {
                    float thickness = Math.max(0.5F, this.thickness.getValue() * (1.0F - var9));
                    RenderUtil.drawRoundedBorder(matrices, clickRipple.id_10851 - topLeftRadius, clickRipple.id_3370 - topLeftRadius, width, width, thickness, BorderRadius.all(topLeftRadius), color);
                } else if (this.bloom.isSelected()) {
                    RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
                    RenderSystem.setShaderTexture(0, Moondlc.id("textures/images/particles/bloom.png"));
                    RenderSystem.enableBlend();
                    RenderSystem.defaultBlendFunc();
                    Matrix4f matrix = matrices.peek().getPositionMatrix();
                    BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
                    float topLeftRadius2 = topLeftRadius;
                    int argb = color.toArgb();
                    buffer.vertex(matrix, clickRipple.id_10851 - topLeftRadius2, clickRipple.id_3370 + topLeftRadius2, 0.0F).texture(0.0F, 1.0F).color(argb);
                    buffer.vertex(matrix, clickRipple.id_10851 + topLeftRadius2, clickRipple.id_3370 + topLeftRadius2, 0.0F).texture(1.0F, 1.0F).color(argb);
                    buffer.vertex(matrix, clickRipple.id_10851 + topLeftRadius2, clickRipple.id_3370 - topLeftRadius2, 0.0F).texture(1.0F, 0.0F).color(argb);
                    buffer.vertex(matrix, clickRipple.id_10851 - topLeftRadius2, clickRipple.id_3370 - topLeftRadius2, 0.0F).texture(0.0F, 0.0F).color(argb);
                    BufferRenderer.drawWithGlobalProgram(buffer.end());
                }
            }
        }
    }

    private void onTick(TickEvent event) {
        boolean var2 = GLFW.glfwGetMouseButton(mc.getWindow().getHandle(), 0) == 1;
        if (var2 && !this.id_10843) {
            float var3;
            float var4;
            if (mc.currentScreen == null) {
                var3 = mc.getWindow().getScaledWidth() / 2.0F;
                var4 = mc.getWindow().getScaledHeight() / 2.0F;
            } else {
                double scaleFactor = mc.getWindow().getScaleFactor();
                var3 = (float)(mc.mouse.getX() / scaleFactor);
                var4 = (float)(mc.mouse.getY() / scaleFactor);
            }

            this.clickRipples.add(new ClickRipple(var3, var4, System.currentTimeMillis()));
        }

        this.id_10843 = var2;
    }

    private boolean id_10842() {
        return this.themeColor.isEnabled();
    }

    private void onAttackEntity(AttackEntityEvent event) {
        if (this.onAttack.isEnabled()) {
            Entity target = event.getTarget();
            if (target instanceof LivingEntity) {
                float var3 = mc.getWindow().getScaledWidth() / 2.0F;
                float var4 = mc.getWindow().getScaledHeight() / 2.0F;
                this.clickRipples.add(new ClickRipple(var3, var4, System.currentTimeMillis()));
            }
        }
    }

    private static boolean id_9190(long now, int duration, ClickRipple varE) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return now - varE.lastTime > duration;
    }
}
