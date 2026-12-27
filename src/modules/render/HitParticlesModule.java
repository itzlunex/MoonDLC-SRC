package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Hit Particles", category = ModuleCategory.RENDER, desc = "Creates particles when you hit or get hit")
public class HitParticlesModule extends ModuleBase {
    private final ModeSetting mode = new ModeSetting(this, "Mode");
    private final ModeOption orbiz = new ModeOption(this.mode, "Orbiz");
    private final ModeOption stars = new ModeOption(this.mode, "Stars");
    private final ModeOption hearts = new ModeOption(this.mode, "Hearts");
    private final ModeOption bloom = new ModeOption(this.mode, "Bloom");
    public final ColorSetting color = new ColorSetting(this, "Color")
        .defaultColor(
            new ClientColor(
                255.0F,
                100.0F,
                100.0F,
                255.0F
            )
        );
    private final SliderSetting count = new SliderSetting(this, "Count")
        .min(3.0F)
        .max(30.0F)
        .step(1.0F)
        .defaultValue(15.0F);
    private final SliderSetting size = new SliderSetting(this, "Size")
        .min(0.05F)
        .max(0.5F)
        .step(0.01F)
        .defaultValue(0.25F);
    public final SliderSetting lifetime = new SliderSetting(this, "Lifetime")
        .min(0.5F)
        .max(3.0F)
        .step(0.1F)
        .defaultValue(1.5F);
    private final SliderSetting spread = new SliderSetting(this, "Spread")
        .min(0.02F)
        .max(0.15F)
        .step(0.01F)
        .defaultValue(0.08F);
    public final SliderSetting gravity = new SliderSetting(this, "Gravity")
        .min(0.005F)
        .max(0.03F)
        .step(0.001F)
        .defaultValue(0.015F);
    public final SliderSetting fadeSpeed = new SliderSetting(this, "Fade Speed")
        .min(0.3F)
        .max(2.0F)
        .step(0.1F)
        .defaultValue(1.0F);
    public final BooleanSetting colorAnimation = new BooleanSetting(this, "Color Animation").defaultValue(false);
    private final CopyOnWriteArrayList<HitParticle> hitParticles = new CopyOnWriteArrayList<>();
    private int age = -1;
    private final EventListener<AttackEntityEvent> attackEntityListener = this::onAttackEntity;
    private final EventListener<WorldChangeEvent> worldChangeListener = this::onWorldChange;
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private static final int id_1035 = -1663413067;
    private static final int id_2921 = 577110463;

    @Override
    public void onDisable() {
        this.hitParticles.clear();
        this.age = -1;
    }

    private void id_2924() {
        for (HitParticle hitParticle : this.hitParticles) {
            if (hitParticle.id_2925()) {
                this.hitParticles.remove(hitParticle);
            }
        }
    }

    private void drawHitParticle(MatrixStack matrices, HitParticle hitParticle, float tickDelta) {
        double x = this.lerp(hitParticle.x2, hitParticle.x, tickDelta) - mc.gameRenderer.getCamera().getPos().x;
        double y = this.lerp(hitParticle.y2, hitParticle.y, tickDelta) - mc.gameRenderer.getCamera().getPos().y + 0.1;
        double z = this.lerp(hitParticle.z2, hitParticle.z, tickDelta) - mc.gameRenderer.getCamera().getPos().z;
        float fade = hitParticle.getFade();
        if (!(fade <= 0.001F)) {
            Color color = hitParticle.computeColor(fade * 0.4F);
            matrices.push();
            matrices.translate(x, y, z);
            matrices.scale(this.size.getValue(), this.size.getValue(), this.size.getValue());
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-mc.gameRenderer.getCamera().getYaw()));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(mc.gameRenderer.getCamera().getPitch()));
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
            Matrix4f positionMatrix = matrices.peek().getPositionMatrix();

            for (double var16 : new double[]{0.3, 0.5, 0.7}) {
                BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.TRIANGLE_FAN, VertexFormats.POSITION_COLOR);

                for (int i = 0; i <= 20; i++) {
                    float x2 = (float)(Math.sin(i * 56.548656F / 180.0F) * var16);
                    float y2 = (float)(Math.cos(i * 56.548656F / 180.0F) * var16);
                    buffer.vertex(positionMatrix, x2, y2, 0.0F)
                        .color(color.getRed() / 255.0F, color.getGreen() / 255.0F, color.getBlue() / 255.0F, color.getAlpha() / 255.0F);
                }

                BufferRenderer.drawWithGlobalProgram(buffer.end());
            }

            RenderSystem.disableBlend();
            matrices.pop();
        }
    }

    private void id_2934(MatrixStack matrices, HitParticle hitParticle, float tickDelta) {
        double x = this.lerp(hitParticle.x2, hitParticle.x, tickDelta) - mc.gameRenderer.getCamera().getPos().x;
        double y = this.lerp(hitParticle.y2, hitParticle.y, tickDelta) - mc.gameRenderer.getCamera().getPos().y + 0.1;
        double z = this.lerp(hitParticle.z2, hitParticle.z, tickDelta) - mc.gameRenderer.getCamera().getPos().z;
        float fade = hitParticle.getFade();
        if (!(fade <= 0.001F)) {
            Color color = hitParticle.computeColor(fade);
            float y2 = this.size.getValue() / 2.0F;
            matrices.push();
            matrices.translate(x, y, z);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-mc.gameRenderer.getCamera().getYaw()));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(mc.gameRenderer.getCamera().getPitch()));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(hitParticle.id_2935));
            Matrix4f matrix = matrices.peek().getPositionMatrix();
            BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            buffer.vertex(matrix, -y2, y2, 0.0F)
                .texture(0.0F, 1.0F)
                .color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
            buffer.vertex(matrix, y2, y2, 0.0F)
                .texture(1.0F, 1.0F)
                .color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
            buffer.vertex(matrix, y2, -y2, 0.0F)
                .texture(1.0F, 0.0F)
                .color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
            buffer.vertex(matrix, -y2, -y2, 0.0F)
                .texture(0.0F, 0.0F)
                .color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
            BufferRenderer.drawWithGlobalProgram(buffer.end());
            matrices.pop();
        }
    }

    private void onAttackEntity(AttackEntityEvent event) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (event.getTarget() instanceof LivingEntity entity && entity.isAlive()) {
            this.spawnParticles(entity.getPos().add(0.0, entity.getHeight() / 2.0, 0.0));
        }
    }

    private void spawnParticles(Vec3d position) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        ThreadLocalRandom current = ThreadLocalRandom.current();
        int count = Math.round(this.count.getValue());
        float spread = this.spread.getValue();

        for (int i = 0; i < count; i++) {
            this.hitParticles
                .add(
                    new HitParticle(
                        this,
                        position.x,
                        position.y,
                        position.z,
                        current.nextDouble(-spread, spread),
                        current.nextDouble(-spread, spread),
                        current.nextDouble(-spread, spread),
                        current.nextFloat(0.0F, 360.0F),
                        current.nextFloat(20.0F, 80.0F),
                        this.hitParticles.size()
                    )
                );
        }
    }

    private void onRender3D(Render3DEvent event) {
        this.drawHitParticle(event);
    }

    private void drawHitParticle(Render3DEvent event) {
        if (!this.hitParticles.isEmpty() && mc.gameRenderer != null && mc.gameRenderer.getCamera() != null) {
            if (this.orbiz.isSelected()) {
                for (HitParticle hitParticle : this.hitParticles) {
                    this.drawHitParticle(event.getMatrices(), hitParticle, event.getTickDelta());
                }
            } else {
                Identifier heartTexture;
                if (this.hearts.isSelected()) {
                    heartTexture = Moondlc.id("images/particles/heart.png");
                } else if (this.bloom.isSelected()) {
                    heartTexture = Moondlc.id("images/particles/bloom.png");
                } else {
                    heartTexture = Moondlc.id("images/particles/star.png");
                }

                RenderSystem.enableBlend();
                RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
                RenderSystem.enableDepthTest();
                RenderSystem.depthMask(false);
                RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
                RenderSystem.setShaderTexture(0, heartTexture);
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

                for (HitParticle hitParticle : this.hitParticles) {
                    this.id_2934(event.getMatrices(), hitParticle, event.getTickDelta());
                }

                RenderSystem.depthMask(true);
                RenderSystem.defaultBlendFunc();
                RenderSystem.disableDepthTest();
                RenderSystem.disableBlend();
            }
        }
    }

    private double lerp(double x2, double x, float tickDelta) {
        return x2 + (x - x2) * tickDelta;
    }

    private void onWorldChange(WorldChangeEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.id_2924();
        if (mc.player != null && mc.player.hurtTime == 10 && mc.player.age != this.age) {
            this.age = mc.player.age;
            this.spawnParticles(
                mc.player
                    .getPos()
                    .add(0.0, mc.player.getHeight() / 2.0, 0.0)
            );
        }
    }
}
