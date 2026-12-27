package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.AmbientEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Hit Marker", category = ModuleCategory.RENDER, desc = "Draws a cube attached to the hit position")
public class HitMarkerModule extends ModuleBase {
    private final ModeSetting style = new ModeSetting(this, "Style");
    private final ModeOption filled = new ModeOption(this.style, "Filled");
    private final ModeOption outline = new ModeOption(this.style, "Outline");
    private final ModeOption mixed = new ModeOption(this.style, "Mixed").select();
    private final ModeSetting color = new ModeSetting(this, "Color");
    private final ModeOption theme = new ModeOption(this.color, "Theme").select();
    private final ModeOption custom = new ModeOption(this.color, "Custom");
    private final ModeOption rainbow = new ModeOption(this.color, "Rainbow");
    private final MultiSelectSetting targets = new MultiSelectSetting(this, "Targets");
    private final MultiSelectOption players = new MultiSelectOption(this.targets, "Players").select();
    private final MultiSelectOption mobs = new MultiSelectOption(this.targets, "Mobs").select();
    private final MultiSelectOption animals = new MultiSelectOption(this.targets, "Animals").select();
    private final ColorSetting customColor = new ColorSetting(this, "Custom Color", this::id_9498)
        .defaultColor(
            new ClientColor(
                255.0F,
                90.0F,
                120.0F,
                255.0F
            )
        );
    private final SliderSetting lifetime = new SliderSetting(this, "Lifetime")
        .min(150.0F)
        .max(3000.0F)
        .step(50.0F)
        .defaultValue(750.0F)
        .suffix("ms");
    private final SliderSetting size = new SliderSetting(this, "Size")
        .min(0.04F)
        .max(0.5F)
        .step(0.01F)
        .defaultValue(0.16F);
    private final SliderSetting grow = new SliderSetting(this, "Grow")
        .min(0.0F)
        .max(0.25F)
        .step(0.01F)
        .defaultValue(0.04F);
    private final SliderSetting opacity = new SliderSetting(this, "Opacity")
        .min(30.0F)
        .max(255.0F)
        .step(5.0F)
        .defaultValue(230.0F);
    private final SliderSetting outlineWidth = new SliderSetting(this, "Outline Width", this::isFilled)
        .min(1.0F)
        .max(4.0F)
        .step(0.5F)
        .defaultValue(1.5F);
    private final SliderSetting spin = new SliderSetting(this, "Spin")
        .min(0.0F)
        .max(360.0F)
        .step(5.0F)
        .defaultValue(0.0F);
    private final BooleanSetting bodyRotation = new BooleanSetting(this, "Body Rotation").defaultValue(true);
    private final BooleanSetting randomRotation = new BooleanSetting(this, "Random Rotation").defaultValue(false);
    private final BooleanSetting throughWalls = new BooleanSetting(this, "Through Walls").defaultValue(false);
    private final CopyOnWriteArrayList<HitMarkerEntry> hitMarkerEntries = new CopyOnWriteArrayList<>();
    private int id_2215;
    private final EventListener<PostAttackEvent> postAttackListener = this::onPostAttack;
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private static final int PhysicsAuditorModule = 168618295;
    private static final int id_9506 = -1390123759;

    @Override
    public void onDisable() {
        this.hitMarkerEntries.clear();
    }

    private void onPostAttack(PostAttackEvent event) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (mc.player != null && mc.world != null && event.getEntity() instanceof LivingEntity entity) {
            if (entity != mc.player && this.isMobs(entity)) {
                this.id_9508(entity);
            }
        }
    }

    private void id_9087(BufferBuilder buffer, Matrix4f matrix, float size, int color) {
        float x = size * 0.5F;
        this.line(buffer, matrix, -x, -x, -x, x, -x, -x, color);
        this.line(buffer, matrix, x, -x, -x, x, -x, x, color);
        this.line(buffer, matrix, x, -x, x, -x, -x, x, color);
        this.line(buffer, matrix, -x, -x, x, -x, -x, -x, color);
        this.line(buffer, matrix, -x, x, -x, x, x, -x, color);
        this.line(buffer, matrix, x, x, -x, x, x, x, color);
        this.line(buffer, matrix, x, x, x, -x, x, x, color);
        this.line(buffer, matrix, -x, x, x, -x, x, -x, color);
        this.line(buffer, matrix, -x, -x, -x, -x, x, -x, color);
        this.line(buffer, matrix, x, -x, -x, x, x, -x, color);
        this.line(buffer, matrix, x, -x, x, x, x, x, color);
        this.line(buffer, matrix, -x, -x, x, -x, x, x, color);
    }

    private Vec3d getPosition() {
        RotationHandler rotationHandler = Moondlc.getInstance().getRotationHandler();
        if (rotationHandler != null && !rotationHandler.isIdle()) {
            RotationAngles serverRotation = rotationHandler.getServerRotation();
            return this.computePosition(serverRotation.getYaw(), serverRotation.getPitch());
        } else {
            return mc.player.getRotationVec(1.0F);
        }
    }

    private Vec3d computePosition(LivingEntity entity) {
        Vec3d eyePos = mc.player.getEyePos();
        Vec3d position = this.getPosition();
        double value = Math.max(3.0, eyePos.distanceTo(entity.getBoundingBox().getCenter()) + 1.0);
        Box box = entity.getBoundingBox().expand(entity.getTargetingMargin() + 0.04);
        return box.raycast(eyePos, eyePos.add(position.multiply(value))).orElse(box.getCenter());
    }

    private void id_9508(LivingEntity entity) {
        Vec3d position = this.computePosition(entity);
        float bodyYaw = entity.bodyYaw;
        double var4 = Math.toRadians(bodyYaw);
        double var6 = Math.cos(var4);
        double var8 = Math.sin(var4);
        double var10 = -Math.sin(var4);
        double var12 = Math.cos(var4);
        double var14 = position.x - entity.getX();
        double var16 = position.z - entity.getZ();
        double var18 = var14 * var6 + var16 * var8;
        double var20 = var14 * var10 + var16 * var12;
        double var22 = MathHelper.clamp(position.y - entity.getY(), 0.05, Math.max(0.05, entity.getHeight() - 0.05));
        float var24 = this.randomRotation.isEnabled()
            ? (float)ThreadLocalRandom.current().nextDouble(0.0, 360.0)
            : 0.0F;
        this.hitMarkerEntries.add(new HitMarkerEntry(entity, var18, var22, var20, var24, this.id_2215++, position));
    }

    private Vec3d computePosition(float yaw, float pitch) {
        float value2 = 0.0F;
        float value = 0.0F;
        float var5 = 0.0F;
        float var6 = 0.0F;
        float var7 = 0.0F;
        float var8 = 0.0F;

        if (!LauncherSession.isTampered()) {
            value2 = pitch * 0.017453292F;
            value = -yaw * 0.017453292F;
            var5 = MathHelper.cos(value);
            var6 = MathHelper.sin(value);
            var7 = MathHelper.cos(value2);
            var8 = MathHelper.sin(value2);
            return new Vec3d(var6 * var7, -var8, var5 * var7);
        }

        throw null;
    }

    private void drawHitMarkerEntry(BufferBuilder buffer, MatrixStack matrices, Vec3d pos, HitMarkerEntry hitMarkerEntry, long now, long lifetime, float delta) {
        HitMarkerGhost hitMarkerGhost = this.computeHitMarkerGhost(hitMarkerEntry, now, lifetime, delta);
        if (hitMarkerGhost != null) {
            int color = this.getColor(hitMarkerEntry.id_2023, hitMarkerGhost.alpha);
            matrices.push();
            this.drawHitMarkerEntry(matrices, pos, hitMarkerEntry, hitMarkerGhost);
            this.id_9087(buffer, matrices.peek().getPositionMatrix(), hitMarkerGhost.size, color);
            matrices.pop();
        }
    }

    private void id_9525(BufferBuilder buffer, MatrixStack matrices, Vec3d pos, HitMarkerEntry hitMarkerEntry, long now, long lifetime, float delta) {
        HitMarkerGhost hitMarkerGhost = this.computeHitMarkerGhost(hitMarkerEntry, now, lifetime, delta);
        if (hitMarkerGhost != null) {
            int color = this.getColor(hitMarkerEntry.id_2023, hitMarkerGhost.alpha * (this.mixed.isSelected() ? 0.42F : 1.0F));
            int alpha = color >> 16 & 0xFF;
            int alpha2 = color >> 8 & 0xFF;
            int alpha3 = color & 0xFF;
            int alpha4 = color >> 24 & 0xFF;
            matrices.push();
            this.drawHitMarkerEntry(matrices, pos, hitMarkerEntry, hitMarkerGhost);
            this.addQuad(buffer, matrices.peek().getPositionMatrix(), hitMarkerGhost.size, alpha, alpha2, alpha3, alpha4);
            matrices.pop();
        }
    }

    private Vec3d computePosition(HitMarkerEntry hitMarkerEntry, float delta) {
        LivingEntity entity = hitMarkerEntry.entity;
        if (entity != null && !entity.isRemoved() && entity.getWorld() == mc.world) {
            double var4 = MathHelper.lerp(delta, entity.prevX, entity.getX());
            double var6 = MathHelper.lerp(delta, entity.prevY, entity.getY());
            double var8 = MathHelper.lerp(delta, entity.prevZ, entity.getZ());
            float bodyYaw = MathHelper.lerpAngleDegrees(delta, entity.prevBodyYaw, entity.bodyYaw);
            double var11 = Math.toRadians(bodyYaw);
            double var13 = Math.cos(var11);
            double var15 = Math.sin(var11);
            double var17 = -Math.sin(var11);
            double var19 = Math.cos(var11);
            double var21 = MathHelper.clamp(
                hitMarkerEntry.id_2020,
                0.04,
                Math.max(
                    0.04,
                    entity.getHeight() - 0.04
                )
            );
            Vec3d position = new Vec3d(var4 + var13 * hitMarkerEntry.id_2019 + var17 * hitMarkerEntry.id_2021, var6 + var21, var8 + var15 * hitMarkerEntry.id_2019 + var19 * hitMarkerEntry.id_2021);
            hitMarkerEntry.position = position;
            hitMarkerEntry.bodyYaw = bodyYaw;
            return position;
        } else {
            return hitMarkerEntry.position;
        }
    }

    private void addQuad(BufferBuilder buffer, Matrix4f matrix, float size, int alpha, int alpha2, int alpha3, int alpha4) {
        float z = size * 0.5F;
        this.addQuad(buffer, matrix, -z, -z, z, z, -z, z, z, z, z, -z, z, z, this.scaleAlpha(alpha, 1.1F), this.scaleAlpha(alpha2, 1.1F), this.scaleAlpha(alpha3, 1.1F), alpha4);
        this.addQuad(buffer, matrix, z, -z, -z, -z, -z, -z, -z, z, -z, z, z, -z, this.scaleAlpha(alpha, 0.75F), this.scaleAlpha(alpha2, 0.75F), this.scaleAlpha(alpha3, 0.75F), alpha4);
        this.addQuad(
            buffer,
            matrix,
            -z,
            -z,
            -z,
            -z,
            -z,
            z,
            -z,
            z,
            z,
            -z,
            z,
            -z,
            this.scaleAlpha(alpha, 0.88F),
            this.scaleAlpha(alpha2, 0.88F),
            this.scaleAlpha(alpha3, 0.88F),
            alpha4
        );
        this.addQuad(
            buffer,
            matrix,
            z,
            -z,
            z,
            z,
            -z,
            -z,
            z,
            z,
            -z,
            z,
            z,
            z,
            this.scaleAlpha(alpha, 0.92F),
            this.scaleAlpha(alpha2, 0.92F),
            this.scaleAlpha(alpha3, 0.92F),
            alpha4
        );
        this.addQuad(
            buffer,
            matrix,
            -z,
            z,
            z,
            z,
            z,
            z,
            z,
            z,
            -z,
            -z,
            z,
            -z,
            this.scaleAlpha(alpha, 1.18F),
            this.scaleAlpha(alpha2, 1.18F),
            this.scaleAlpha(alpha3, 1.18F),
            alpha4
        );
        this.addQuad(
            buffer,
            matrix,
            -z,
            -z,
            -z,
            z,
            -z,
            -z,
            z,
            -z,
            z,
            -z,
            -z,
            z,
            this.scaleAlpha(alpha, 0.62F),
            this.scaleAlpha(alpha2, 0.62F),
            this.scaleAlpha(alpha3, 0.62F),
            alpha4
        );
    }

    private void drawHitMarkerEntry(MatrixStack matrices, Vec3d pos, HitMarkerEntry hitMarkerEntry, HitMarkerGhost hitMarkerGhost) {
        matrices.translate(hitMarkerGhost.position.x - pos.x, hitMarkerGhost.position.y - pos.y, hitMarkerGhost.position.z - pos.z);
        if (this.bodyRotation.isEnabled()) {
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-hitMarkerGhost.bodyYaw));
        }

        if (hitMarkerGhost.spinYaw != 0.0F) {
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(hitMarkerGhost.spinYaw));
        }

        hitMarkerEntry.bodyYaw = hitMarkerGhost.bodyYaw;
    }

    private HitMarkerGhost computeHitMarkerGhost(HitMarkerEntry hitMarkerEntry, long now, long lifetime, float delta) {
        float var7 = MathHelper.clamp((float)(now - hitMarkerEntry.lastTime) / (float)lifetime, 0.0F, 1.0F);
        float var8 = 1.0F - (float)Math.pow(1.0F - var7, 3.0);
        float var9 = (float)Math.pow(1.0F - var7, 1.35);
        if (var9 <= 0.01F) {
            return null;
        }

        Vec3d position = this.computePosition(hitMarkerEntry, delta);
        if (position == null) {
            return null;
        }

        float alpha = MathHelper.clamp(this.opacity.getValue() / 255.0F * var9, 0.0F, 1.0F);
        float size = this.size.getValue() + this.grow.getValue() * var8;
        float bodyYaw = hitMarkerEntry.bodyYaw;
        float spinYaw = hitMarkerEntry.id_2022 + this.spin.getValue() * ((float)(now - hitMarkerEntry.lastTime) / 1000.0F);
        return new HitMarkerGhost(position, size, alpha, bodyYaw, spinYaw);
    }

    private int getColor(int var1, float alpha) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        ClientColor color;
        if (this.rainbow.isSelected()) {
            float progress = (float)(
                    (System.currentTimeMillis() / 12L + var1 * 27L)
                        % 360L
                )
                / 360.0F;
            color = ClientColor.create(progress, 0.72F, 1.0F);
        } else if (this.custom.isSelected()) {
            color = this.customColor.getColor();
        } else {
            color = ThemeColorSetting.AutoToolModule();
        }

        return color.withAlpha(
                MathHelper.clamp(
                    alpha * 255.0F, 0.0F, 255.0F
                )
            )
            .toArgb();
    }

    private void addQuad(
        BufferBuilder buffer,
        Matrix4f matrix,
        float x,
        float y,
        float z,
        float x2,
        float y2,
        float z2,
        float x3,
        float y3,
        float z3,
        float x4,
        float y4,
        float z4,
        int red,
        int green,
        int blue,
        int alpha
    ) {
        buffer.vertex(matrix, x, y, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y2, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x3, y3, z3).color(red, green, blue, alpha);
        buffer.vertex(matrix, x4, y4, z4).color(red, green, blue, alpha);
    }

    private void line(BufferBuilder buffer, Matrix4f matrix, float x1, float y1, float z1, float x2, float y2, float z2, int color) {
        buffer.vertex(matrix, x1, y1, z1).color(color);
        buffer.vertex(matrix, x2, y2, z2).color(color);
    }

    private int scaleAlpha(int alpha, float factor) {
        int var3 = 0;

        if (LauncherSession.isVerified()) {
            var3 = MathHelper.clamp(Math.round(alpha * factor), 0, 255);
            return var3;
        }

        LauncherSession.markUnverified();
        throw null;
    }

    private void onRender3D(Render3DEvent event) {
        if (!this.hitMarkerEntries.isEmpty() && mc.world != null && mc.gameRenderer != null) {
            long now = System.currentTimeMillis();
            long lifetime = Math.max(1L, Math.round(this.lifetime.getValue()));

            for (HitMarkerEntry hitMarkerEntry : this.hitMarkerEntries) {
                if (now - hitMarkerEntry.lastTime >= lifetime) {
                    this.hitMarkerEntries.remove(hitMarkerEntry);
                }
            }

            if (!this.hitMarkerEntries.isEmpty()) {
                RenderSystem.enableBlend();
                RenderSystem.blendFuncSeparate(SrcFactor.SRC_ALPHA, DstFactor.ONE_MINUS_SRC_ALPHA, SrcFactor.ONE, DstFactor.ONE_MINUS_SRC_ALPHA);
                RenderSystem.disableCull();
                RenderSystem.depthMask(false);
                if (this.throughWalls.isEnabled()) {
                    RenderSystem.disableDepthTest();
                } else {
                    RenderSystem.enableDepthTest();
                }

                RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
                Camera camera = event.getCamera();
                Vec3d pos = camera.getPos();
                boolean var9 = this.filled.isSelected() || this.mixed.isSelected();
                boolean var10 = this.outline.isSelected() || this.mixed.isSelected();
                if (var9) {
                    BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);

                    for (HitMarkerEntry hitMarkerEntry : this.hitMarkerEntries) {
                        this.id_9525(buffer, event.getMatrices(), pos, hitMarkerEntry, now, lifetime, event.getTickDelta());
                    }

                    BufferRenderer.drawWithGlobalProgram(buffer.end());
                }

                if (var10) {
                    RenderSystem.lineWidth(this.outlineWidth.getValue());
                    BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);

                    for (HitMarkerEntry hitMarkerEntry : this.hitMarkerEntries) {
                        this.drawHitMarkerEntry(buffer, event.getMatrices(), pos, hitMarkerEntry, now, lifetime, event.getTickDelta());
                    }

                    BufferRenderer.drawWithGlobalProgram(buffer.end());
                    RenderSystem.lineWidth(1.0F);
                }

                RenderSystem.defaultBlendFunc();
                RenderSystem.depthMask(true);
                RenderSystem.enableDepthTest();
                RenderSystem.enableCull();
                RenderSystem.disableBlend();
            }
        }
    }

    private boolean isMobs(LivingEntity entity) {
        boolean mobs = false;

        block1: {
            if (!(entity instanceof PlayerEntity)) {
                if (!(entity instanceof PassiveEntity)) {
                    if (!(entity instanceof AmbientEntity)) {
                        mobs = this.mobs.isSelected();
                        break block1;
                    }
                }

                mobs = this.animals.isSelected();
            } else {
                mobs = this.players.isSelected();
            }
        }

        return mobs;
    }

    private boolean isFilled() {
        return this.filled.isSelected();
    }

    private boolean id_9498() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.custom.isSelected();
        }
    }
}
