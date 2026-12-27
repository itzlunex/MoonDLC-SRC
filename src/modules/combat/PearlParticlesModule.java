package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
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

@ModuleInfo(name = "Pearl Particles", category = ModuleCategory.COMBAT, desc = "Creates a particle trail behind ender pearls")
public class PearlParticlesModule extends ModuleBase {
    private final ColorSetting color = new ColorSetting(this, "Color")
        .defaultColor(
            new ClientColor(
                120.0F,
                179.0F,
                255.0F,
                255.0F
            )
        )
        .computeColorSetting(false);
    private final SliderSetting spawnRate = new SliderSetting(this, "Spawn Rate")
        .min(1.0F)
        .max(10.0F)
        .step(1.0F)
        .defaultValue(10.0F);
    private final SliderSetting size = new SliderSetting(this, "Size")
        .min(0.05F)
        .max(0.5F)
        .step(0.01F)
        .defaultValue(0.3F);
    public final SliderSetting lifetime = new SliderSetting(this, "Lifetime")
        .min(0.5F)
        .max(3.0F)
        .step(0.1F)
        .defaultValue(0.5F);
    private final SliderSetting spread = new SliderSetting(this, "Spread")
        .min(0.01F)
        .max(0.2F)
        .step(0.01F)
        .defaultValue(0.2F);
    private final SliderSetting gravity = new SliderSetting(this, "Gravity")
        .min(0.0F)
        .max(0.03F)
        .step(0.001F)
        .defaultValue(0.008F);
    private final SliderSetting fadeSpeed = new SliderSetting(this, "Fade Speed")
        .min(0.3F)
        .max(2.0F)
        .step(0.1F)
        .defaultValue(2.0F);
    private final BooleanSetting colorAnimation = new BooleanSetting(this, "Color Animation").defaultValue(false);
    private final Map<Object, Object> map = new HashMap<>();
    private final List<PearlParticle> pearlParticles = new ArrayList<>();
    private final Identifier bloomTexture = Moondlc.id("images/particles/bloom.png");
    private final EventListener<TickEvent> tickListener = this::onTick;
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private static final int id_1029 = -1867075831;
    private static final int id_1030 = 1067595100;

    @Override
    public void onEnable() {
        this.map.clear();
        this.pearlParticles.clear();
    }

    @Override
    public void onDisable() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        this.map.clear();
        this.pearlParticles.clear();
    }

    private void id_1035(Vec3d pos) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        ThreadLocalRandom current = ThreadLocalRandom.current();
        int spawnRate = Math.round(this.spawnRate.getValue());
        float spread = this.spread.getValue();
        float gravity = this.gravity.getValue();

        for (int i = 0; i < spawnRate; i++) {
            this.pearlParticles
                .add(
                    new PearlParticle(
                        this,
                        pos,
                        current.nextFloat(-spread, spread),
                        current.nextFloat(
                            -spread * 0.25F, spread * 0.25F
                        ),
                        current.nextFloat(-spread, spread),
                        gravity,
                        this.pearlParticles.size()
                    )
                );
        }
    }

    private void onTick(TickEvent event) {
        this.id_1039();
    }

    private void id_1039() {
        if (mc.player != null && mc.world != null) {
            this.map.entrySet().removeIf(PearlParticlesModule::Cls_396);

            for (Entity entity : mc.world.getEntities()) {
                if (entity instanceof EnderPearlEntity enderPearlEntity) {
                    Vec3d pos = enderPearlEntity.getPos();
                    if (this.map.containsKey(enderPearlEntity.getId())) {
                        this.id_1035(pos);
                    }

                    this.map.put(enderPearlEntity.getId(), pos);
                }
            }

            Iterator iterator = this.pearlParticles.iterator();

            while (iterator.hasNext()) {
                if (((PearlParticle)iterator.next()).Cls_449()) {
                    iterator.remove();
                }
            }
        } else {
            this.map.clear();
            this.pearlParticles.clear();
        }
    }

    private void onRender3D(Render3DEvent event) {
        this.drawPearlParticle(event);
    }

    private void drawPearlParticle(Render3DEvent event) {
        if (!this.pearlParticles.isEmpty()) {
            Vec3d pos = mc.gameRenderer.getCamera().getPos();
            float tickDelta = event.getTickDelta();
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.disableCull();
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            RenderSystem.setShaderTexture(0, this.bloomTexture);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

            try {
                for (PearlParticle pearlParticle : this.pearlParticles) {
                    this.drawPearlParticle(event.getMatrices(), pearlParticle, pos, tickDelta);
                }
            } finally {
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                RenderSystem.setShaderTexture(0, 0);
                RenderSystem.depthMask(true);
                RenderSystem.defaultBlendFunc();
                RenderSystem.enableDepthTest();
                RenderSystem.enableCull();
                RenderSystem.disableBlend();
            }
        }
    }

    private double id_1042(double x, double x2, float tickDelta) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return x + (x2 - x) * tickDelta;
        }
    }

    private void drawPearlParticle(MatrixStack matrices, PearlParticle pearlParticle, Vec3d pos, float tickDelta) {
        double x = this.id_1042(pearlParticle.x, pearlParticle.x2, tickDelta) - pos.x;
        double y = this.id_1042(pearlParticle.y, pearlParticle.y2, tickDelta) - pos.y;
        double z = this.id_1042(pearlParticle.z, pearlParticle.z2, tickDelta) - pos.z;
        float var11 = pearlParticle.id_1049();
        float var12 = (float)Math.pow(Math.max(0.0, 1.0 - var11), this.fadeSpeed.getValue());
        if (!(var12 <= 0.001F)) {
            Color color = this.computeColor(pearlParticle.pearlParticleCount, var12);
            float size = this.size.getValue();
            float y2 = size / 2.0F;
            matrices.push();
            matrices.translate(x, y, z);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-mc.gameRenderer.getCamera().getYaw()));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(mc.gameRenderer.getCamera().getPitch()));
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

    private Color computeColor(int pearlParticleCount, float var2) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        Color hsbColor;
        if (this.colorAnimation.isEnabled()) {
            hsbColor = Color.getHSBColor(
                (float)(
                        (System.currentTimeMillis() / 12L + pearlParticleCount * 16L)
                            % 360L
                    )
                    / 360.0F,
                0.7F,
                1.0F
            );
        } else {
            ClientColor color = this.color.getColor();
            hsbColor = new Color(Math.round(color.getRed()), Math.round(color.getGreen()), Math.round(color.getBlue()), Math.round(color.getAlpha()));
        }

        return new Color(hsbColor.getRed(), hsbColor.getGreen(), hsbColor.getBlue(), Math.max(0, Math.min(255, Math.round(hsbColor.getAlpha() * var2))));
    }

    private static boolean Cls_396(Entry entry) {
        return !(mc.world.getEntityById((Integer)entry.getKey()) instanceof EnderPearlEntity);
    }
}
