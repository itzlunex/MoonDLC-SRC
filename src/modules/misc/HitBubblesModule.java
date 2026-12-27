package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Hit Bubbles", category = ModuleCategory.MISC, desc = "Shows a configurable glass bubble at the point of impact")
public final class HitBubblesModule extends ModuleBase {
    private static Identifier glowFatTexture = Moondlc.id("images/circle/glow_fat.png");
    private static HitBubbleSegment[] hitBubbleSegments = new HitBubbleSegment[0];
    private final ModeSetting colorMode = new ModeSetting(this, "Color Mode");
    private final ModeOption client = new ModeOption(this.colorMode, "Client");
    private final ModeOption rainbow = new ModeOption(this.colorMode, "Rainbow");
    private final ModeOption picker = new ModeOption(this.colorMode, "Picker");
    private final ModeOption doublePicker = new ModeOption(this.colorMode, "Double Picker");
    private final ColorSetting primaryColor = new ColorSetting(this, "Primary Color", this::id_10348)
        .defaultColor(
            new ClientColor(
                100.0F,
                255.0F,
                100.0F,
                255.0F
            )
        );
    private final ColorSetting secondaryColor = new ColorSetting(this, "Secondary Color", this::id_1565)
        .defaultColor(
            new ClientColor(
                60.0F,
                60.0F,
                255.0F,
                255.0F
            )
        );
    private final SliderSetting opacity = new SliderSetting(this, "Opacity")
        .min(0.1F)
        .max(1.0F)
        .step(0.05F)
        .defaultValue(1.0F);
    private final SliderSetting lifeTime = new SliderSetting(this, "Life Time")
        .min(500.0F)
        .max(6000.0F)
        .step(50.0F)
        .defaultValue(2500.0F)
        .suffix("ms");
    private final SliderSetting spawnDuration = new SliderSetting(this, "Spawn Duration")
        .min(50.0F)
        .max(750.0F)
        .step(25.0F)
        .defaultValue(250.0F)
        .suffix("ms");
    private final SliderSetting shatterDuration = new SliderSetting(this, "Shatter Duration")
        .min(150.0F)
        .max(1500.0F)
        .step(50.0F)
        .defaultValue(650.0F)
        .suffix("ms");
    private final SliderSetting size = new SliderSetting(this, "Size")
        .min(0.3F)
        .max(2.5F)
        .step(0.05F)
        .defaultValue(1.25F);
    private final SliderSetting surfaceOffset = new SliderSetting(this, "Surface Offset")
        .min(0.0F)
        .max(1.0F)
        .step(0.05F)
        .defaultValue(0.25F);
    private final SliderSetting rotationSpeed = new SliderSetting(this, "Rotation Speed")
        .min(0.0F)
        .max(720.0F)
        .step(20.0F)
        .defaultValue(400.0F)
        .suffix("deg/s");
    private final BooleanSetting glassAnimation = new BooleanSetting(this, "Glass Animation").defaultValue(true);
    private final SliderSetting glassPieces = new SliderSetting(this, "Glass Pieces", this::Cls_405)
        .min(4.0F)
        .max(12.0F)
        .step(1.0F)
        .defaultValue(7.0F);
    private final SliderSetting scatterDistance = new SliderSetting(this, "Scatter Distance", this::id_10352)
        .min(0.2F)
        .max(2.0F)
        .step(0.1F)
        .defaultValue(0.8F);
    private final BooleanSetting moreEffects = new BooleanSetting(this, "More Effects").defaultValue(true);
    private final BooleanSetting throughWalls = new BooleanSetting(this, "Through Walls").defaultValue(false);
    private final List<HitBubble> hitBubbles = new ArrayList<>();
    private final Random random = new Random(9012739L);
    private boolean id_6797;
    private long lastTime;
    private int id_10353;
    private final EventListener<AttackEntityEvent> attackEntityListener = this::onAttackEntity;
    private final EventListener<Render3DEvent> render3DListener = this::onRender3D;
    private static final int id_4599 = 118087811;
    private static final int id_10221 = -189636108;

    @Override
    public void onDisable() {
        if (!LauncherSession.isTampered()) {
            this.hitBubbles.clear();
            this.id_6797 = false;
            return;
        }

        throw null;
    }

    private static float easeOutCubic(float value) {
        value = MathHelper.clamp(value, 0.0F, 1.0F);
        float var1 = 1.0F - value;
        return 1.0F - var1 * var1 * var1;
    }

    private void drawHitBubble(MatrixStack matrices, HitBubble hitBubble, float var3, float var4) {
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);

        for (HitBubbleRipple hitBubbleRipple : hitBubble.hitBubbleRipples) {
            float value = hitBubbleRipple.getProgress(this.lastTime);
            float var10 = (float)Math.toRadians((hitBubbleRipple.id_6133 + hitBubbleRipple.id_3944 * value) % 360.0F);
            float var11 = MathHelper.lerp(easeOutCubic(value), var3 * 0.65F, var3 * 1.35F);
            float x = (float)Math.sin(var10) * var11;
            float y = (float)(-Math.cos(var10)) * var11;
            float z = value * hitBubbleRipple.id_6134 * var3 * 0.18F;
            float var15 = (1.0F - value) * (1.0F - value) * var4;
            int argb = id_10359(this.id_8489(Math.round((float)Math.toDegrees(var10)), var15), value * 0.5F);
            buffer.vertex(matrix, x, y, -z).color(argb);
            buffer.vertex(matrix, x, y, z).color(argb);
        }

        BufferRenderer.drawWithGlobalProgram(buffer.end());
        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
    }

    private static Vec3d computePosition(float yaw, float pitch) {
        float value = pitch * 0.017453292F;
        float value2 = -yaw * 0.017453292F;
        float var4 = MathHelper.cos(value);
        return new Vec3d(MathHelper.sin(value2) * var4, -MathHelper.sin(value), MathHelper.cos(value2) * var4);
    }

    private void drawHitBubble(MatrixStack matrices, HitBubble hitBubble, Camera camera, Vec3d pos) {
        float age = hitBubble.getAge(this.lastTime);
        float value = MathHelper.clamp(age / hitBubble.id_6128, 0.0F, 1.0F);
        float var7 = (float)Math.sin(
            MathHelper.clamp(value, 0.0F, 1.0F)
                * 3.141592653589793
                * 0.5
        );
        float value2 = MathHelper.clamp((age - hitBubble.id_1601()) / hitBubble.id_2195, 0.0F, 1.0F);
        boolean var9 = hitBubble.glassAnimation && value2 > 0.0F;
        float var10 = var9 ? 0.0F : var7 * (1.0F - easeOutCubic(value2));
        float var11 = hitBubble.size * 0.5F;
        matrices.push();
        matrices.translate(hitBubble.position.x - pos.x, hitBubble.position.y - pos.y, hitBubble.position.z - pos.z);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-camera.getYaw()));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(camera.getPitch()));
        float var12 = Math.min(age, hitBubble.id_1601());
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(-var12 * hitBubble.rotationSpeed / 1000.0F));
        Matrix4f positionMatrix = matrices.peek().getPositionMatrix();
        if (var10 > 0.001F) {
            float y = var11 * var7;
            this.id_10362(positionMatrix, y, var10);
        }

        if (hitBubble.glassAnimation && value2 > 0.0F) {
            this.id_3577(positionMatrix, hitBubble, var11, value2);
        }

        if (!hitBubble.hitBubbleRipples.isEmpty()) {
            this.drawHitBubble(matrices, hitBubble, var11, Math.max(var10, 1.0F - value2));
        }

        matrices.pop();
    }

    private boolean id_10348() {
        return !this.picker.isSelected() && !this.doublePicker.isSelected();
    }

    private boolean id_10352() {
        int var4 = !this.glassAnimation.isEnabled() ? 1 : 0;
        if (LauncherSession.getStateCode() == 0) {
            var4 ^= 60127;
        }

        return var4 != 0;
    }

    private void onRender3D(Render3DEvent event) {
        if (!this.hitBubbles.isEmpty() && mc.player != null && mc.world != null) {
            this.lastTime = System.currentTimeMillis();
            Iterator iterator = this.hitBubbles.iterator();

            while (iterator.hasNext()) {
                HitBubble hitBubble = (HitBubble)iterator.next();
                if (hitBubble.getAge(this.lastTime) >= hitBubble.lifeTime) {
                    iterator.remove();
                } else {
                    hitBubble.hitBubbleRipples.removeIf(this::id_10364);
                    if (this.moreEffects.isEnabled() && hitBubble.getAge(this.lastTime) < hitBubble.id_1601()) {
                        this.id_10365(hitBubble);
                    }
                }
            }

            if (!this.hitBubbles.isEmpty()) {
                this.id_10353 = ThemeColorSetting.AutoToolModule().toArgb();
                RenderSystem.enableBlend();
                RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
                if (this.throughWalls.isEnabled()) {
                    RenderSystem.disableDepthTest();
                } else {
                    RenderSystem.enableDepthTest();
                }

                RenderSystem.depthMask(false);
                RenderSystem.disableCull();
                RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
                RenderSystem.setShaderTexture(0, glowFatTexture);
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

                try {
                    Camera camera = mc.gameRenderer.getCamera();
                    Vec3d pos = camera.getPos();

                    for (HitBubble hitBubble : this.hitBubbles) {
                        this.drawHitBubble(event.getMatrices(), hitBubble, camera, pos);
                    }

                    this.id_6797 = false;
                } catch (RuntimeException exception) {
                    if (!this.id_6797) {
                        Moondlc.LOGGER.error("Failed to render Hit Bubbles", exception);
                        this.id_6797 = true;
                    }
                } finally {
                    RenderSystem.depthMask(true);
                    RenderSystem.enableDepthTest();
                    RenderSystem.enableCull();
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.disableBlend();
                    RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                }
            }
        }
    }

    private void onAttackEntity(AttackEntityEvent event) {
        if (event.getTarget() instanceof LivingEntity entity && entity.isAlive() && mc.player != null) {
            if (this.hitBubbles.size() >= 64) {
                this.hitBubbles.removeFirst();
            }

            Vec3d position = this.computePosition(entity);
            float lifeTime = this.lifeTime.getValue();
            float var5 = Math.min(
                this.spawnDuration.getValue(), Math.max(50.0F, lifeTime - 100.0F)
            );
            float var6 = Math.min(this.shatterDuration.getValue(), Math.max(50.0F, lifeTime - var5));
            boolean glassAnimation = this.glassAnimation.isEnabled();
            int glassPieces = MathHelper.clamp(Math.round(this.glassPieces.getValue()), 4, 12);
            HitBubbleSegment[] hitBubbleSegments2 = glassAnimation ? this.findHitBubbleSegments(glassPieces) : hitBubbleSegments;
            this.hitBubbles.add(new HitBubble(position, lifeTime, var5, var6, this.size.getValue(), this.rotationSpeed.getValue(), glassAnimation, hitBubbleSegments2, this.scatterDistance.getValue(), System.currentTimeMillis()));
        }
    }

    private Vec3d computePosition(LivingEntity entity) {
        Vec3d pos = null;
        if (mc.crosshairTarget instanceof EntityHitResult entityHitResult && entityHitResult.getEntity() == entity) {
            pos = entityHitResult.getPos();
        }

        Box box = entity.getBoundingBox().expand(entity.getTargetingMargin() + 0.02);
        if (pos == null) {
            Vec3d from = mc.player.getEyePos();
            Vec3d position = this.getPosition();
            double value = Math.max(3.0, from.distanceTo(box.getCenter()) + 1.0);
            pos = (Vec3d)box.raycast(from, from.add(position.multiply(value))).orElse(null);
            if (pos == null) {
                pos = box.raycast(from, box.getCenter()).orElse(box.getCenter());
            }
        }

        Vec3d position = pos.subtract(box.getCenter());
        if (position.lengthSquared() < 1.0E-6) {
            position = mc.player.getEyePos().subtract(box.getCenter());
        }

        if (position.lengthSquared() < 1.0E-6) {
            position = new Vec3d(0.0, 0.0, 1.0);
        } else {
            position = position.normalize();
        }

        return pos.add(position.multiply((double)this.surfaceOffset.getValue()));
    }

    private boolean id_10364(HitBubbleRipple hitBubbleRipple) {
        return hitBubbleRipple.getProgress(this.lastTime) >= 1.0F;
    }

    private Vec3d getPosition() {
        RotationHandler rotationHandler = Moondlc.getInstance().getRotationHandler();
        if (rotationHandler != null && !rotationHandler.isIdle()) {
            RotationAngles serverRotation = rotationHandler.getServerRotation();
            return computePosition(serverRotation.getYaw(), serverRotation.getPitch());
        } else {
            return mc.player.getRotationVec(1.0F);
        }
    }

    private void id_10365(HitBubble hitBubble) {
        float var2 = 0.0F;

        loop1:
        while (true) {
            if (this.lastTime >= hitBubble.lastTime2) {
                if (hitBubble.hitBubbleRipples.size() < 64) {
                    var2 = hitBubble.id_2195
                        * (
                            0.45F
                                + this.random.nextFloat() * 0.45F
                        );
                    hitBubble.hitBubbleRipples
                        .add(
                            new HitBubbleRipple(
                                this.random.nextFloat() * 360.0F,
                                -120.0F
                                    + this.random.nextFloat() * 240.0F,
                                0.5F + this.random.nextFloat(),
                                var2,
                                hitBubble.lastTime2
                            )
                        );
                    hitBubble.lastTime2 += 65L;
                    continue loop1;
                }
            }

            return;
        }
    }

    private void id_10362(Matrix4f matrix, float y, float var3) {
        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
        RenderSystem.setShaderTexture(0, glowFatTexture);
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        buffer.vertex(matrix, -y, y, 0.0F).texture(0.0F, 1.0F).color(this.id_8489(0, var3));
        buffer.vertex(matrix, y, y, 0.0F).texture(1.0F, 1.0F).color(this.id_8489(90, var3));
        buffer.vertex(matrix, y, -y, 0.0F).texture(1.0F, 0.0F).color(this.id_8489(180, var3));
        buffer.vertex(matrix, -y, -y, 0.0F).texture(0.0F, 0.0F).color(this.id_8489(270, var3));
        BufferRenderer.drawWithGlobalProgram(buffer.end());
    }

    private void id_3577(Matrix4f matrix, HitBubble hitBubble, float var3, float value) {
        float var5 = easeOutCubic(value);
        float var6 = (float)Math.pow(1.0F - value, 1.35);
        if (!(var6 <= 0.001F)) {
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            RenderSystem.setShaderTexture(0, glowFatTexture);
            BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.TRIANGLES, VertexFormats.POSITION_TEXTURE_COLOR);
            float var8 = MathHelper.sin(value * 3.1415927F);

            for (int i = 0; i < hitBubble.hitBubbleSegments.length; i++) {
                HitBubbleSegment hitBubbleSegment = hitBubble.hitBubbleSegments[i];
                float var11 = hitBubble.scatterDistance * hitBubbleSegment.id_4139 * var5;
                float var12 = hitBubbleSegment.id_4138 * var11;
                float var13 = hitBubbleSegment.id_0633 * var11 - hitBubble.scatterDistance * 0.38F * var5 * var5;
                float z = hitBubbleSegment.id_4140 * hitBubble.scatterDistance * var8;
                int argb = this.id_8489(i * 43, var6);
                addVertex(buffer, matrix, hitBubbleSegment.id_4135, hitBubbleSegment.id_4136, var3, var12, var13, z, argb);
                addVertex(buffer, matrix, hitBubbleSegment.Cls_011, hitBubbleSegment.Cls_283, var3, var12, var13, z, argb);
                addVertex(buffer, matrix, hitBubbleSegment.id_4137, hitBubbleSegment.id_3473, var3, var12, var13, z, argb);
                addVertex(buffer, matrix, hitBubbleSegment.id_4135, hitBubbleSegment.id_4136, var3, var12, var13, z, argb);
                addVertex(buffer, matrix, hitBubbleSegment.id_4137, hitBubbleSegment.id_3473, var3, var12, var13, z, argb);
                addVertex(buffer, matrix, hitBubbleSegment.id_0839, hitBubbleSegment.id_1536, var3, var12, var13, z, argb);
            }

            BufferRenderer.drawWithGlobalProgram(buffer.end());
        }
    }

    private int id_8489(int var1, float var2) {
        int color = 0;
        float delta = 0.0F;
        int var5 = 0;
        int var6 = 0;

        if (!this.rainbow.isSelected()) {
            if (this.picker.isSelected()) {
                color = this.primaryColor.getColor().toArgb();
            } else if (this.doublePicker.isSelected()) {
                delta = 0.5F
                    + 0.5F
                        * (float)Math.sin(
                            this.lastTime / 300.0
                                + var1 * 0.045
                        );
                color = Cls_252(this.primaryColor.getColor().toArgb(), this.secondaryColor.getColor().toArgb(), delta);
            } else {
                color = this.id_10353;
            }
        } else {
            delta = (float)(this.lastTime % 3000L) / 3000.0F
                + var1 / 360.0F;
            color = -16777216
                | Color.HSBtoRGB(delta - (float)Math.floor(delta), 0.72F, 1.0F)
                    & 16777215;
        }

        color = id_10359(color, 0.125F);
        delta = MathHelper.clamp(var2 * this.opacity.getValue(), 0.0F, 1.0F);
        var5 = MathHelper.clamp(
            Math.round((color >>> 24) * delta), 0, 255
        );
        var6 = var5 << 24 | color & 16777215;
        return var6;
    }

    private static void addVertex(BufferBuilder buffer, Matrix4f matrix, float var2, float var3, float var4, float var5, float var6, float z, int argb) {
        float x = var2 * var4 + var5;
        float y = var3 * var4 + var6;
        float u = 0.5F + var2 * 0.5F;
        float v = 0.5F + var3 * 0.5F;
        buffer.vertex(matrix, x, y, z).texture(u, v).color(argb);
    }

    private static int id_10359(int color, float delta) {
        int var2 = color >>> 24;
        int start = color >> 16 & 255;
        int start2 = color >> 8 & 255;
        int start3 = color & 255;
        start = Math.round(MathHelper.lerp(delta, start, 255));
        start2 = Math.round(MathHelper.lerp(delta, start2, 255));
        start3 = Math.round(MathHelper.lerp(delta, start3, 255));
        return var2 << 24 | start << 16 | start2 << 8 | start3;
    }

    private static int Cls_252(int color, int color2, float delta) {
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;

        if (!LauncherSession.isTampered()) {
            delta = MathHelper.clamp(delta, 0.0F, 1.0F);
            var3 = Math.round(MathHelper.lerp(delta, color >>> 24, color2 >>> 24));
            var4 = Math.round(
                MathHelper.lerp(
                    delta,
                    color >> 16 & 255,
                    color2 >> 16 & 255
                )
            );
            var5 = Math.round(
                MathHelper.lerp(
                    delta,
                    color >> 8 & 255,
                    color2 >> 8 & 255
                )
            );
            var6 = Math.round(
                MathHelper.lerp(delta, color & 255, color2 & 255)
            );
            var7 = var3 << 24
                | var4 << 16
                | var5 << 8
                | var6;
            return var7;
        }

        throw null;
    }

    private HitBubbleSegment[] findHitBubbleSegments(int glassPieces) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        float[] values = new float[glassPieces];
        float var3 = 0.0F;

        for (int i = 0; i < glassPieces; i++) {
            float var5 = 0.55F + this.random.nextFloat() * 0.9F;
            values[i] = var5;
            var3 += var5;
        }

        HitBubbleSegment[] hitBubbleSegments = new HitBubbleSegment[glassPieces];
        float var28 = (this.random.nextFloat() - 0.5F) * 0.34F;
        float var6 = (this.random.nextFloat() - 0.5F)
            * 0.34F;
        float value = this.random.nextFloat() * 6.2831855F;

        for (int i = 0; i < glassPieces; i++) {
            float var9 = 6.2831855F * values[i] / var3;
            float value3 = value + var9;
            float value2 = value
                + var9 * (0.32F + this.random.nextFloat() * 0.36F);
            float var12 = 0.68F
                + this.random.nextFloat() * 0.3F;
            float var13 = MathHelper.cos(value);
            float var14 = MathHelper.sin(value);
            float var15 = MathHelper.cos(value2) * var12;
            float var16 = MathHelper.sin(value2) * var12;
            float var17 = MathHelper.cos(value3);
            float var18 = MathHelper.sin(value3);
            float value4 = (value + value3) * 0.5F
                + (this.random.nextFloat() - 0.5F)
                    * 0.22F;
            float var20 = MathHelper.cos(value4);
            float var21 = MathHelper.sin(value4);
            float var22 = 0.72F + this.random.nextFloat() * 0.56F;
            float var23 = (this.random.nextFloat() - 0.5F) * 0.32F;
            hitBubbleSegments[i] = new HitBubbleSegment(var28, var6, var13, var14, var15, var16, var17, var18, var20, var21, var22, var23);
            value = value3;
        }

        return hitBubbleSegments;
    }

    private boolean id_1565() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.doublePicker.isSelected();
        }
    }

    private boolean Cls_405() {
        return !this.glassAnimation.isEnabled();
    }
}
