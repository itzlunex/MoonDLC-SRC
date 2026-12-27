package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;

public final class TargetEspTrails extends TargetEspRenderer {
    private static final float[][] VALUESES = new float[0][0];
    private static final float[][] VALUESES2 = new float[0][0];
    private static final float[][] VALUESES3 = new float[0][0];
    private static final float[][] VALUESES4 = new float[0][0];
    private final double[] Cls_792 = new double[3];
    private final double[] id_5493 = new double[3];
    private final double[] id_0482 = new double[3];
    private final long[] id_9482 = new long[3];
    private final long[] id_10775 = new long[3];
    private final int[] values2 = new int[8];
    private final int[] values = new int[8];
    private final long lastTime = System.nanoTime();
    private int id3 = -2147483648;
    private int id_5438 = 1;
    private int id_10777 = 1;
    private int id2 = -2147483648;
    private long lastTime2 = -9223372036854775808L;
    private int id = -2147483648;
    private int id_5053;
    private static final int Cls_167 = 592002071;
    private static final int id_10778 = 1534065020;

    private void addTriangle(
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
        int red,
        int green,
        int blue,
        int alpha
    ) {
        buffer.vertex(matrix, x, y, z).color(red, green, blue, alpha);
        buffer.vertex(matrix, x2, y2, z2).color(red, green, blue, alpha);
        buffer.vertex(matrix, x3, y3, z3).color(red, green, blue, alpha);
    }

    private void addTriangle(
        BufferBuilder buffer,
        Matrix4f matrix,
        float x3,
        float var4,
        float z3,
        int var6,
        int var7,
        int var8,
        int var9,
        float var10,
        float var11,
        float softBend,
        float var13,
        int bendSmoothness,
        int surfaceSmoothness,
        int red,
        int green,
        int blue,
        int alpha
    ) {
        float var20 = x3 - (var9 == 0 ? var6 * var10 : 0.0F);
        float var21 = var4 - (var9 == 1 ? var7 * var10 : 0.0F);
        float var22 = z3 - (var9 == 2 ? var8 * var10 : 0.0F);
        float var23 = 1.0F - softBend;
        float var24 = var9 == 0 ? (x3 + var20) * 0.5F : var6 * var11 * var23;
        float var25 = var9 == 1 ? (var4 + var21) * 0.5F : var7 * var11 * var23;
        float var26 = var9 == 2 ? (z3 + var22) * 0.5F : var8 * var11 * var23;
        float x2 = x3;
        float var28 = var4;
        float z2 = z3;

        for (int i = 1; i <= bendSmoothness; i++) {
            float var31 = (float)i / bendSmoothness;
            float var32 = 1.0F - var31;
            float var33 = var32 * var32;
            float var34 = 2.0F * var32 * var31;
            float var35 = var31 * var31;
            float x = var33 * x3 + var34 * var24 + var35 * var20;
            float var37 = var33 * var4 + var34 * var25 + var35 * var21;
            float z = var33 * z3 + var34 * var26 + var35 * var22;
            this.addTriangle(buffer, matrix, x2, var28, z2, x, var37, z, var13, surfaceSmoothness, red, green, blue, alpha);
            if (i == bendSmoothness) {
                this.addTriangle(buffer, matrix, x, var37, z, var13, surfaceSmoothness, red, green, blue, alpha);
            }

            x2 = x;
            var28 = var37;
            z2 = z;
        }
    }

    private float id_3159(long now, TargetEspModule targetEspModule) {
        float pulseAmount = targetEspModule.getPulseAmount().getValue();
        if (pulseAmount <= 0.001F) {
            return 1.0F;
        }

        double var5 = this.getElapsedSeconds(now) * targetEspModule.getPulseSpeed().getValue() * 6.2831854820251465;
        return 1.0F + (float)Math.sin(var5) * pulseAmount;
    }

    private void id_2024(TargetEspModule targetEspModule) {
        if (targetEspModule.getCornerGradient().isEnabled()) {
            for (int i = 0; i < 8; i++) {
                int rgb = targetEspModule.computeColor(i * 45, 255).getRGB();
                this.values2[i] = rgb;
                this.values[i] = rgb;
            }
        } else {
            int color = targetEspModule.getCoreColor().getColor().toArgb();
            int color2 = targetEspModule.getGlowColor().getColor().toArgb();

            for (int i = 0; i < 8; i++) {
                this.values2[i] = color;
                this.values[i] = color2;
            }
        }
    }

    private void updateId(int id, TargetEspModule targetEspModule, long now) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (this.id == id && this.id_5053 > 0) {
            int var5 = this.id_5053;
            this.id = -2147483648;
            this.id_5053 = 0;

            for (int i = 0; i < var5; i++) {
                this.id_2837(id, targetEspModule, now);
            }
        }
    }

    @Override
    public void updateTarget() {
        LivingEntity entity3 = this.getEntity3();
        if (entity3 == null || entity3.isRemoved()) {
            this.id3 = -2147483648;
        }
    }

    public void updateId(Entity target) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (target instanceof LivingEntity entity && !entity.isRemoved()) {
            int id = entity.getId();
            LivingEntity entity3 = this.getEntity3();
            if (entity3 != null && entity3.getId() == id) {
                TargetEspModule targetEspModule = TargetEspModule.getInstance();
                long now = System.nanoTime();
                if (this.id3 != id) {
                    this.startTracking(id);
                }

                this.updateId(id, targetEspModule, now);
                this.id_2837(id, targetEspModule, now);
            } else {
                if (this.id != id) {
                    this.id = id;
                    this.id_5053 = 0;
                }

                this.id_5053 = Math.min(8, this.id_5053 + 1);
            }
        }
    }

    @Override
    public void render(Render3DEvent event) {
        LivingEntity target = this.getEntity3();
        float timedAnimation = this.getTimedAnimation();
        if (target != null && !target.isRemoved() && !(timedAnimation <= 0.001F)) {
            int id = target.getId();
            if (this.id3 != id) {
                this.startTracking(id);
            }

            TargetEspModule targetEspModule = TargetEspModule.getInstance();
            long now = System.nanoTime();
            this.updateId(id, targetEspModule, now);
            double deg = this.Cls_454(0, now, targetEspModule) + targetEspModule.getRestingPitch().getValue();
            double deg2 = this.Cls_454(1, now, targetEspModule) + targetEspModule.getRestingYaw().getValue();
            double deg3 = this.Cls_454(2, now, targetEspModule);
            deg2 += this.getElapsedSeconds(now) * targetEspModule.getIdleSpin().getValue() % 360.0;
            float tickDelta = event.getTickDelta();
            float var15 = Math.max(0.0F, MathHelper.lerp(tickDelta, this.timedAnimation2, (float)TIMED_ANIMATION2.getValue()));
            float var16 = this.id_3159(now, targetEspModule);
            float var17 = var15 * var16;
            if (!(var17 <= 0.001F)) {
                float var18 = targetEspModule.getCornerSpread().getValue() * var17;
                float var19 = var18 * 0.5F;
                float var20 = targetEspModule.getCornerLength().getValue() / 100.0F;
                float var21 = Math.min(var19, var18 * var20);
                float var22 = targetEspModule.getTubeThickness().getValue() * var17;
                float softBend = targetEspModule.getSoftBend().getValue();
                int bendSmoothness = MathHelper.clamp(Math.round(targetEspModule.getBendSmoothness().getValue()), 3, 10);
                int surfaceSmoothness = MathHelper.clamp(Math.round(targetEspModule.getSurfaceSmoothness().getValue()), 6, 16);
                this.id_2024(targetEspModule);
                float var26 = this.id_10789(now, id, targetEspModule);
                int color = targetEspModule.getHitColor().getColor().toArgb();
                float var28 = MathHelper.clamp(timedAnimation * targetEspModule.getOpacity().getValue(), 0.0F, 1.0F);
                Vec3d position = this.computePosition(target);
                Vec3d pos = event.getCamera().getPos();
                MatrixStack matrices = event.getMatrices();
                matrices.push();

                try {
                    matrices.translate(
                        position.x - pos.x,
                        position.y - pos.y + target.getHeight() * targetEspModule.getCornerPosition().getValue() / 100.0F,
                        position.z - pos.z
                    );
                    if (targetEspModule.getCameraAligned().isEnabled()) {
                        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-event.getCamera().getYaw()));
                    }

                    matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees((float)deg));
                    matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees((float)deg2));
                    matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees((float)deg3));
                    RenderSystem.enableBlend();
                    RenderSystem.disableCull();
                    RenderSystem.depthMask(false);
                    if (targetEspModule.getThroughWalls().isEnabled()) {
                        RenderSystem.disableDepthTest();
                    } else {
                        RenderSystem.enableDepthTest();
                    }

                    RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
                    float moduleInfo = targetEspModule.getModuleInfo().getValue();
                    if (moduleInfo > 0.001F) {
                        RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
                        float glowRadius = targetEspModule.getGlowRadius().getValue();
                        int bendSmoothness2 = Math.max(3, bendSmoothness / 2 + 1);
                        int surfaceSmoothness2 = Math.max(6, surfaceSmoothness - 4);
                        this.id_10790(
                            matrices.peek().getPositionMatrix(),
                            var19,
                            var21,
                            var22 * glowRadius * 1.35F,
                            softBend,
                            bendSmoothness2,
                            surfaceSmoothness2,
                            var28 * moduleInfo * 0.045F,
                            var26,
                            color,
                            this.values
                        );
                        this.id_10790(
                            matrices.peek().getPositionMatrix(), var19, var21, var22 * glowRadius, softBend, bendSmoothness2, surfaceSmoothness2, var28 * moduleInfo * 0.1F, var26, color, this.values
                        );
                    }

                    RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE_MINUS_SRC_ALPHA);
                    this.id_10790(matrices.peek().getPositionMatrix(), var19, var21, var22, softBend, bendSmoothness, surfaceSmoothness, var28, var26, color, this.values2);
                } finally {
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.disableBlend();
                    RenderSystem.enableCull();
                    RenderSystem.depthMask(true);
                    RenderSystem.enableDepthTest();
                    matrices.pop();
                }
            }
        }
    }

    private int id_8901(TargetEspModule targetEspModule) {
        if (targetEspModule.getRotationDirection().isSelected("Left")) {
            return -1;
        } else if (targetEspModule.getRotationDirection().isSelected("Alternating")) {
            int var2 = this.id_10777;
            this.id_10777 = -this.id_10777;
            return var2;
        } else {
            return 1;
        }
    }

    private double id_10611(double var1) {
        return var1
            * var1
            * (
                3.0
                    - 2.0 * var1
            );
    }

    private void id_2837(int id, TargetEspModule targetEspModule, long now) {
        int var5 = this.id_10791(targetEspModule);
        double var6 = this.Cls_454(var5, now, targetEspModule);
        double hitRotation = targetEspModule.getHitRotation().getValue();
        int var10 = this.id_8901(targetEspModule);
        this.Cls_792[var5] = var6;
        this.id_5493[var5] = this.id_1915(this.id_5493[var5], hitRotation) + hitRotation * var10;
        this.id_9482[var5] = now;
        long var11 = Math.max(1L, Math.round(targetEspModule.getHitDuration().getValue())) * 1000000L;
        this.id_10775[var5] = var11;
        this.id2 = id;
        this.lastTime2 = now;
    }

    public void id_7039() {
        this.id3 = -2147483648;
        this.id2 = -2147483648;
        this.lastTime2 = -9223372036854775808L;
        this.id = -2147483648;
        this.id_5053 = 0;
        this.id_5438 = 1;
        this.id_10777 = 1;
        this.clearHistory();
    }

    private void id_10790(Matrix4f matrix, float var2, float var3, float var4, float softBend, int bendSmoothness, int surfaceSmoothness, float var8, float var9, int color, int[] values) {
        int var12 = color >> 16 & 0xFF;
        int var13 = color >> 8 & 0xFF;
        int var14 = color & 0xFF;
        int alpha = MathHelper.clamp(Math.round(var8 * 255.0F), 0, 255);
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.TRIANGLES, VertexFormats.POSITION_COLOR);
        int var17 = 0;

        for (byte var18 = -1; var18 <= 1; var18 += 2) {
            for (byte var19 = -1; var19 <= 1; var19 += 2) {
                for (byte var20 = -1; var20 <= 1; var20 += 2) {
                    int value = values[var17++];
                    int red = this.lerpChannel(value >> 16 & 0xFF, var12, var9);
                    int green = this.lerpChannel(value >> 8 & 0xFF, var13, var9);
                    int blue = this.lerpChannel(value & 0xFF, var14, var9);
                    float x = var18 * var2;
                    float var26 = var19 * var2;
                    float z = var20 * var2;
                    this.addTriangle(buffer, matrix, x, var26, z, var4, surfaceSmoothness, red, green, blue, alpha);
                    this.addTriangle(buffer, matrix, x, var26, z, var18, var19, var20, 0, var3, var2, softBend, var4, bendSmoothness, surfaceSmoothness, red, green, blue, alpha);
                    this.addTriangle(buffer, matrix, x, var26, z, var18, var19, var20, 1, var3, var2, softBend, var4, bendSmoothness, surfaceSmoothness, red, green, blue, alpha);
                    this.addTriangle(buffer, matrix, x, var26, z, var18, var19, var20, 2, var3, var2, softBend, var4, bendSmoothness, surfaceSmoothness, red, green, blue, alpha);
                }
            }
        }

        BufferRenderer.drawWithGlobalProgram(buffer.end());
    }

    private double Cls_454(int var1, long now, TargetEspModule targetEspModule) {
        long var5 = 0L;
        double var7 = 0.0;
        double delta = 0.0;
        double var11 = 0.0;

        if (LauncherSession.isVerified()) {
            var5 = this.id_10775[var1];
            if (var5 <= 0L) {
                this.id_0482[var1] = this.id_5493[var1];
                var11 = this.id_0482[var1];
            } else {
                var7 = MathHelper.clamp((double)(now - this.id_9482[var1]) / var5, 0.0, 1.0);
                if (var7 >= 1.0) {
                    delta = MathHelper.wrapDegrees(this.id_5493[var1]);
                    this.id_0482[var1] = delta;
                    this.Cls_792[var1] = delta;
                    this.id_5493[var1] = delta;
                    this.id_10775[var1] = 0L;
                    var11 = this.id_0482[var1];
                } else {
                    delta = this.id_10803(var7, targetEspModule);
                    this.id_0482[var1] = MathHelper.lerp(delta, this.Cls_792[var1], this.id_5493[var1]);
                    var11 = this.id_0482[var1];
                }
            }

            return var11;
        }

        LauncherSession.markUnverified();
        throw null;
    }

    private float id_10789(long now, int id, TargetEspModule targetEspModule) {
        if (targetEspModule.getHitFlash().isEnabled() && id == this.id2 && this.lastTime2 != -9223372036854775808L) {
            long var5 = Math.max(1L, Math.round(targetEspModule.getHitDuration().getValue())) * 1000000L;
            float var7 = MathHelper.clamp((float)(now - this.lastTime2) / (float)var5, 0.0F, 1.0F);
            float var8 = 1.0F - this.id_10799(var7);
            return MathHelper.clamp(var8 * targetEspModule.getHitFlashStrength().getValue(), 0.0F, 1.0F);
        } else {
            return 0.0F;
        }
    }

    private double getElapsedSeconds(long now) {
        return (now - this.lastTime) / 1.0E9;
    }

    private void addTriangle(BufferBuilder buffer, Matrix4f matrix, float x, float var4, float z, float var6, int surfaceSmoothness, int red, int green, int blue, int alpha) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        float[] valuese = VALUESES[surfaceSmoothness];
        float[] values = VALUESES2[surfaceSmoothness];
        float[] values2 = VALUESES3[surfaceSmoothness];
        float[] values3 = VALUESES4[surfaceSmoothness];
        int var16 = values2.length - 1;

        for (int i = 0; i < var16; i++) {
            float var18 = var6 * values2[i];
            float y = var4 + var6 * values3[i];
            float var20 = var6 * values2[i + 1];
            float y2 = var4 + var6 * values3[i + 1];

            for (int j = 0; j < surfaceSmoothness; j++) {
                int var23 = j + 1 == surfaceSmoothness ? 0 : j + 1;
                float x4 = x + var18 * valuese[j];
                float z4 = z + var18 * values[j];
                float x5 = x + var18 * valuese[var23];
                float z5 = z + var18 * values[var23];
                float x3 = x + var20 * valuese[j];
                float z3 = z + var20 * values[j];
                float x2 = x + var20 * valuese[var23];
                float z2 = z + var20 * values[var23];
                if (i == 0) {
                    this.addTriangle(buffer, matrix, x, y, z, x2, y2, z2, x3, y2, z3, red, green, blue, alpha);
                } else if (i == var16 - 1) {
                    this.addTriangle(buffer, matrix, x4, y, z4, x5, y, z5, x, y2, z, red, green, blue, alpha);
                } else {
                    this.addTriangle(buffer, matrix, x4, y, z4, x5, y, z5, x2, y2, z2, red, green, blue, alpha);
                    this.addTriangle(buffer, matrix, x4, y, z4, x2, y2, z2, x3, y2, z3, red, green, blue, alpha);
                }
            }
        }
    }

    private void addTriangle(
        BufferBuilder buffer,
        Matrix4f matrix,
        float x22,
        float var4,
        float z2,
        float x3,
        float var7,
        float z,
        float var9,
        int surfaceSmoothness,
        int red,
        int green,
        int blue,
        int alpha
    ) {
        float var15 = x3 - x22;
        float var16 = var7 - var4;
        float var17 = z - z2;
        float x = var15 * var15 + var16 * var16 + var17 * var17;
        if (!(x <= 1.0E-8F)) {
            float var19 = MathHelper.inverseSqrt(x);
            var15 *= var19;
            var16 *= var19;
            var17 *= var19;
            float var20 = var9 * 0.55F;
            float var21 = x22 - var15 * var20;
            float var22 = var4 - var16 * var20;
            float var23 = z2 - var17 * var20;
            float var24 = x3 + var15 * var20;
            float var25 = var7 + var16 * var20;
            float var26 = z + var17 * var20;
            float var27;
            float var28;
            float var29;
            if (Math.abs(var16) < 0.9F) {
                var27 = -var17;
                var28 = 0.0F;
                var29 = var15;
            } else {
                var27 = 0.0F;
                var28 = var17;
                var29 = -var16;
            }

            float x2 = var27 * var27 + var28 * var28 + var29 * var29;
            float var31 = MathHelper.inverseSqrt(x2);
            var27 *= var31;
            var28 *= var31;
            var29 *= var31;
            float var32 = var16 * var29 - var17 * var28;
            float var33 = var17 * var27 - var15 * var29;
            float var34 = var15 * var28 - var16 * var27;
            float[] valuese = VALUESES[surfaceSmoothness];
            float[] values = VALUESES2[surfaceSmoothness];

            for (int i = 0; i < surfaceSmoothness; i++) {
                int var38 = i + 1 == surfaceSmoothness ? 0 : i + 1;
                float var39 = (var27 * valuese[i] + var32 * values[i]) * var9;
                float var40 = (var28 * valuese[i] + var33 * values[i]) * var9;
                float var41 = (var29 * valuese[i] + var34 * values[i]) * var9;
                float var42 = (var27 * valuese[var38] + var32 * values[var38]) * var9;
                float var43 = (var28 * valuese[var38] + var33 * values[var38]) * var9;
                float var44 = (var29 * valuese[var38] + var34 * values[var38]) * var9;
                this.addTriangle(buffer, matrix, var21 + var39, var22 + var40, var23 + var41, var24 + var39, var25 + var40, var26 + var41, var24 + var42, var25 + var43, var26 + var44, red, green, blue, alpha);
                this.addTriangle(buffer, matrix, var21 + var39, var22 + var40, var23 + var41, var24 + var42, var25 + var43, var26 + var44, var21 + var42, var22 + var43, var23 + var44, red, green, blue, alpha);
            }
        }
    }

    private double id_1915(double var1, double hitRotation) {
        double var5 = 0.0;

        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (hitRotation <= 0.0) {
            var5 = var1;
        } else {
            var5 = Math.rint(var1 / hitRotation) * hitRotation;
        }

        return var5;
    }

    private double id_10803(double var1, TargetEspModule targetEspModule) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (targetEspModule.getRotationEasing().isSelected("Linear")) {
            return var1;
        } else if (targetEspModule.getRotationEasing().isSelected("Snappy")) {
            double var4 = 1.0 - var1;
            return 1.0 - var4 * var4 * var4 * var4;
        } else {
            return this.id_10611(var1);
        }
    }

    private int id_10791(TargetEspModule targetEspModule) {
        if (targetEspModule.getRotationAxis().isSelected("Sideways")) {
            return 1;
        }

        if (targetEspModule.getRotationAxis().isSelected("Flip")) {
            return 0;
        }

        if (targetEspModule.getRotationAxis().isSelected("Roll")) {
            return 2;
        }

        if (targetEspModule.getRotationAxis().isSelected("Random")) {
            return ThreadLocalRandom.current().nextInt(3);
        }

        int var2 = this.id_5438;

        this.id_5438 = switch (this.id_5438) {
            case 0 -> 2;
            case 1 -> 0;
            default -> 1;
        };
        return var2;
    }

    private float id_10799(float var1) {
        if (LauncherSession.isVerified()) {
            return var1 * var1 * (3.0F - 2.0F * var1);
        }

        LauncherSession.markUnverified();
        throw null;
    }

    private void clearHistory() {
        int var1 = 0;

        var1 = 0;
        while (!(var1 >= 3)) {
            this.Cls_792[var1] = 0.0;
            this.id_5493[var1] = 0.0;
            this.id_0482[var1] = 0.0;
            this.id_9482[var1] = 0L;
            this.id_10775[var1] = 0L;
            var1++;
        }
    }

    private int lerpChannel(int var1, int var2, float var3) {
        return MathHelper.clamp(Math.round(var1 + (var2 - var1) * var3), 0, 255);
    }

    private void startTracking(int id) {
        this.id3 = id;
        this.id_5438 = 1;
        this.id_10777 = 1;
        this.id2 = -2147483648;
        this.lastTime2 = -9223372036854775808L;
        this.clearHistory();
    }
}
