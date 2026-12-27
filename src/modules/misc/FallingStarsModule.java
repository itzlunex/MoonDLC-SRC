package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_10142;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_7833;
import net.minecraft.class_9801;
import net.minecraft.class_293.class_5596;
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
    private static class_2960 id_1821 = Moondlc.id("images/particles/glow.png");
    private static class_2960 id_1822 = Moondlc.id("images/particles/star.png");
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
        if (!this.id_0283.isEmpty() && mc.method_1561() != null && mc.method_1561().field_4686 != null) {
            try {
                class_4587 var2 = var1.id_0335();
                float var3 = var1.id_0333();
                var2.method_22903();
                this.id_1831(var2, var3);
                RenderSystem.enableBlend();
                RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
                RenderSystem.enableDepthTest();
                RenderSystem.depthMask(false);
                RenderSystem.setShaderTexture(0, id_1821);
                RenderSystem.setShader(class_10142.field_53880);
                class_287 var4 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);

                for (id_1832 var6 : this.id_0283) {
                    this.id_1833(var2, var4, var6, var3);
                }

                class_9801 var12 = var4.method_60794();
                if (var12 != null) {
                    class_286.method_43433(var12);
                }

                if (this.id_1819.id_0179()) {
                    RenderSystem.setShaderTexture(0, id_1822);
                    RenderSystem.setShader(class_10142.field_53880);
                    class_287 var13 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);

                    for (id_1832 var8 : this.id_0283) {
                        this.id_1834(var2, var13, var8, var3);
                    }

                    class_9801 var14 = var13.method_60794();
                    if (var14 != null) {
                        class_286.method_43433(var14);
                    }
                }

                RenderSystem.depthMask(true);
                RenderSystem.defaultBlendFunc();
                RenderSystem.disableDepthTest();
                RenderSystem.disableBlend();
                var2.method_22909();
            } catch (Exception var11) {
                Moondlc.id_0872.error("Error rendering FallingStars", var11);
            }
        }
    }

    private boolean id_1818() {
        return this.ArrowsModule.id_0179();
    }

    private static double id_1835(class_746 var0) {
        return var0.method_23321();
    }

    private boolean id_1816() {
        return !this.id_1812.id_0179();
    }

    private void id_1824(Cls_024 var1) {
        if (mc.field_1724 != null && mc.field_1687 != null) {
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
        if (mc.field_1724 != null) {
            ThreadLocalRandom var1 = ThreadLocalRandom.current();
            float var2 = id_1843(this.id_1810);
            float var3 = this.id_1811.id_1840();
            double var4 = mc.field_1724.method_23317() + var1.nextDouble(-var2, var2);
            double var6 = mc.field_1724.method_23318() + var1.nextDouble(var3 * 0.5, var3);
            double var8 = id_1835(mc.field_1724) + var1.nextDouble(-var2, var2);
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

    private void id_1833(class_4587 var1, class_287 var2, id_1832 var3, float var4) {
        float var5 = this.id_1807.id_1840();
        float var6 = 0.07F;
        double var7 = id_1854(var3.id_1855, var3.id_1856, var4) - mc.method_1561().field_4686.method_19326().method_10216();
        double var9 = id_1854(var3.Cls_241, var3.Cls_696, var4) - mc.method_1561().field_4686.method_19326().method_10214();
        double var11 = id_1854(var3.Cls_737, var3.id_0836, var4) - mc.method_1561().field_4686.method_19326().method_10215();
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
        var1.method_22903();
        var1.method_22904(var7, var9, var11);
        var1.method_22905(var6, var6, var6);
        var1.method_22907(class_7833.field_40716.rotationDegrees(-mc.field_1773.method_19418().method_19330()));
        var1.method_22907(class_7833.field_40714.rotationDegrees(mc.field_1773.method_19418().method_19329()));
        var1.method_22907(class_7833.field_40718.rotationDegrees(var3.id_1859));
        Matrix4f var21 = var1.method_23760().method_23761();
        float var22 = var5 / 2.0F;
        var2.method_22918(var21, -var22, var22, 0.0F).method_22913(0.0F, 1.0F).method_39415(var20);
        var2.method_22918(var21, var22, var22, 0.0F).method_22913(1.0F, 1.0F).method_39415(var20);
        var2.method_22918(var21, var22, -var22, 0.0F).method_22913(1.0F, 0.0F).method_39415(var20);
        var2.method_22918(var21, -var22, -var22, 0.0F).method_22913(0.0F, 0.0F).method_39415(var20);
        var1.method_22909();
    }

    private static double id_1854(double var0, double var2, double var4) {
        return var0 + (var2 - var0) * var4;
    }

    private static float id_1844(ThreadLocalRandom var0, float var1, float var2) {
        return var0.nextFloat(var1, var2);
    }

    private void id_1834(class_4587 var1, class_287 var2, id_1832 var3, float var4) {
        float var5 = this.id_1807.id_1840() * 2.5F;
        float var6 = 0.07F;
        double var7 = id_1854(var3.id_1855, var3.id_1856, var4) - mc.method_1561().field_4686.method_19326().method_10216();
        double var9 = id_1854(var3.Cls_241, var3.Cls_696, var4) - mc.method_1561().field_4686.method_19326().method_10214();
        double var11 = id_1854(var3.Cls_737, var3.id_0836, var4) - mc.method_1561().field_4686.method_19326().method_10215();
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
        var1.method_22903();
        var1.method_22904(var7, var9, var11);
        var1.method_22905(var6, var6, var6);
        var1.method_22907(class_7833.field_40716.rotationDegrees(-mc.field_1773.method_19418().method_19330()));
        var1.method_22907(class_7833.field_40714.rotationDegrees(mc.field_1773.method_19418().method_19329()));
        Matrix4f var21 = var1.method_23760().method_23761();
        float var22 = var5 / 2.0F;
        var2.method_22918(var21, -var22, var22, 0.0F).method_22913(0.0F, 1.0F).method_39415(var20);
        var2.method_22918(var21, var22, var22, 0.0F).method_22913(1.0F, 1.0F).method_39415(var20);
        var2.method_22918(var21, var22, -var22, 0.0F).method_22913(1.0F, 0.0F).method_39415(var20);
        var2.method_22918(var21, -var22, -var22, 0.0F).method_22913(0.0F, 0.0F).method_39415(var20);
        var1.method_22909();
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

    private void id_1831(class_4587 var1, float var2) {
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
        RenderSystem.setShader(class_10142.field_53876);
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
                class_287 var7 = class_289.method_1348().method_60827(class_5596.field_29345, class_290.field_1576);

                for (int var8 = 0; var8 < var4.id_1861.size(); var8++) {
                    float[] var9 = (float[])var4.id_1861.get(var8);
                    double var10 = var9[0] - mc.method_1561().field_4686.method_19326().method_10216();
                    double var12 = var9[1] - mc.method_1561().field_4686.method_19326().method_10214();
                    double var14 = var9[2] - mc.method_1561().field_4686.method_19326().method_10215();
                    float var16 = var6 * ((float)(var8 + 1) / var4.id_1861.size()) * 0.7F;
                    int var17 = var4.Cls_468.Cls_623();
                    int var18 = var17 >> 16 & 0xFF;
                    int var19 = var17 >> 8 & 0xFF;
                    int var20 = var17 & 0xFF;
                    int var21 = (int)(var16 * 255.0F);
                    int var22 = var21 << 24 | var18 << 16 | var19 << 8 | var20;
                    Matrix4f var23 = var1.method_23760().method_23761();
                    var7.method_22918(var23, (float)var10, (float)var12, (float)var14).method_39415(var22);
                }

                double var25 = id_1854(var4.id_1855, var4.id_1856, var2) - mc.method_1561().field_4686.method_19326().method_10216();
                double var26 = id_1854(var4.Cls_241, var4.Cls_696, var2) - mc.method_1561().field_4686.method_19326().method_10214();
                double var27 = id_1854(var4.Cls_737, var4.id_0836, var2) - mc.method_1561().field_4686.method_19326().method_10215();
                int var28 = var4.Cls_468.Cls_623();
                int var15 = var28 >> 16 & 0xFF;
                int var29 = var28 >> 8 & 0xFF;
                int var30 = var28 & 0xFF;
                int var31 = (int)(var6 * 255.0F);
                int var32 = var31 << 24 | var15 << 16 | var29 << 8 | var30;
                var7.method_22918(var1.method_23760().method_23761(), (float)var25, (float)var26, (float)var27).method_39415(var32);
                class_9801 var33 = var7.method_60794();
                if (var33 != null) {
                    class_286.method_43433(var33);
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
