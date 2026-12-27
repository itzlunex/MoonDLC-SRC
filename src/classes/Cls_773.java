package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;

public class Cls_773 extends Cls_493 {
    public final String id_9392;
    private float id_11174 = 1.0F;
    private float id_9679 = 0.0F;
    private float Cls_149 = 1.0F;
    private boolean id_11175 = false;
    private static final int id_6020 = -147277341;
    private static final int id_11176 = -187667546;

    public Cls_773() {
        this("target/rounded_target_esp");
    }

    public Cls_773(String var1) {
        this.id_9392 = var1;
    }

    private static String id_9242(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -972543803) + var5 ^ id_6020, 11) ^ var2 + id_11176);
        }

        return new String(var4);
    }

    @Override
    public void id_0448() {
        if (id_4035 != null && this.id_4034()) {
            float var1 = TargetEspModule.Cls_479().id_5035().id_0175();
            this.id_9679 = this.id_11174;
            if (id_4042.id_1127() > 0.8) {
                this.id_11174 = this.id_11174 + this.Cls_149 * var1;
                if (this.Cls_149 > 25.0F * Math.max(var1, 0.1F)) {
                    this.id_11175 = true;
                }

                if (this.Cls_149 < -25.0F * Math.max(var1, 0.1F)) {
                    this.id_11175 = false;
                }
            }

            this.Cls_149 = (float)((this.id_11175 ? this.Cls_149 - 0.5F * var1 : this.Cls_149 + 0.5F * var1) * id_4042.id_1127());
        }
    }

    @Override
    public void Cls_562(Cls_657 var1) {
        if (id_4035 != null && this.id_4034()) {
            Camera var2 = mc.gameRenderer.getCamera();
            double var3 = Cls_493.id_4036() - var2.getPos().x;
            double var5 = Cls_493.id_4040() - var2.getPos().y;
            double var7 = Cls_493.id_4037() - var2.getPos().z;
            double var9 = Cls_798.id_7414(this.id_8360, id_8358.id_1127()) * TargetEspModule.Cls_479().id_5333().id_0175() * this.id_1501(var1.id_0333());
            MatrixStack var11 = new MatrixStack();
            RenderSystem.disableDepthTest();
            RenderSystem.disableCull();
            var11.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var2.getPitch()));
            var11.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var2.getYaw() + 180.0F));
            var11.translate(var3, var5 + id_4035.getHeight() / 2.0F, var7);
            var11.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-var2.getYaw()));
            var11.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var2.getPitch()));
            var11.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(Cls_798.id_7414(this.id_9679, this.id_11174)));
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
            RenderSystem.setShaderTexture(0, Cls_713.id_3822(this.id_9392));
            var11.translate(-var9 / 2.0, -var9 / 2.0, -0.01);
            Matrix4f var12 = var11.peek().getPositionMatrix();
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            int var13 = (int)(id_4042.id_1127() * TargetEspModule.Cls_479().Cls_167().id_0175() * 255.0);
            int var14 = TargetEspModule.Cls_479().id_4041(var13).getRGB();
            int var15 = TargetEspModule.Cls_479().id_8182(var13).getRGB();
            BufferBuilder var16 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            var16.vertex(var12, 0.0F, (float)var9, 0.0F).texture(0.0F, 1.0F).color(var14);
            var16.vertex(var12, (float)var9, (float)var9, 0.0F).texture(1.0F, 1.0F).color(var15);
            var16.vertex(var12, (float)var9, 0.0F, 0.0F).texture(1.0F, 0.0F).color(var14);
            var16.vertex(var12, 0.0F, 0.0F, 0.0F).texture(0.0F, 0.0F).color(var15);
            BufferRenderer.drawWithGlobalProgram(var16.end());
            RenderSystem.enableCull();
            RenderSystem.enableDepthTest();
            RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE_MINUS_SRC_ALPHA);
            RenderSystem.disableBlend();
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        }
    }

    @Override
    public boolean id_5399() {
        return true;
    }

    private static String[] tp5ar3ydixm(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String[] id_11178(String var0) {
        return var0.split("\u0002\u0018", -1);
    }
}
