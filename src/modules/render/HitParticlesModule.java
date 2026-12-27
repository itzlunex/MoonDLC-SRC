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

@ModuleInfo(name = "Hit Particles", category = ModuleCategory.Cls_213, desc = "Creates particles when you hit or get hit")
public class HitParticlesModule extends ModuleBase {
    private final Cls_575 id_2905 = new Cls_575(this, "Mode");
    private final Cls_743 id_2145 = new Cls_743(this.id_2905, "Orbiz");
    private final Cls_743 id_1729 = new Cls_743(this.id_2905, "Stars");
    private final Cls_743 id_2906 = new Cls_743(this.id_2905, "Hearts");
    private final Cls_743 id_2907 = new Cls_743(this.id_2905, "Bloom");
    public final Cls_208 id_2908 = new Cls_208(this, "Color")
        .id_0303(
            new Cls_349(
                255.0F,
                100.0F,
                100.0F,
                255.0F
            )
        );
    private final Cls_366 id_2909 = new Cls_366(this, "Count")
        .id_0154(3.0F)
        .id_0155(30.0F)
        .id_0156(1.0F)
        .id_0157(15.0F);
    private final Cls_366 id_2910 = new Cls_366(this, "Size")
        .id_0154(0.05F)
        .id_0155(0.5F)
        .id_0156(0.01F)
        .id_0157(0.25F);
    public final Cls_366 id_2911 = new Cls_366(this, "Lifetime")
        .id_0154(0.5F)
        .id_0155(3.0F)
        .id_0156(0.1F)
        .id_0157(1.5F);
    private final Cls_366 id_2912 = new Cls_366(this, "Spread")
        .id_0154(0.02F)
        .id_0155(0.15F)
        .id_0156(0.01F)
        .id_0157(0.08F);
    public final Cls_366 id_2913 = new Cls_366(this, "Gravity")
        .id_0154(0.005F)
        .id_0155(0.03F)
        .id_0156(0.001F)
        .id_0157(0.015F);
    public final Cls_366 id_2914 = new Cls_366(this, "Fade Speed")
        .id_0154(0.3F)
        .id_0155(2.0F)
        .id_0156(0.1F)
        .id_0157(1.0F);
    public final Cls_214 id_2915 = new Cls_214(this, "Color Animation").id_0305(false);
    private final CopyOnWriteArrayList<Cls_632> id_0750 = new CopyOnWriteArrayList<>();
    private int id_2694 = -1;
    private final Cls_255<Cls_048> id_2916 = this::id_2917;
    private final Cls_255<Cls_832> id_2918 = this::id_2919;
    private final Cls_255<Cls_657> id_1512 = this::id_2920;
    private static final int id_1035 = -1663413067;
    private static final int id_2921 = 577110463;

    @Override
    public void nc() {
        this.id_0750.clear();
        this.id_2694 = -1;
    }

    private void id_2924() {
        for (Cls_632 var2 : this.id_0750) {
            if (var2.id_2925()) {
                this.id_0750.remove(var2);
            }
        }
    }

    private void id_2927(MatrixStack var1, Cls_632 var2, float var3) {
        double var4 = this.id_2928(var2.id_2929, var2.id_2930, var3) - mc.gameRenderer.getCamera().getPos().x;
        double var6 = this.id_2928(var2.id_2931, var2.id_0517, var3) - mc.gameRenderer.getCamera().getPos().y + 0.1;
        double var8 = this.id_2928(var2.id_2932, var2.id_0852, var3) - mc.gameRenderer.getCamera().getPos().z;
        float var10 = var2.Cls_789();
        if (!(var10 <= 0.001F)) {
            Color var11 = var2.id_2933(var10 * 0.4F);
            var1.push();
            var1.translate(var4, var6, var8);
            var1.scale(this.id_2910.id_0175(), this.id_2910.id_0175(), this.id_2910.id_0175());
            var1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-mc.gameRenderer.getCamera().getYaw()));
            var1.multiply(RotationAxis.POSITIVE_X.rotationDegrees(mc.gameRenderer.getCamera().getPitch()));
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
            Matrix4f var12 = var1.peek().getPositionMatrix();

            for (double var16 : new double[]{0.3, 0.5, 0.7}) {
                BufferBuilder var18 = Tessellator.getInstance().begin(DrawMode.TRIANGLE_FAN, VertexFormats.POSITION_COLOR);

                for (int var19 = 0; var19 <= 20; var19++) {
                    float var20 = (float)(Math.sin(var19 * 56.548656F / 180.0F) * var16);
                    float var21 = (float)(Math.cos(var19 * 56.548656F / 180.0F) * var16);
                    var18.vertex(var12, var20, var21, 0.0F)
                        .color(var11.getRed() / 255.0F, var11.getGreen() / 255.0F, var11.getBlue() / 255.0F, var11.getAlpha() / 255.0F);
                }

                BufferRenderer.drawWithGlobalProgram(var18.end());
            }

            RenderSystem.disableBlend();
            var1.pop();
        }
    }

    private void id_2934(MatrixStack var1, Cls_632 var2, float var3) {
        double var4 = this.id_2928(var2.id_2929, var2.id_2930, var3) - mc.gameRenderer.getCamera().getPos().x;
        double var6 = this.id_2928(var2.id_2931, var2.id_0517, var3) - mc.gameRenderer.getCamera().getPos().y + 0.1;
        double var8 = this.id_2928(var2.id_2932, var2.id_0852, var3) - mc.gameRenderer.getCamera().getPos().z;
        float var10 = var2.Cls_789();
        if (!(var10 <= 0.001F)) {
            Color var11 = var2.id_2933(var10);
            float var12 = this.id_2910.id_0175() / 2.0F;
            var1.push();
            var1.translate(var4, var6, var8);
            var1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-mc.gameRenderer.getCamera().getYaw()));
            var1.multiply(RotationAxis.POSITIVE_X.rotationDegrees(mc.gameRenderer.getCamera().getPitch()));
            var1.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var2.id_2935));
            Matrix4f var13 = var1.peek().getPositionMatrix();
            BufferBuilder var14 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            var14.vertex(var13, -var12, var12, 0.0F)
                .texture(0.0F, 1.0F)
                .color(var11.getRed(), var11.getGreen(), var11.getBlue(), var11.getAlpha());
            var14.vertex(var13, var12, var12, 0.0F)
                .texture(1.0F, 1.0F)
                .color(var11.getRed(), var11.getGreen(), var11.getBlue(), var11.getAlpha());
            var14.vertex(var13, var12, -var12, 0.0F)
                .texture(1.0F, 0.0F)
                .color(var11.getRed(), var11.getGreen(), var11.getBlue(), var11.getAlpha());
            var14.vertex(var13, -var12, -var12, 0.0F)
                .texture(0.0F, 0.0F)
                .color(var11.getRed(), var11.getGreen(), var11.getBlue(), var11.getAlpha());
            BufferRenderer.drawWithGlobalProgram(var14.end());
            var1.pop();
        }
    }

    private void id_2917(Cls_048 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (var1.id_0453() instanceof LivingEntity var2 && var2.isAlive()) {
            this.id_2936(var2.getPos().add(0.0, var2.getHeight() / 2.0, 0.0));
        }
    }

    private void id_2936(Vec3d var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        ThreadLocalRandom var2 = ThreadLocalRandom.current();
        int var3 = Math.round(this.id_2909.id_0175());
        float var4 = this.id_2912.id_0175();

        for (int var5 = 0; var5 < var3; var5++) {
            this.id_0750
                .add(
                    new Cls_632(
                        this,
                        var1.x,
                        var1.y,
                        var1.z,
                        var2.nextDouble(-var4, var4),
                        var2.nextDouble(-var4, var4),
                        var2.nextDouble(-var4, var4),
                        var2.nextFloat(0.0F, 360.0F),
                        id_2937(var2, 20.0F, 80.0F),
                        this.id_0750.size()
                    )
                );
        }
    }

    private void id_2920(Cls_657 var1) {
        this.id_2939(var1);
    }

    private void id_2939(Cls_657 var1) {
        if (!this.id_0750.isEmpty() && mc.gameRenderer != null && mc.gameRenderer.getCamera() != null) {
            if (this.id_2145.id_0328()) {
                for (Cls_632 var6 : this.id_0750) {
                    this.id_2927(var1.id_0335(), var6, var1.id_0333());
                }
            } else {
                Identifier var2;
                if (this.id_2906.id_0328()) {
                    var2 = Moondlc.id("images/particles/heart.png");
                } else if (this.id_2907.id_0328()) {
                    var2 = Moondlc.id("images/particles/bloom.png");
                } else {
                    var2 = Moondlc.id("images/particles/star.png");
                }

                RenderSystem.enableBlend();
                RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
                RenderSystem.enableDepthTest();
                RenderSystem.depthMask(false);
                RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
                RenderSystem.setShaderTexture(0, var2);
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

                for (Cls_632 var4 : this.id_0750) {
                    this.id_2934(var1.id_0335(), var4, var1.id_0333());
                }

                RenderSystem.depthMask(true);
                RenderSystem.defaultBlendFunc();
                RenderSystem.disableDepthTest();
                RenderSystem.disableBlend();
            }
        }
    }

    private double id_2928(double var1, double var3, float var5) {
        return var1 + (var3 - var1) * var5;
    }

    private void id_2919(Cls_832 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_2924();
        if (mc.player != null && mc.player.hurtTime == 10 && mc.player.age != this.id_2694) {
            this.id_2694 = mc.player.age;
            this.id_2936(
                mc.player
                    .getPos()
                    .add(0.0, mc.player.getHeight() / 2.0, 0.0)
            );
        }
    }

    private static float id_2937(ThreadLocalRandom var0, float var1, float var2) {
        return var0.nextFloat(var1, var2);
    }

    private static String id_2941(String var0, int var1, int var2, int var3) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ -1049216966) + id_1035 ^ Integer.reverse(var2 + var5 * -1775601981), 4) - id_2921);
        }

        return new String(var4);
    }

    private static String[] y6vhdqzp(String var0) {
        return var0.split("\u0004\u0019", -1);
    }

    private static String[] id_2926(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
