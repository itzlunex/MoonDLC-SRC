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

@ModuleInfo(name = "Click Effect", category = ModuleCategory.Cls_213, desc = "Pop animation on left click")
public class ClickEffectModule extends ModuleBase {
    private final Cls_575 id_10835 = new Cls_575(this, "Mode");
    private final Cls_743 id_6124 = new Cls_743(this.id_10835, "Circle");
    private final Cls_743 id_2444 = new Cls_743(this.id_10835, "Ring");
    private final Cls_743 Cls_533 = new Cls_743(this.id_10835, "Bloom");
    private final Cls_366 id_1518 = new Cls_366(this, "Size")
        .id_0154(5.0F)
        .id_0155(100.0F)
        .id_0156(1.0F)
        .id_0157(20.0F);
    private final Cls_366 id_4642 = new Cls_366(this, "Duration")
        .id_0154(200.0F)
        .id_0155(1500.0F)
        .id_0156(50.0F)
        .id_0157(400.0F);
    private final Cls_366 id_10836 = new Cls_366(this, "Thickness", this::id_10837)
        .id_0154(0.5F)
        .id_0155(15.0F)
        .id_0156(0.5F)
        .id_0157(2.5F);
    private final Cls_366 id_7774 = new Cls_366(this, "Opacity")
        .id_0154(50.0F)
        .id_0155(255.0F)
        .id_0156(5.0F)
        .id_0157(220.0F);
    private final Cls_214 id_10838 = new Cls_214(this, "On Attack").id_0305(true);
    private final Cls_214 id_10839 = new Cls_214(this, "Theme Color").id_0305(true);
    private final Cls_208 id_10840 = new Cls_208(this, "Color 1", this::id_3344)
        .id_0303(
            new Cls_349(
                255.0F,
                50.0F,
                150.0F,
                255.0F
            )
        );
    private final Cls_208 id_10841 = new Cls_208(this, "Color 2", this::id_10842)
        .id_0303(
            new Cls_349(
                50.0F,
                150.0F,
                255.0F,
                255.0F
            )
        );
    private final CopyOnWriteArrayList<Cls_793> id_10226 = new CopyOnWriteArrayList<>();
    private boolean id_10843 = false;
    private final Cls_255<Cls_024> Cls_703 = this::id_10844;
    private final Cls_255<Cls_048> id_0926 = this::id_9193;
    private final Cls_255<Cls_021> id_3918 = this::id_2346;
    private static final int id_10845 = 1449885775;
    private static final int Cls_755 = 545901644;

    @Override
    public void nc() {
        this.id_10226.clear();
    }

    private boolean id_3344() {
        return this.id_10839.id_0179();
    }

    private static float id_5253(Cls_349 var0) {
        return var0.id_0352();
    }

    private boolean id_10837() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_2444.id_0328();
        }
    }

    private static Cls_349 id_10847(Cls_208 var0) {
        return var0.id_0337();
    }

    private static String[] ghg2j4oh7m(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private int id_10848(int var1) {
        if (id_10601()) {
            throw null;
        }

        if (this.id_10839.id_0179()) {
            return Cls_312.AutoToolModule().Cls_623();
        }

        float var2 = (float)(
            (
                    Math.sin(
                            var1 * 0.02
                                + id_10849() * 0.002
                        )
                        + 1.0
                )
                / 2.0
        );
        int var3 = (int)(this.id_10840.id_0337().id_0349() * (1.0F - var2) + Cls_706(this.id_10841).id_0349() * var2);
        int var4 = (int)(id_10847(this.id_10840).id_0325() * (1.0F - var2) + this.id_10841.id_0337().id_0325() * var2);
        int var5 = (int)(id_3852(this.id_10840).id_0352() * (1.0F - var2) + id_5253(this.id_10841.id_0337()) * var2);
        return new Color(var3, var4, var5).getRGB();
    }

    private void id_2346(Cls_021 var1) {
        long var2 = System.currentTimeMillis();
        int var4 = (int)this.id_4642.id_0175();
        this.id_10226.removeIf(varE -> ClickEffectModule.id_9190(var2, var4, varE));
        if (!this.id_10226.isEmpty()) {
            MatrixStack var5 = var1.id_0821().getMatrices();
            float var6 = this.id_1518.id_0175();

            for (Cls_793 var8 : this.id_10226) {
                float var9 = (float)(var2 - var8.id_9107) / var4;
                float var10 = var6 * (1.0F - (float)Math.pow(1.0F - var9, 3.0));
                float var11 = (1.0F - var9) * (this.id_7774.id_0175() / 255.0F);
                int var12 = this.id_10848((int)(var8.id_10851 + var8.id_3370) % (360));
                int var13 = var12 >> 16 & 255;
                int var14 = var12 >> 8 & 255;
                int var15 = var12 & 255;
                int var16 = (int)(var11 * 255.0F);
                Cls_349 var17 = new Cls_349(var13, var14, var15, var16);
                float var18 = var10 * 2.0F;
                if (this.id_6124.id_0328()) {
                    Cls_097.id_1970(var5, var8.id_10851 - var10, var8.id_3370 - var10, var18, var18, Cls_691.all(var10), var17);
                } else if (this.id_2444.id_0328()) {
                    float var19 = Math.max(0.5F, this.id_10836.id_0175() * (1.0F - var9));
                    Cls_097.id_1973(var5, var8.id_10851 - var10, var8.id_3370 - var10, var18, var18, var19, Cls_691.all(var10), var17);
                } else if (this.Cls_533.id_0328()) {
                    RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
                    RenderSystem.setShaderTexture(0, Moondlc.id("textures/images/particles/bloom.png"));
                    RenderSystem.enableBlend();
                    RenderSystem.defaultBlendFunc();
                    Matrix4f var25 = var5.peek().getPositionMatrix();
                    BufferBuilder var20 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
                    float var21 = var10;
                    int var22 = var17.Cls_623();
                    var20.vertex(var25, var8.id_10851 - var21, var8.id_3370 + var21, 0.0F).texture(0.0F, 1.0F).color(var22);
                    var20.vertex(var25, var8.id_10851 + var21, var8.id_3370 + var21, 0.0F).texture(1.0F, 1.0F).color(var22);
                    var20.vertex(var25, var8.id_10851 + var21, var8.id_3370 - var21, 0.0F).texture(1.0F, 0.0F).color(var22);
                    var20.vertex(var25, var8.id_10851 - var21, var8.id_3370 - var21, 0.0F).texture(0.0F, 0.0F).color(var22);
                    BufferRenderer.drawWithGlobalProgram(var20.end());
                }
            }
        }
    }

    private void id_10844(Cls_024 var1) {
        boolean var2 = GLFW.glfwGetMouseButton(mc.getWindow().getHandle(), 0) == 1;
        if (var2 && !this.id_10843) {
            float var3;
            float var4;
            if (mc.currentScreen == null) {
                var3 = mc.getWindow().getScaledWidth() / 2.0F;
                var4 = mc.getWindow().getScaledHeight() / 2.0F;
            } else {
                double var5 = mc.getWindow().getScaleFactor();
                var3 = (float)(mc.mouse.getX() / var5);
                var4 = (float)(mc.mouse.getY() / var5);
            }

            this.id_10226.add(new Cls_793(var3, var4, System.currentTimeMillis()));
        }

        this.id_10843 = var2;
    }

    private static String id_10852(String var0, int var1, int var2, int var3) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1596470617 ^ var2 - var5) + Cls_755, 25) ^ id_10845 + var5 * -1997807945);
        }

        return new String(var4);
    }

    private boolean id_10842() {
        return this.id_10839.id_0179();
    }

    private void id_9193(Cls_048 var1) {
        if (this.id_10838.id_0179()) {
            Entity var2 = var1.id_0453();
            if (var2 instanceof LivingEntity) {
                float var3 = mc.getWindow().getScaledWidth() / 2.0F;
                float var4 = mc.getWindow().getScaledHeight() / 2.0F;
                this.id_10226.add(new Cls_793(var3, var4, System.currentTimeMillis()));
            }
        }
    }

    private static boolean id_9190(long var0, int var2, Cls_793 var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return var0 - var3.id_9107 > var2;
    }

    private static boolean id_10601() {
        return Cls_834.id_0025();
    }

    private static long id_10849() {
        return System.currentTimeMillis();
    }

    private static Cls_349 Cls_706(Cls_208 var0) {
        return var0.id_0337();
    }

    private static Cls_349 id_3852(Cls_208 var0) {
        return var0.id_0337();
    }

    private static String[] id_5152(String var0) {
        return var0.split("\u0005\u000e", -1);
    }
}
