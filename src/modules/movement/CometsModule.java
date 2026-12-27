package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_10142;
import net.minecraft.class_243;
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

@ModuleInfo(name = "Comets", category = ModuleCategory.id_2773, desc = "Horizontal comet streaks flying across the sky")
public class CometsModule extends ModuleBase {
    private static CometsModule id_7382;
    private final Cls_366 id_0766 = new Cls_366(this, "Amount")
        .id_0154(1.0F)
        .id_0155(50.0F)
        .id_0156(1.0F)
        .id_0157(8.0F);
    private final Cls_366 id_10007 = new Cls_366(this, "Speed")
        .id_0154(0.5F)
        .id_0155(8.0F)
        .id_0156(0.1F)
        .id_0157(2.5F);
    private final Cls_366 id_11348 = new Cls_366(this, "Lifetime")
        .id_0154(1.0F)
        .id_0155(15.0F)
        .id_0156(0.5F)
        .id_0157(5.0F);
    private final Cls_575 id_4980 = new Cls_575(this, "Direction");
    private final Cls_743 id_0417 = new Cls_743(this.id_4980, "North");
    private final Cls_743 id_4480 = new Cls_743(this.id_4980, "South");
    private final Cls_743 id_4882 = new Cls_743(this.id_4980, "East");
    private final Cls_743 id_9779 = new Cls_743(this.id_4980, "West");
    private final Cls_743 id_0680 = new Cls_743(this.id_4980, "North-East");
    private final Cls_743 id_7808 = new Cls_743(this.id_4980, "North-West");
    private final Cls_743 id_11349 = new Cls_743(this.id_4980, "South-East");
    private final Cls_743 id_0087 = new Cls_743(this.id_4980, "South-West");
    private final Cls_366 id_11350 = new Cls_366(this, "Base Height")
        .id_0154(5.0F)
        .id_0155(60.0F)
        .id_0156(1.0F)
        .id_0157(20.0F);
    private final Cls_366 id_11153 = new Cls_366(this, "Height Variance")
        .id_0154(0.0F)
        .id_0155(20.0F)
        .id_0156(0.5F)
        .id_0157(5.0F);
    private final Cls_366 id_11351 = new Cls_366(this, "Spawn Radius")
        .id_0154(10.0F)
        .id_0155(80.0F)
        .id_0156(1.0F)
        .id_0157(40.0F);
    public final Cls_366 Cls_444 = new Cls_366(this, "Trail Length")
        .id_0154(5.0F)
        .id_0155(80.0F)
        .id_0156(1.0F)
        .id_0157(35.0F);
    private final Cls_366 id_11352 = new Cls_366(this, "Trail Width")
        .id_0154(0.01F)
        .id_0155(0.3F)
        .id_0156(0.005F)
        .id_0157(0.06F);
    private final Cls_366 id_10367 = new Cls_366(this, "Head Size")
        .id_0154(0.5F)
        .id_0155(6.0F)
        .id_0156(0.25F)
        .id_0157(2.5F);
    private final Cls_214 id_11353 = new Cls_214(this, "Head Glow").id_0305(true);
    private final Cls_366 id_8832 = new Cls_366(this, "Opacity")
        .id_0154(50.0F)
        .id_0155(255.0F)
        .id_0156(5.0F)
        .id_0157(220.0F);
    private final Cls_214 Cls_642 = new Cls_214(this, "Theme Color").id_0305(true);
    private final Cls_208 id_5601 = new Cls_208(this, "Color", this::id_7572)
        .id_0303(
            new Cls_349(
                200.0F,
                220.0F,
                255.0F,
                255.0F
            )
        );
    private final CopyOnWriteArrayList<Cls_176> id_11354 = new CopyOnWriteArrayList<>();
    private long id_4351 = 0L;
    private static class_2960 id_1511 = Moondlc.id("images/star.png");
    private static class_2960 id_11172 = Moondlc.id("images/bloom.png");
    private final Cls_255<Cls_024> id_2557 = this::id_11355;
    private final Cls_255<Cls_657> id_7134 = this::id_11356;
    private static final int id_9825 = 1998841418;
    private static final int id_8344 = -634657710;

    public CometsModule() {
        id_7382 = this;
    }

    @Override
    public void nc() {
        this.id_11354.clear();
    }

    private static float id_10854(int var0) {
        return Float.intBitsToFloat(var0);
    }

    private static String[] id_8072(String var0) {
        return var0.split("\u0001\u0011", -1);
    }

    private float id_11358() {
        if (this.id_0417.id_0328()) {
            return -1.0F;
        } else if (this.id_4480.id_0328()) {
            return 1.0F;
        } else if (this.id_4882.id_0328()) {
            return 0.0F;
        } else if (this.id_9779.id_0328()) {
            return 0.0F;
        } else if (this.id_0680.id_0328()) {
            return -0.7071F;
        } else if (this.id_7808.id_0328()) {
            return -0.7071F;
        } else if (this.id_11349.id_0328()) {
            return 0.7071F;
        } else {
            return this.id_0087.id_0328() ? 0.7071F : -1.0F;
        }
    }

    private static String[] bjudwwc4fs1e(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private void id_11356(Cls_657 var1) {
        if (!this.id_11354.isEmpty()) {
            if (mc.method_1561() != null && mc.method_1561().field_4686 != null) {
                class_4587 var2 = var1.id_0335();
                var2.method_22903();

                try {
                    float var3 = var1.id_0333();
                    class_243 var4 = mc.method_1561().field_4686.method_19326();
                    RenderSystem.disableCull();
                    this.id_11359(var2, var3, var4);
                    RenderSystem.enableBlend();
                    RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
                    RenderSystem.enableDepthTest();
                    RenderSystem.depthMask(false);
                    RenderSystem.setShaderTexture(0, id_11172);
                    RenderSystem.setShader(class_10142.field_53880);
                    class_287 var5 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);

                    for (Cls_176 var7 : this.id_11354) {
                        this.id_11360(var2, var5, var7, var3, var4);
                    }

                    class_9801 var17 = var5.method_60794();
                    if (var17 != null) {
                        class_286.method_43433(var17);
                    }

                    if (this.id_11353.id_0179()) {
                        RenderSystem.setShaderTexture(0, id_1511);
                        RenderSystem.setShader(class_10142.field_53880);
                        class_287 var18 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);

                        for (Cls_176 var9 : this.id_11354) {
                            this.id_11361(var2, var18, var9, var3, var4);
                        }

                        class_9801 var19 = var18.method_60794();
                        if (var19 != null) {
                            class_286.method_43433(var19);
                        }
                    }
                } catch (Exception var15) {
                    Moondlc.id_0872.error("Error rendering Comets", var15);
                } finally {
                    RenderSystem.depthMask(true);
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.disableDepthTest();
                    RenderSystem.enableCull();
                    RenderSystem.disableBlend();
                    var2.method_22909();
                }
            }
        }
    }

    private void id_11362() {
        float var2 = 0.0F;
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;
        float var6 = 0.0F;
        float var7 = 0.0F;
        float var8 = 0.0F;
        float var9 = 0.0F;
        float var10 = 0.0F;
        double var11 = 0.0;
        double var13 = 0.0;
        double var15 = 0.0;
        float var17 = 0.0F;
        float var18 = 0.0F;
        float var19 = 0.0F;
        float var20 = 0.0F;
        float var22 = 0.0F;

        if (mc.field_1724 == null) {
            return;
        }

        ThreadLocalRandom var1 = ThreadLocalRandom.current();
        var2 = this.id_11351.id_1840();
        var3 = this.id_11153.id_1840();
        var4 = this.id_11350.id_1840();
        var5 = this.id_11363();
        var6 = this.id_11358();
        var7 = -var6;
        var8 = var5;
        var9 = var1.nextFloat(-var2, var2);
        var10 = var1.nextFloat(var2 * 0.3F, var2);
        var11 = mc.field_1724.method_23317() - var5 * var10 + var7 * var9;
        var13 = id_5160(mc.field_1724) - var6 * var10 + var8 * var9;
        var15 = mc.field_1724.method_23318() + var4 + id_11365(var1, -var3, var3);
        var17 = this.id_10007.id_1840();
        var18 = var5
            * var17
            * var1.nextFloat(0.08F, 0.14F);
        var19 = var6 * var17 * var1.nextFloat(0.08F, 0.14F);
        var20 = var1.nextFloat(-0.002F, 0.002F);
        Cls_349 var21 = this.id_4866(var1.nextInt(360));
        var22 = id_9130(this.id_11348) + var1.nextFloat(-0.5F, id_10854(id_11366(2064384, 9)));
        this.id_11354.add(new Cls_176(this, (float)var11, (float)var15, (float)var13, var18, var20, var19, var21, Math.max(1.0F, var22)));
    }

    private boolean id_7572() {
        return this.Cls_642.id_0179();
    }

    private void id_11355(Cls_024 var1) {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            try {
                this.id_11354.removeIf(Cls_176::id_3363);
                long var2 = System.currentTimeMillis();
                if (var2 - this.id_4351 > (150L)) {
                    this.id_4351 = var2;
                    int var4 = (int)this.id_0766.id_1840();
                    int var5 = Math.min(var4 - this.id_11354.size(), 2);

                    for (int var6 = 0; var6 < var5; var6++) {
                        this.id_11362();
                    }
                }

                for (Cls_176 var11 : this.id_11354) {
                    var11.Cls_722();
                }
            } catch (Exception var9) {
                Moondlc.id_0872.error("Error in Comets tick", var9);
            }
        }
    }

    private float id_11363() {
        if (this.id_0417.id_0328()) {
            return 0.0F;
        } else if (this.id_4480.id_0328()) {
            return 0.0F;
        } else if (this.id_4882.id_0328()) {
            return 1.0F;
        } else if (this.id_9779.id_0328()) {
            return -1.0F;
        } else if (this.id_0680.id_0328()) {
            return 0.7071F;
        } else if (this.id_7808.id_0328()) {
            return -0.7071F;
        } else if (this.id_11349.id_0328()) {
            return 0.7071F;
        } else {
            return this.id_0087.id_0328() ? -0.7071F : 0.0F;
        }
    }

    private void id_11359(class_4587 var1, float var2, class_243 var3) {
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(class_4535.SRC_ALPHA, class_4534.ONE);
        RenderSystem.setShader(class_10142.field_53876);
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(false);
        float var4 = this.id_11352.id_1840();

        for (Cls_176 var6 : this.id_11354) {
            if (var6.Cls_417.size() >= 2) {
                float var7 = var6.id_3362();
                float var8 = id_11367(var7) * (this.id_8832.id_1840() / 255.0F);
                if (!(var8 <= 0.001F)) {
                    int var9 = var6.Cls_417.size();
                    int var10 = var6.id_3355.Cls_623() >> 16 & 0xFF;
                    int var11 = var6.id_3355.Cls_623() >> 8 & 0xFF;
                    int var12 = var6.id_3355.Cls_623() & 0xFF;
                    class_287 var13 = class_289.method_1348().method_60827(class_5596.field_27380, class_290.field_1576);
                    Matrix4f var14 = var1.method_23760().method_23761();

                    for (int var15 = 0; var15 < var9; var15++) {
                        float[] var16 = (float[])var6.Cls_417.get(var15);
                        float var17 = var16[0] - (float)var3.field_1352;
                        float var18 = var16[1] - (float)var3.field_1351;
                        float var19 = var16[2] - (float)var3.field_1350;
                        float var20 = (float)(var15 + 1) / var9;
                        float var21 = var8 * var20 * var20;
                        float var22 = var4 * var20;
                        int var23 = Math.min(255, (int)(var21 * 255.0F));
                        int var24 = var23 << 24 | var10 << 16 | var11 << 8 | var12;
                        var13.method_22918(var14, var17, var18 + var22, var19).method_39415(var24);
                        var13.method_22918(var14, var17, var18 - var22, var19).method_39415(var24);
                    }

                    float var25 = id_9215(var6.id_3350, var6.id_3347, var2) - (float)var3.field_1352;
                    float var26 = id_9215(var6.id_3351, var6.id_3348, var2) - (float)var3.field_1351;
                    float var27 = id_9215(var6.id_3352, var6.id_3349, var2) - (float)var3.field_1350;
                    int var28 = Math.min(255, (int)(var8 * 255.0F));
                    int var29 = var28 << 24 | var10 << 16 | var11 << 8 | var12;
                    var13.method_22918(var14, var25, var26 + var4, var27).method_39415(var29);
                    var13.method_22918(var14, var25, var26 - var4, var27).method_39415(var29);
                    class_9801 var30 = var13.method_60794();
                    if (var30 != null) {
                        class_286.method_43433(var30);
                    }
                }
            }
        }

        RenderSystem.defaultBlendFunc();
    }

    private static float id_11367(float var0) {
        float var1 = 0.0F;

        if (!(var0 < 0.1F)) {
            if (!(var0 > 0.75F)) {
                var1 = 1.0F;
            } else {
                var1 = Math.max(0.0F, (1.0F - var0) / Float.intBitsToFloat(id_11368(-805306361, 27)));
            }
        } else {
            var1 = var0 / 0.1F;
        }

        return var1;
    }

    private static float id_9215(float var0, float var1, float var2) {
        float var3 = 0.0F;

        if (!Cls_834.id_0025()) {
            var3 = var0 + (var1 - var0) * var2;
            return var3;
        }

        throw null;
    }

    private void id_11360(class_4587 var1, class_287 var2, Cls_176 var3, float var4, class_243 var5) {
        float var6 = this.id_10367.id_1840();
        float var7 = 0.07F;
        float var8 = id_9215(var3.id_3350, var3.id_3347, var4) - (float)var5.field_1352;
        float var9 = id_9215(var3.id_3351, var3.id_3348, var4) - (float)var5.field_1351;
        float var10 = id_9215(var3.id_3352, var3.id_3349, var4) - (float)var5.field_1350;
        float var11 = var3.id_3362();
        float var12 = id_11367(var11) * (this.id_8832.id_1840() / 255.0F);
        if (!(var12 <= 0.001F)) {
            int var13 = var3.id_3355.Cls_623();
            int var14 = var13 >> 16 & 0xFF;
            int var15 = var13 >> 8 & 0xFF;
            int var16 = var13 & 0xFF;
            int var17 = (int)(var12 * 255.0F);
            int var18 = var17 << 24 | var14 << 16 | var15 << 8 | var16;
            var1.method_22903();
            var1.method_46416(var8, var9, var10);
            var1.method_22905(var7, var7, var7);
            var1.method_22907(class_7833.field_40716.rotationDegrees(-mc.field_1773.method_19418().method_19330()));
            var1.method_22907(class_7833.field_40714.rotationDegrees(mc.field_1773.method_19418().method_19329()));
            Matrix4f var19 = var1.method_23760().method_23761();
            float var20 = var6 / 2.0F;
            var2.method_22918(var19, -var20, var20, 0.0F).method_22913(0.0F, 1.0F).method_39415(var18);
            var2.method_22918(var19, var20, var20, 0.0F).method_22913(1.0F, 1.0F).method_39415(var18);
            var2.method_22918(var19, var20, -var20, 0.0F).method_22913(1.0F, 0.0F).method_39415(var18);
            var2.method_22918(var19, -var20, -var20, 0.0F).method_22913(0.0F, 0.0F).method_39415(var18);
            var1.method_22909();
        }
    }

    private Cls_349 id_4866(int var1) {
        Cls_349 var2 = null;

        if (id_11370()) {
            throw null;
        }

        if (!this.Cls_642.id_0179()) {
            var2 = this.id_5601.id_0337();
        } else {
            var2 = Cls_349.id_1261(id_11369(var1).getRGB());
        }

        return var2;
    }

    private void id_11361(class_4587 var1, class_287 var2, Cls_176 var3, float var4, class_243 var5) {
        float var6 = this.id_10367.id_1840() * 3.0F;
        float var7 = 0.07F;
        float var8 = id_9215(var3.id_3350, var3.id_3347, var4) - (float)var5.field_1352;
        float var9 = id_9215(var3.id_3351, var3.id_3348, var4) - (float)var5.field_1351;
        float var10 = id_9215(var3.id_3352, var3.id_3349, var4) - (float)var5.field_1350;
        float var11 = var3.id_3362();
        float var12 = id_11367(var11) * (this.id_8832.id_1840() / 255.0F) * 0.35F;
        if (!(var12 <= 0.001F)) {
            int var13 = var3.id_3355.Cls_623();
            int var14 = var13 >> 16 & 0xFF;
            int var15 = var13 >> 8 & 0xFF;
            int var16 = var13 & 0xFF;
            int var17 = (int)(var12 * 255.0F);
            int var18 = var17 << 24 | var14 << 16 | var15 << 8 | var16;
            var1.method_22903();
            var1.method_46416(var8, var9, var10);
            var1.method_22905(var7, var7, var7);
            var1.method_22907(class_7833.field_40716.rotationDegrees(-mc.field_1773.method_19418().method_19330()));
            var1.method_22907(class_7833.field_40714.rotationDegrees(mc.field_1773.method_19418().method_19329()));
            Matrix4f var19 = var1.method_23760().method_23761();
            float var20 = var6 / 2.0F;
            var2.method_22918(var19, -var20, var20, 0.0F).method_22913(0.0F, 1.0F).method_39415(var18);
            var2.method_22918(var19, var20, var20, 0.0F).method_22913(1.0F, 1.0F).method_39415(var18);
            var2.method_22918(var19, var20, -var20, 0.0F).method_22913(1.0F, 0.0F).method_39415(var18);
            var2.method_22918(var19, -var20, -var20, 0.0F).method_22913(0.0F, 0.0F).method_39415(var18);
            var1.method_22909();
        }
    }

    private static boolean id_11370() {
        return Cls_834.id_0025();
    }

    private static Color id_11369(int var0) {
        return Cls_217.id_1860(var0);
    }

    private static double id_11365(ThreadLocalRandom var0, double var1, double var3) {
        return var0.nextDouble(var1, var3);
    }

    public static CometsModule id_11371() {
        return id_7382;
    }

    private static double id_5160(class_746 var0) {
        return var0.method_23321();
    }

    private static String id_11372(String var0, int var1, int var2, int var3) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft((var1 ^ var3 ^ 2014210147) + id_9825 ^ Integer.reverse(var2 + var5 * 1044782615), 17) - id_8344);
        }

        return new String(var4);
    }

    private static int id_11366(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static float id_9130(Cls_366 var0) {
        return var0.id_1840();
    }

    private static int id_11368(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }
}
