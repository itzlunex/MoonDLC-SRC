package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.Random;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.entity.LivingEntity;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;

public class Cls_731 extends Cls_493 {
    private static final Identifier id_3912 = null;
    private final long id_10706 = System.currentTimeMillis();
    private long id_7956 = System.nanoTime();
    private float id_4843;
    private LivingEntity id_10707;

    @Override
    public void id_0448() {
        LivingEntity var1 = this.id_1493();
        if (var1 != this.id_10707) {
            this.id_10707 = var1;
            this.id_4843 = 0.0F;
            this.id_7956 = System.nanoTime();
        }
    }

    @Override
    public void Cls_562(Cls_657 var1) {
        LivingEntity var2 = this.id_1493();
        float var3 = this.id_1494();
        if (var2 != null && !(var3 <= 0.01F) && this.id_4034()) {
            TargetEspModule var4 = TargetEspModule.Cls_479();
            MatrixStack var5 = var1.id_0335();
            Camera var6 = mc.gameRenderer.getCamera();
            double var7 = Cls_493.id_4036() - var6.getPos().x;
            double var9 = Cls_493.id_4040() - var6.getPos().y;
            double var11 = Cls_493.id_4037() - var6.getPos().z;
            float var13 = var2.getHeight();
            double var14 = (float)System.currentTimeMillis() * var4.id_2415().id_0175() % 1500.0F;
            boolean var16 = var14 > 750.0;
            float var17 = (float)(var14 / 750.0);
            if (var16) {
                var17--;
            } else {
                var17 = 1.0F - var17;
            }

            var17 = var17 < 0.5F ? 2.0F * var17 * var17 : (float)(1.0 - Math.pow(-2.0F * var17 + 2.0F, 2.0) / 2.0);
            double var18 = var13 / 2.0F * (var17 > 0.5F ? 1.0F - var17 : var17) * (var16 ? -1.0F : 1.0F);
            float var20 = var2.hurtTime == 0 ? 0.0F : (var2.hurtTime - var1.id_0333()) / 10.0F;
            long var21 = System.nanoTime();
            float var23 = (float)(var21 - this.id_7956) / 2000000.0F;
            this.id_7956 = var21;
            this.id_4843 += var20 * var23;
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            RenderSystem.setShaderTexture(0, id_3912);
            RenderSystem.enableBlend();
            RenderSystem.blendFuncSeparate(SrcFactor.SRC_ALPHA, DstFactor.ONE, SrcFactor.ZERO, DstFactor.ONE);
            RenderSystem.disableCull();
            RenderSystem.disableDepthTest();
            RenderSystem.depthMask(false);
            var5.push();
            var5.translate(var7, var9 + var13 * var17 + var18, var11);
            BufferBuilder var24 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            int var25 = (int)var4.id_4805().id_0175();
            int var26 = (int)var4.id_8195().id_0175();
            long var27 = (long)((float)(System.currentTimeMillis() - this.id_10706) / (2.5F / Math.max(var4.id_2415().id_0175(), 0.1F)));
            int var29 = var4.id_1505().getRGB();
            int var30 = var4.id_8180().getRGB();

            for (int var31 = 0; var31 < var25; var31++) {
                for (int var32 = 0; var32 < var26; var32++) {
                    var5.push();
                    float var33 = (float)var32 / Math.max(1, var26 - 1);
                    float var34 = this.id_1501(var1.id_0333());
                    float var35 = (0.5F * (1.0F - var33) + 0.5F * var33) * var3 * var4.id_1947().id_0175();
                    float var36 = 0.2F * ((float)var27 + this.id_4843 - var32 * 3.5F) / 15.0F;
                    float var37 = var33 < 0.5F ? var33 * 2.0F : (1.0F - var33) * 2.0F;
                    double var38 = Math.sin(var37 * 3.141592653589793) * var4.id_3450().id_0175() * var34;
                    Random var40 = new Random(var32 * 12345L);
                    double var41 = (var40.nextDouble() - 0.5) * var38;
                    double var43 = (var40.nextDouble() - 0.5) * var38;
                    double var45 = (var40.nextDouble() - 0.5) * var38;
                    double var47 = var41 * var3 - var41;
                    double var49 = var43 * var3 - var43;
                    double var51 = var45 * var3 - var45;
                    double var53 = var4.Cls_470().id_0175() * var34;
                    switch (var31) {
                        case 0:
                            var5.translate(Math.cos(var36) * var53 + var47, var49, Math.sin(var36) * var53 + var51);
                            break;
                        case 1:
                            var5.translate(-Math.sin(var36) * var53 + var47, var49, Math.cos(var36) * var53 + var51);
                            break;
                        case 2:
                            var5.translate(-Math.cos(var36) * var53 + var47, var49, -Math.sin(var36) * var53 + var51);
                            break;
                        case 3:
                            var5.translate(Math.sin(var36) * var53 + var47, var49, -Math.cos(var36) * var53 + var51);
                    }

                    float var55 = var35 * 0.5F * var34;
                    int var56 = Cls_117.Cls_620(var29, var30, (var31 + var33) / Math.max(1, var25));
                    int var57 = this.id_7579(var56, MathHelper.clamp(var3 * 1.55F, 0.0F, 1.0F));
                    var5.multiply(var6.getRotation());
                    Matrix4f var58 = var5.peek().getPositionMatrix();
                    var24.vertex(var58, -var55, -var55, 0.0F).texture(1.0F, 1.0F).color(var57);
                    var24.vertex(var58, var55, -var55, 0.0F).texture(0.0F, 1.0F).color(var57);
                    var24.vertex(var58, var55, var55, 0.0F).texture(0.0F, 0.0F).color(var57);
                    var24.vertex(var58, -var55, var55, 0.0F).texture(1.0F, 0.0F).color(var57);
                    var5.pop();
                }
            }

            BufferRenderer.drawWithGlobalProgram(var24.end());
            var5.pop();
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask(true);
            RenderSystem.disableBlend();
            RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE_MINUS_SRC_ALPHA);
            RenderSystem.enableCull();
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        }
    }

    private static String[] id_8898(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String[] pyqtw695wuvf8i(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private int id_7579(int var1, float var2) {
        int var3 = MathHelper.clamp(Math.round(var2 * 255.0F), 0, 255);
        return var3 << 24 | var1 & (16777215);
    }
}
