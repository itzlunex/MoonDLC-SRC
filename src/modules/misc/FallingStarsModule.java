package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "FallingStars", category = ModuleCategory.id_2775, desc = "Falling stars with ground physics")
public class FallingStarsModule extends ModuleBase {
    private static FallingStarsModule id_1804;
    private final Cls_366 id_1805 = new Cls_366(this, "Amount")
        .id_0154(5.0F)
        .id_0155(100.0F)
        .id_0156(1.0F)
        .id_0157(30.0F);
    private final Cls_366 id_1806 = new Cls_366(this, "Speed")
        .id_0154(1.0F)
        .id_0155(10.0F)
        .id_0156(0.5F)
        .id_0157(3.0F);
    private final Cls_366 id_1807 = new Cls_366(this, "Size")
        .id_0154(1.0F)
        .id_0155(8.0F)
        .id_0156(0.5F)
        .id_0157(3.0F);
    private final Cls_366 id_1808 = new Cls_366(this, "Trail")
        .id_0154(1.0F)
        .id_0155(15.0F)
        .id_0156(1.0F)
        .id_0157(6.0F);
    private final Cls_366 id_1809 = new Cls_366(this, "Opacity")
        .id_0154(50.0F)
        .id_0155(255.0F)
        .id_0156(5.0F)
        .id_0157(200.0F);
    private final Cls_366 id_1810 = new Cls_366(this, "Radius")
        .id_0154(5.0F)
        .id_0155(50.0F)
        .id_0156(1.0F)
        .id_0157(20.0F);
    private final Cls_366 id_1811 = new Cls_366(this, "Height")
        .id_0154(5.0F)
        .id_0155(40.0F)
        .id_0156(1.0F)
        .id_0157(15.0F);
    private final Cls_214 id_1812 = new Cls_214(this, "Physics").id_0305(true);
    private final Cls_366 id_1813 = new Cls_366(this, "Bounciness", this::id_1814)
        .id_0154(0.1F)
        .id_0155(0.95F)
        .id_0156(0.05F)
        .id_0157(0.6F);
    private final Cls_366 id_1815 = new Cls_366(this, "Friction", this::id_1816)
        .id_0154(0.5F)
        .id_0155(0.99F)
        .id_0156(0.05F)
        .id_0157(0.85F);
    private final Cls_214 ArrowsModule = new Cls_214(this, "Theme Color").id_0305(true);
    private final Cls_208 id_1817 = new Cls_208(this, "Color", this::id_1818)
        .id_0303(
            new Cls_349(
                255.0F,
                180.0F,
                255.0F,
                255.0F
            )
        );
    private final Cls_214 id_1819 = new Cls_214(this, "Glow").id_0305(true);
    private final CopyOnWriteArrayList<id_1832> id_0283 = new CopyOnWriteArrayList<>();
    private long id_1820 = 0L;
    private static Identifier id_1821 = Moondlc.id("images/particles/glow.png");
    private static Identifier id_1822 = Moondlc.id("images/particles/star.png");
    private final Cls_255<Cls_024> id_1823 = this::id_1824;
    private final Cls_255<Cls_657> id_1825 = this::id_1826;
    private static final int id_1827 = -545131431;
    private static final int id_1828 = 1071413969;

    public FallingStarsModule() {
        id_1804 = this;
    }

    @Override
    public void nc() {
        this.id_0283.clear();
    }

    private static Cls_349 Cls_432(Cls_208 var0) {
        return var0.id_0337();
    }

    private void id_1826(Cls_657 var1) {
        if (!this.id_0283.isEmpty() && mc.getEntityRenderDispatcher() != null && mc.getEntityRenderDispatcher().camera != null) {
            try {
                MatrixStack var2 = var1.id_0335();
                float var3 = var1.id_0333();
                var2.push();
                this.id_1831(var2, var3);
                RenderSystem.enableBlend();
                RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
                RenderSystem.enableDepthTest();
                RenderSystem.depthMask(false);
                RenderSystem.setShaderTexture(0, id_1821);
                RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
                BufferBuilder var4 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

                for (id_1832 var6 : this.id_0283) {
                    this.id_1833(var2, var4, var6, var3);
                }

                BuiltBuffer var12 = var4.endNullable();
                if (var12 != null) {
                    BufferRenderer.drawWithGlobalProgram(var12);
                }

                if (this.id_1819.id_0179()) {
                    RenderSystem.setShaderTexture(0, id_1822);
                    RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
                    BufferBuilder var13 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

                    for (id_1832 var8 : this.id_0283) {
                        this.id_1834(var2, var13, var8, var3);
                    }

                    BuiltBuffer var14 = var13.endNullable();
                    if (var14 != null) {
                        BufferRenderer.drawWithGlobalProgram(var14);
                    }
                }

                RenderSystem.depthMask(true);
                RenderSystem.defaultBlendFunc();
                RenderSystem.disableDepthTest();
                RenderSystem.disableBlend();
                var2.pop();
            } catch (Exception var11) {
                Moondlc.id_0872.error("Error rendering FallingStars", var11);
            }
        }
    }

    private boolean id_1818() {
        return this.ArrowsModule.id_0179();
    }

    private static double id_1835(ClientPlayerEntity var0) {
        return var0.getZ();
    }

    private boolean id_1816() {
        return !this.id_1812.id_0179();
    }

    private void id_1824(Cls_024 var1) {
        if (mc.player != null && mc.world != null) {
            try {
                this.id_0283.removeIf(id_1832::id_1839);
                long var2 = System.currentTimeMillis();
                if (var2 - this.id_1820 > (100L)) {
                    this.id_1820 = var2;
                    int var4 = (int)this.id_1805.id_1840();
                    int var5 = Math.min(var4 - this.id_0283.size(), 3);

                    for (int var6 = 0; var6 < var5; var6++) {
                        this.id_1841();
                    }
                }

                for (id_1832 var11 : this.id_0283) {
                    var11.id_1842();
                }
            } catch (Exception var9) {
                Moondlc.id_0872.error("Error in FallingStars tick listener", var9);
            }
        }
    }

    private void id_1841() {
        if (mc.player != null) {
            ThreadLocalRandom var1 = ThreadLocalRandom.current();
            float var2 = id_1843(this.id_1810);
            float var3 = this.id_1811.id_1840();
            double var4 = mc.player.getX() + var1.nextDouble(-var2, var2);
            double var6 = mc.player.getY() + var1.nextDouble(var3 * 0.5, var3);
            double var8 = id_1835(mc.player) + var1.nextDouble(-var2, var2);
            float var10 = this.id_1806.id_1840();
            float var11 = var1.nextFloat(-0.02F, 0.02F)
                * var10;
            float var12 = -id_1844(var1, 0.05F, 0.12F) * var10;
            float var13 = var1.nextFloat(-0.02F, 0.02F) * var10;
            Cls_349 var14 = this.id_1846(var1.nextInt(360));
            float var15 = var1.nextFloat(0.0F, 360.0F);
            float var16 = var1.nextFloat(30.0F, 100.0F)
                * (var1.nextBoolean() ? 1 : -1);
            float var17 = var1.nextFloat(id_1849(id_1850(-2065543748) ^ 2113029921), 7.0F);
            this.id_0283.add(new id_1832(this, (float)var4, (float)var6, (float)var8, var11, var12, var13, var14, var15, var16, var17));
        }
    }

    private boolean id_1814() {
        return !this.id_1812.id_0179();
    }

    private Cls_349 id_1846(int var1) {
        Cls_349 var2 = null;

        if (id_1851(this.ArrowsModule)) {
            var2 = id_1852(id_1853(var1).getRGB());
        } else {
            var2 = Cls_432(this.id_1817);
        }

        return var2;
    }

    private void id_1833(MatrixStack var1, BufferBuilder var2, id_1832 var3, float var4) {
        float var5 = this.id_1807.id_1840();
        float var6 = 0.07F;
        double var7 = id_1854(var3.id_1855, var3.id_1856, var4) - mc.getEntityRenderDispatcher().camera.getPos().getX();
        double var9 = id_1854(var3.Cls_241, var3.Cls_696, var4) - mc.getEntityRenderDispatcher().camera.getPos().getY();
        double var11 = id_1854(var3.Cls_737, var3.id_0836, var4) - mc.getEntityRenderDispatcher().camera.getPos().getZ();
        float var13 = (float)(System.currentTimeMillis() - var3.id_1857) / (var3.id_1858 * 1000.0F);
        float var14;
        if (var13 < 0.1F) {
            var14 = var13 / 0.1F;
        } else if (var13 > 0.7F) {
            var14 = Math.max(0.0F, (1.0F - var13) / 0.3F);
        } else {
            var14 = 1.0F;
        }

        var14 *= this.id_1809.id_1840() / 255.0F;
        int var15 = var3.Cls_468.Cls_623();
        int var16 = var15 >> 16 & 0xFF;
        int var17 = var15 >> 8 & 0xFF;
        int var18 = var15 & 0xFF;
        int var19 = (int)(var14 * 255.0F);
        int var20 = var19 << 24 | var16 << 16 | var17 << 8 | var18;
        var1.push();
        var1.translate(var7, var9, var11);
        var1.scale(var6, var6, var6);
        var1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-mc.gameRenderer.getCamera().getYaw()));
        var1.multiply(RotationAxis.POSITIVE_X.rotationDegrees(mc.gameRenderer.getCamera().getPitch()));
        var1.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var3.id_1859));
        Matrix4f var21 = var1.peek().getPositionMatrix();
        float var22 = var5 / 2.0F;
        var2.vertex(var21, -var22, var22, 0.0F).texture(0.0F, 1.0F).color(var20);
        var2.vertex(var21, var22, var22, 0.0F).texture(1.0F, 1.0F).color(var20);
        var2.vertex(var21, var22, -var22, 0.0F).texture(1.0F, 0.0F).color(var20);
        var2.vertex(var21, -var22, -var22, 0.0F).texture(0.0F, 0.0F).color(var20);
        var1.pop();
    }

    private static double id_1854(double var0, double var2, double var4) {
        return var0 + (var2 - var0) * var4;
    }

    private static float id_1844(ThreadLocalRandom var0, float var1, float var2) {
        return var0.nextFloat(var1, var2);
    }

    private void id_1834(MatrixStack var1, BufferBuilder var2, id_1832 var3, float var4) {
        float var5 = this.id_1807.id_1840() * 2.5F;
        float var6 = 0.07F;
        double var7 = id_1854(var3.id_1855, var3.id_1856, var4) - mc.getEntityRenderDispatcher().camera.getPos().getX();
        double var9 = id_1854(var3.Cls_241, var3.Cls_696, var4) - mc.getEntityRenderDispatcher().camera.getPos().getY();
        double var11 = id_1854(var3.Cls_737, var3.id_0836, var4) - mc.getEntityRenderDispatcher().camera.getPos().getZ();
        float var13 = (float)(System.currentTimeMillis() - var3.id_1857) / (var3.id_1858 * 1000.0F);
        float var14;
        if (var13 < 0.1F) {
            var14 = var13 / 0.1F;
        } else if (var13 > 0.7F) {
            var14 = Math.max(0.0F, (1.0F - var13) / 0.3F);
        } else {
            var14 = 1.0F;
        }

        var14 *= this.id_1809.id_1840() / 255.0F * 0.3F;
        int var15 = var3.Cls_468.Cls_623();
        int var16 = var15 >> 16 & 0xFF;
        int var17 = var15 >> 8 & 0xFF;
        int var18 = var15 & 0xFF;
        int var19 = (int)(var14 * 255.0F);
        int var20 = var19 << 24 | var16 << 16 | var17 << 8 | var18;
        var1.push();
        var1.translate(var7, var9, var11);
        var1.scale(var6, var6, var6);
        var1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-mc.gameRenderer.getCamera().getYaw()));
        var1.multiply(RotationAxis.POSITIVE_X.rotationDegrees(mc.gameRenderer.getCamera().getPitch()));
        Matrix4f var21 = var1.peek().getPositionMatrix();
        float var22 = var5 / 2.0F;
        var2.vertex(var21, -var22, var22, 0.0F).texture(0.0F, 1.0F).color(var20);
        var2.vertex(var21, var22, var22, 0.0F).texture(1.0F, 1.0F).color(var20);
        var2.vertex(var21, var22, -var22, 0.0F).texture(1.0F, 0.0F).color(var20);
        var2.vertex(var21, -var22, -var22, 0.0F).texture(0.0F, 0.0F).color(var20);
        var1.pop();
    }

    private static Color id_1853(int var0) {
        return Cls_217.id_1860(var0);
    }

    private static Cls_349 id_1852(int var0) {
        return Cls_349.id_1261(var0);
    }

    private static int id_1850(int var0) {
        return Integer.reverse(var0);
    }

    private void id_1831(MatrixStack var1, float var2) {
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(false);

        for (id_1832 var4 : this.id_0283) {
            if (!var4.id_1861.isEmpty()) {
                float var5 = (float)(System.currentTimeMillis() - var4.id_1857) / (var4.id_1858 * 1000.0F);
                float var6;
                if (var5 < 0.1F) {
                    var6 = var5 / 0.1F;
                } else if (var5 > 0.7F) {
                    var6 = Math.max(0.0F, (1.0F - var5) / 0.3F);
                } else {
                    var6 = 1.0F;
                }

                var6 *= this.id_1809.id_1840() / 255.0F;
                BufferBuilder var7 = Tessellator.getInstance().begin(DrawMode.DEBUG_LINE_STRIP, VertexFormats.POSITION_COLOR);

                for (int var8 = 0; var8 < var4.id_1861.size(); var8++) {
                    float[] var9 = (float[])var4.id_1861.get(var8);
                    double var10 = var9[0] - mc.getEntityRenderDispatcher().camera.getPos().getX();
                    double var12 = var9[1] - mc.getEntityRenderDispatcher().camera.getPos().getY();
                    double var14 = var9[2] - mc.getEntityRenderDispatcher().camera.getPos().getZ();
                    float var16 = var6 * ((float)(var8 + 1) / var4.id_1861.size()) * 0.7F;
                    int var17 = var4.Cls_468.Cls_623();
                    int var18 = var17 >> 16 & 0xFF;
                    int var19 = var17 >> 8 & 0xFF;
                    int var20 = var17 & 0xFF;
                    int var21 = (int)(var16 * 255.0F);
                    int var22 = var21 << 24 | var18 << 16 | var19 << 8 | var20;
                    Matrix4f var23 = var1.peek().getPositionMatrix();
                    var7.vertex(var23, (float)var10, (float)var12, (float)var14).color(var22);
                }

                double var25 = id_1854(var4.id_1855, var4.id_1856, var2) - mc.getEntityRenderDispatcher().camera.getPos().getX();
                double var26 = id_1854(var4.Cls_241, var4.Cls_696, var2) - mc.getEntityRenderDispatcher().camera.getPos().getY();
                double var27 = id_1854(var4.Cls_737, var4.id_0836, var2) - mc.getEntityRenderDispatcher().camera.getPos().getZ();
                int var28 = var4.Cls_468.Cls_623();
                int var15 = var28 >> 16 & 0xFF;
                int var29 = var28 >> 8 & 0xFF;
                int var30 = var28 & 0xFF;
                int var31 = (int)(var6 * 255.0F);
                int var32 = var31 << 24 | var15 << 16 | var29 << 8 | var30;
                var7.vertex(var1.peek().getPositionMatrix(), (float)var25, (float)var26, (float)var27).color(var32);
                BuiltBuffer var33 = var7.endNullable();
                if (var33 != null) {
                    BufferRenderer.drawWithGlobalProgram(var33);
                }
            }
        }

        RenderSystem.defaultBlendFunc();
    }

    private static float id_1843(Cls_366 var0) {
        return var0.id_1840();
    }

    private static String[] id_1838(String var0) {
        return var0.split("\u0004\u001f", -1);
    }

    private static float id_1849(int var0) {
        return Float.intBitsToFloat(var0);
    }

    private static String[] bv59r9ri6(String var0) {
        return var0.split("\b\u0015", -1);
    }

    public static FallingStarsModule id_0995() {
        return id_1804;
    }

    private static String id_1862(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -198116870) + var2 ^ var5 * 79424647) ^ id_1827) + id_1828);
        }

        return new String(var4);
    }

    private static boolean id_1851(Cls_214 var0) {
        return var0.id_0179();
    }
}
