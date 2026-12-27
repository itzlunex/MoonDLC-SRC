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

@ModuleInfo(name = "Pearl Particles", category = ModuleCategory.id_2772, desc = "Creates a particle trail behind ender pearls")
public class PearlParticlesModule extends ModuleBase {
    private final Cls_208 id_1013 = new Cls_208(this, "Color")
        .id_0303(
            new Cls_349(
                120.0F,
                179.0F,
                255.0F,
                255.0F
            )
        )
        .id_1014(false);
    private final Cls_366 id_1015 = new Cls_366(this, "Spawn Rate")
        .id_0154(1.0F)
        .id_0155(10.0F)
        .id_0156(1.0F)
        .id_0157(10.0F);
    private final Cls_366 id_1016 = new Cls_366(this, "Size")
        .id_0154(0.05F)
        .id_0155(0.5F)
        .id_0156(0.01F)
        .id_0157(0.3F);
    public final Cls_366 id_1017 = new Cls_366(this, "Lifetime")
        .id_0154(0.5F)
        .id_0155(3.0F)
        .id_0156(0.1F)
        .id_0157(0.5F);
    private final Cls_366 id_1018 = new Cls_366(this, "Spread")
        .id_0154(0.01F)
        .id_0155(0.2F)
        .id_0156(0.01F)
        .id_0157(0.2F);
    private final Cls_366 id_1019 = new Cls_366(this, "Gravity")
        .id_0154(0.0F)
        .id_0155(0.03F)
        .id_0156(0.001F)
        .id_0157(0.008F);
    private final Cls_366 id_1020 = new Cls_366(this, "Fade Speed")
        .id_0154(0.3F)
        .id_0155(2.0F)
        .id_0156(0.1F)
        .id_0157(2.0F);
    private final Cls_214 id_1021 = new Cls_214(this, "Color Animation").id_0305(false);
    private final Map<Object, Object> id_1022 = new HashMap<>();
    private final List<Cls_233> id_1023 = new ArrayList<>();
    private final Identifier id_1024 = Moondlc.id("images/particles/bloom.png");
    private final Cls_255<Cls_024> id_1025 = this::id_1026;
    private final Cls_255<Cls_657> id_1027 = this::id_1028;
    private static final int id_1029 = -1867075831;
    private static final int id_1030 = 1067595100;

    @Override
    public void nt() {
        this.id_1022.clear();
        this.id_1023.clear();
    }

    @Override
    public void nc() {
        if (!Cls_834.id_0021()) {
            id_1034();
            throw null;
        }

        this.id_1022.clear();
        this.id_1023.clear();
    }

    private void id_1035(Vec3d var1) {
        if (!Cls_834.id_0021()) {
            id_1036();
        }

        ThreadLocalRandom var2 = ThreadLocalRandom.current();
        int var3 = Math.round(this.id_1015.id_0175());
        float var4 = this.id_1018.id_0175();
        float var5 = this.id_1019.id_0175();

        for (int var6 = 0; var6 < var3; var6++) {
            this.id_1023
                .add(
                    new Cls_233(
                        this,
                        var1,
                        var2.nextFloat(-var4, var4),
                        var2.nextFloat(
                            -var4 * 0.25F, var4 * 0.25F
                        ),
                        var2.nextFloat(-var4, var4),
                        var5,
                        this.id_1023.size()
                    )
                );
        }
    }

    private static void id_1034() {
        Cls_834.id_0022();
    }

    private void id_1026(Cls_024 var1) {
        this.id_1039();
    }

    private void id_1039() {
        if (mc.player != null && mc.world != null) {
            this.id_1022.entrySet().removeIf(PearlParticlesModule::Cls_396);

            for (Entity var2 : mc.world.getEntities()) {
                if (var2 instanceof EnderPearlEntity var3) {
                    Vec3d var4 = var3.getPos();
                    if (this.id_1022.containsKey(var3.getId())) {
                        this.id_1035(var4);
                    }

                    this.id_1022.put(var3.getId(), var4);
                }
            }

            Iterator var5 = this.id_1023.iterator();

            while (var5.hasNext()) {
                if (((Cls_233)var5.next()).Cls_449()) {
                    var5.remove();
                }
            }
        } else {
            this.id_1022.clear();
            this.id_1023.clear();
        }
    }

    private void id_1028(Cls_657 var1) {
        this.id_1040(var1);
    }

    private void id_1040(Cls_657 var1) {
        if (!this.id_1023.isEmpty()) {
            Vec3d var2 = mc.gameRenderer.getCamera().getPos();
            float var3 = var1.id_0333();
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.disableCull();
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            RenderSystem.setShaderTexture(0, this.id_1024);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

            try {
                for (Cls_233 var5 : this.id_1023) {
                    this.id_1041(var1.id_0335(), var5, var2, var3);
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

    private double id_1042(double var1, double var3, float var5) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return var1 + (var3 - var1) * var5;
        }
    }

    private void id_1041(MatrixStack var1, Cls_233 var2, Vec3d var3, float var4) {
        double var5 = this.id_1042(var2.id_1043, var2.id_1044, var4) - var3.x;
        double var7 = this.id_1042(var2.id_1045, var2.id_1046, var4) - var3.y;
        double var9 = this.id_1042(var2.id_1047, var2.id_1048, var4) - var3.z;
        float var11 = var2.id_1049();
        float var12 = (float)Math.pow(Math.max(0.0, 1.0 - var11), this.id_1020.id_0175());
        if (!(var12 <= 0.001F)) {
            Color var13 = this.id_1050(var2.id_1051, var12);
            float var14 = this.id_1016.id_0175();
            float var15 = var14 / 2.0F;
            var1.push();
            var1.translate(var5, var7, var9);
            var1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-mc.gameRenderer.getCamera().getYaw()));
            var1.multiply(RotationAxis.POSITIVE_X.rotationDegrees(mc.gameRenderer.getCamera().getPitch()));
            Matrix4f var16 = var1.peek().getPositionMatrix();
            BufferBuilder var17 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            var17.vertex(var16, -var15, var15, 0.0F)
                .texture(0.0F, 1.0F)
                .color(var13.getRed(), var13.getGreen(), var13.getBlue(), var13.getAlpha());
            var17.vertex(var16, var15, var15, 0.0F)
                .texture(1.0F, 1.0F)
                .color(var13.getRed(), var13.getGreen(), var13.getBlue(), var13.getAlpha());
            var17.vertex(var16, var15, -var15, 0.0F)
                .texture(1.0F, 0.0F)
                .color(var13.getRed(), var13.getGreen(), var13.getBlue(), var13.getAlpha());
            var17.vertex(var16, -var15, -var15, 0.0F)
                .texture(0.0F, 0.0F)
                .color(var13.getRed(), var13.getGreen(), var13.getBlue(), var13.getAlpha());
            BufferRenderer.drawWithGlobalProgram(var17.end());
            var1.pop();
        }
    }

    private Color id_1050(int var1, float var2) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        Color var3;
        if (this.id_1021.id_0179()) {
            var3 = Color.getHSBColor(
                (float)(
                        (id_1052() / (12L) + var1 * (16L))
                            % (360L)
                    )
                    / 360.0F,
                Float.intBitsToFloat(Cls_791(1718085222, 11)),
                1.0F
            );
        } else {
            Cls_349 var4 = this.id_1013.id_0337();
            var3 = new Color(Math.round(var4.id_0349()), id_1054(var4.id_0325()), Math.round(var4.id_0352()), Math.round(id_1055(var4)));
        }

        return new Color(var3.getRed(), var3.getGreen(), var3.getBlue(), Math.max(0, Math.min(255, Math.round(var3.getAlpha() * var2))));
    }

    private static boolean Cls_396(Entry var0) {
        return !(mc.world.getEntityById((Integer)var0.getKey()) instanceof EnderPearlEntity);
    }

    private static String[] id_1038(String var0) {
        return var0.split("\u0005\u001b", -1);
    }

    private static String id_0652(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -685391641 ^ var2 - var5) + id_1030, 12) ^ id_1029 + var5 * -348497277);
        }

        return new String(var4);
    }

    private static float id_1055(Cls_349 var0) {
        return var0.id_0326();
    }

    private static long id_1052() {
        return System.currentTimeMillis();
    }

    private static int id_1054(float var0) {
        return Math.round(var0);
    }

    private static int Cls_791(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static void id_1036() {
        Cls_834.id_0022();
    }
}
