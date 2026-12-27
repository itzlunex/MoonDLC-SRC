package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_10142;
import net.minecraft.class_1296;
import net.minecraft.class_1309;
import net.minecraft.class_1421;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_7833;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Hit Marker", category = ModuleCategory.Cls_213, desc = "Draws a cube attached to the hit position")
public class HitMarkerModule extends ModuleBase {
    private final Cls_575 id_9491 = new Cls_575(this, "Style");
    private final Cls_743 id_9492 = new Cls_743(this.id_9491, "Filled");
    private final Cls_743 id_9493 = new Cls_743(this.id_9491, "Outline");
    private final Cls_743 id_9494 = new Cls_743(this.id_9491, "Mixed").id_1416();
    private final Cls_575 id_1207 = new Cls_575(this, "Color");
    private final Cls_743 id_9495 = new Cls_743(this.id_1207, "Theme").id_1416();
    private final Cls_743 id_4662 = new Cls_743(this.id_1207, "Custom");
    private final Cls_743 id_9496 = new Cls_743(this.id_1207, "Rainbow");
    private final Cls_019 id_8167 = new Cls_019(this, "Targets");
    private final Cls_658 id_9497 = new Cls_658(this.id_8167, "Players").id_0577();
    private final Cls_658 id_2644 = new Cls_658(this.id_8167, "Mobs").id_0577();
    private final Cls_658 Cls_135 = new Cls_658(this.id_8167, "Animals").id_0577();
    private final Cls_208 id_3770 = new Cls_208(this, "Custom Color", this::id_9498)
        .id_0303(
            new Cls_349(
                255.0F,
                90.0F,
                120.0F,
                255.0F
            )
        );
    private final Cls_366 id_4306 = new Cls_366(this, "Lifetime")
        .id_0154(150.0F)
        .id_0155(3000.0F)
        .id_0156(50.0F)
        .id_0157(750.0F)
        .id_4266("ms");
    private final Cls_366 id_6005 = new Cls_366(this, "Size")
        .id_0154(0.04F)
        .id_0155(0.5F)
        .id_0156(0.01F)
        .id_0157(0.16F);
    private final Cls_366 id_9499 = new Cls_366(this, "Grow")
        .id_0154(0.0F)
        .id_0155(0.25F)
        .id_0156(0.01F)
        .id_0157(0.04F);
    private final Cls_366 NoHurtCamModule = new Cls_366(this, "Opacity")
        .id_0154(30.0F)
        .id_0155(255.0F)
        .id_0156(5.0F)
        .id_0157(230.0F);
    private final Cls_366 id_9500 = new Cls_366(this, "Outline Width", this::Cls_502)
        .id_0154(1.0F)
        .id_0155(4.0F)
        .id_0156(0.5F)
        .id_0157(1.5F);
    private final Cls_366 id_9391 = new Cls_366(this, "Spin")
        .id_0154(0.0F)
        .id_0155(360.0F)
        .id_0156(5.0F)
        .id_0157(0.0F);
    private final Cls_214 id_9501 = new Cls_214(this, "Body Rotation").id_0305(true);
    private final Cls_214 id_3684 = new Cls_214(this, "Random Rotation").id_0305(false);
    private final Cls_214 id_9502 = new Cls_214(this, "Through Walls").id_0305(false);
    private final CopyOnWriteArrayList<Cls_102> id_9503 = new CopyOnWriteArrayList<>();
    private int id_2215;
    private final Cls_255<Cls_764> id_9504 = this::id_9332;
    private final Cls_255<Cls_657> id_9306 = this::id_9505;
    private static final int PhysicsAuditorModule = 168618295;
    private static final int id_9506 = -1390123759;

    @Override
    public void nc() {
        this.id_9503.clear();
    }

    private static double id_9249(class_1309 var0) {
        return var0.method_23321();
    }

    private static double id_9240(double var0, double var2, double var4) {
        return class_3532.method_15350(var0, var2, var4);
    }

    private static double id_3036(double var0, double var2) {
        return Math.max(var0, var2);
    }

    private static String[] ptgo7xsnbe8cy(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private void id_9332(Cls_764 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (mc.field_1724 != null && mc.field_1687 != null && var1.id_4200() instanceof class_1309 var2) {
            if (var2 != mc.field_1724 && this.FreeLookModule(var2)) {
                this.id_9508(var2);
            }
        }
    }

    private void id_9087(class_287 var1, Matrix4f var2, float var3, int var4) {
        float var5 = var3 * 0.5F;
        this.id_9509(var1, var2, -var5, -var5, -var5, var5, -var5, -var5, var4);
        this.id_9509(var1, var2, var5, -var5, -var5, var5, -var5, var5, var4);
        this.id_9509(var1, var2, var5, -var5, var5, -var5, -var5, var5, var4);
        this.id_9509(var1, var2, -var5, -var5, var5, -var5, -var5, -var5, var4);
        this.id_9509(var1, var2, -var5, var5, -var5, var5, var5, -var5, var4);
        this.id_9509(var1, var2, var5, var5, -var5, var5, var5, var5, var4);
        this.id_9509(var1, var2, var5, var5, var5, -var5, var5, var5, var4);
        this.id_9509(var1, var2, -var5, var5, var5, -var5, var5, -var5, var4);
        this.id_9509(var1, var2, -var5, -var5, -var5, -var5, var5, -var5, var4);
        this.id_9509(var1, var2, var5, -var5, -var5, var5, var5, -var5, var4);
        this.id_9509(var1, var2, var5, -var5, var5, var5, var5, var5, var4);
        this.id_9509(var1, var2, -var5, -var5, var5, -var5, var5, var5, var4);
    }

    private static class_1937 id_4925(class_1309 var0) {
        return var0.method_37908();
    }

    private class_243 Cls_001() {
        Cls_802 var1 = Moondlc.getInstance().getRotationHandler();
        if (var1 != null && !id_9510(var1)) {
            Cls_772 var2 = var1.id_0505();
            return id_9511(this, id_9512(var2), var2.id_0029());
        } else {
            return mc.field_1724.method_5828(1.0F);
        }
    }

    private class_243 id_7272(class_1309 var1) {
        class_243 var2 = mc.field_1724.method_33571();
        class_243 var3 = id_9513(this);
        double var4 = id_3036(3.0, var2.method_1022(id_1300(var1.method_5829())) + 1.0);
        class_238 var6 = id_9514(var1).method_1014(var1.method_5871() + 0.04);
        return id_5571(var6, var2, id_9515(var2, var3.method_1021(var4))).orElse(id_9516(var6));
    }

    private void id_9508(class_1309 var1) {
        class_243 var2 = this.id_7272(var1);
        float var3 = var1.field_6283;
        double var4 = Math.toRadians(var3);
        double var6 = Math.cos(var4);
        double var8 = Math.sin(var4);
        double var10 = -Math.sin(var4);
        double var12 = Cls_621(var4);
        double var14 = var2.field_1352 - id_6434(var1);
        double var16 = var2.field_1350 - var1.method_23321();
        double var18 = var14 * var6 + var16 * var8;
        double var20 = var14 * var10 + var16 * var12;
        double var22 = id_9240(
            var2.field_1351 - id_9517(var1),
            0.05,
            Math.max(0.05, id_9301(var1) - 0.05)
        );
        float var24 = id_9519(this.id_3684)
            ? (float)ThreadLocalRandom.current().nextDouble(0.0, 360.0)
            : 0.0F;
        this.id_9503.add(new Cls_102(var1, var18, var22, var20, var24, this.id_2215++, var2));
    }

    private class_243 id_0312(float var1, float var2) {
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;
        float var6 = 0.0F;
        float var7 = 0.0F;
        float var8 = 0.0F;

        if (!Cls_834.id_0025()) {
            var3 = var2 * 0.017453292F;
            var4 = -var1 * Float.intBitsToFloat(id_6629(1786322420, 7));
            var5 = class_3532.method_15362(var4);
            var6 = id_9521(var4);
            var7 = class_3532.method_15362(var3);
            var8 = id_9522(var3);
            return new class_243(var6 * var7, -var8, var5 * var7);
        }

        throw null;
    }

    private void id_9523(class_287 var1, class_4587 var2, class_243 var3, Cls_102 var4, long var5, long var7, float var9) {
        Cls_204 var10 = this.id_1946(var4, var5, var7, var9);
        if (var10 != null) {
            int var11 = this.id_9524(var4.id_2023, var10.id_4069);
            var2.method_22903();
            this.id_6473(var2, var3, var4, var10);
            this.id_9087(var1, var2.method_23760().method_23761(), var10.Cls_633, var11);
            var2.method_22909();
        }
    }

    private void id_9525(class_287 var1, class_4587 var2, class_243 var3, Cls_102 var4, long var5, long var7, float var9) {
        Cls_204 var10 = this.id_1946(var4, var5, var7, var9);
        if (var10 != null) {
            int var11 = this.id_9524(var4.id_2023, var10.id_4069 * (this.id_9494.id_0328() ? 0.42F : 1.0F));
            int var12 = var11 >> 16 & 0xFF;
            int var13 = var11 >> 8 & 0xFF;
            int var14 = var11 & 0xFF;
            int var15 = var11 >> 24 & 0xFF;
            var2.method_22903();
            this.id_6473(var2, var3, var4, var10);
            this.Cls_759(var1, var2.method_23760().method_23761(), var10.Cls_633, var12, var13, var14, var15);
            var2.method_22909();
        }
    }

    private class_243 id_9526(Cls_102 var1, float var2) {
        class_1309 var3 = var1.Cls_321;
        if (var3 != null && !id_4560(var3) && id_4925(var3) == mc.field_1687) {
            double var4 = class_3532.method_16436(var2, var3.field_6014, var3.method_23317());
            double var6 = class_3532.method_16436(var2, var3.field_6036, var3.method_23318());
            double var8 = class_3532.method_16436(var2, var3.field_5969, id_9249(var3));
            float var10 = class_3532.method_17821(var2, var3.field_6220, var3.field_6283);
            double var11 = Math.toRadians(var10);
            double var13 = id_9527(var11);
            double var15 = Math.sin(var11);
            double var17 = -id_7500(var11);
            double var19 = Math.cos(var11);
            double var21 = class_3532.method_15350(
                var1.id_2020,
                0.04,
                Math.max(
                    0.04,
                    var3.method_17682() - 0.04
                )
            );
            class_243 var23 = new class_243(var4 + var13 * var1.id_2019 + var17 * var1.id_2021, var6 + var21, var8 + var15 * var1.id_2019 + var19 * var1.id_2021);
            var1.id_2025 = var23;
            var1.id_2026 = var10;
            return var23;
        } else {
            return var1.id_2025;
        }
    }

    private void Cls_759(class_287 var1, Matrix4f var2, float var3, int var4, int var5, int var6, int var7) {
        float var8 = var3 * 0.5F;
        id_9528(
            this,
            var1,
            var2,
            -var8,
            -var8,
            var8,
            var8,
            -var8,
            var8,
            var8,
            var8,
            var8,
            -var8,
            var8,
            var8,
            id_9529(this, var4, 1.1F),
            this.id_9530(var5, 1.1F),
            this.id_9530(var6, 1.1F),
            var7
        );
        id_9531(
            this,
            var1,
            var2,
            var8,
            -var8,
            -var8,
            -var8,
            -var8,
            -var8,
            -var8,
            var8,
            -var8,
            var8,
            var8,
            -var8,
            this.id_9530(var4, 0.75F),
            id_9532(this, var5, 0.75F),
            this.id_9530(var6, 0.75F),
            var7
        );
        this.id_9533(
            var1,
            var2,
            -var8,
            -var8,
            -var8,
            -var8,
            -var8,
            var8,
            -var8,
            var8,
            var8,
            -var8,
            var8,
            -var8,
            id_4022(this, var4, 0.88F),
            this.id_9530(var5, 0.88F),
            this.id_9530(var6, 0.88F),
            var7
        );
        this.id_9533(
            var1,
            var2,
            var8,
            -var8,
            var8,
            var8,
            -var8,
            -var8,
            var8,
            var8,
            -var8,
            var8,
            var8,
            var8,
            this.id_9530(var4, 0.92F),
            this.id_9530(var5, 0.92F),
            this.id_9530(var6, 0.92F),
            var7
        );
        this.id_9533(
            var1,
            var2,
            -var8,
            var8,
            var8,
            var8,
            var8,
            var8,
            var8,
            var8,
            -var8,
            -var8,
            var8,
            -var8,
            this.id_9530(var4, 1.18F),
            this.id_9530(var5, 1.18F),
            this.id_9530(var6, 1.18F),
            var7
        );
        this.id_9533(
            var1,
            var2,
            -var8,
            -var8,
            -var8,
            var8,
            -var8,
            -var8,
            var8,
            -var8,
            var8,
            -var8,
            -var8,
            var8,
            this.id_9530(var4, 0.62F),
            this.id_9530(var5, 0.62F),
            this.id_9530(var6, 0.62F),
            var7
        );
    }

    private void id_6473(class_4587 var1, class_243 var2, Cls_102 var3, Cls_204 var4) {
        var1.method_22904(var4.id_0503.field_1352 - var2.field_1352, var4.id_0503.field_1351 - var2.field_1351, var4.id_0503.field_1350 - var2.field_1350);
        if (this.id_9501.id_0179()) {
            var1.method_22907(class_7833.field_40716.rotationDegrees(-var4.id_4070));
        }

        if (var4.id_4071 != 0.0F) {
            var1.method_22907(class_7833.field_40716.rotationDegrees(var4.id_4071));
        }

        var3.id_2026 = var4.id_4070;
    }

    private Cls_204 id_1946(Cls_102 var1, long var2, long var4, float var6) {
        float var7 = class_3532.method_15363((float)(var2 - var1.id_2024) / (float)var4, 0.0F, 1.0F);
        float var8 = 1.0F - (float)Math.pow(1.0F - var7, 3.0);
        float var9 = (float)Math.pow(1.0F - var7, 1.35);
        if (var9 <= 0.01F) {
            return null;
        }

        class_243 var10 = this.id_9526(var1, var6);
        if (var10 == null) {
            return null;
        }

        float var11 = class_3532.method_15363(this.NoHurtCamModule.id_0175() / 255.0F * var9, 0.0F, 1.0F);
        float var12 = this.id_6005.id_0175() + this.id_9499.id_0175() * var8;
        float var13 = var1.id_2026;
        float var14 = var1.id_2022 + this.id_9391.id_0175() * ((float)(var2 - var1.id_2024) / 1000.0F);
        return new Cls_204(var10, var12, var11, var13, var14);
    }

    private int id_9524(int var1, float var2) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        Cls_349 var3;
        if (this.id_9496.id_0328()) {
            float var4 = (float)(
                    (System.currentTimeMillis() / (12L) + var1 * (27L))
                        % (360L)
                )
                / 360.0F;
            var3 = Cls_349.id_0686(var4, 0.72F, 1.0F);
        } else if (this.id_4662.id_0328()) {
            var3 = this.id_3770.id_0337();
        } else {
            var3 = Cls_312.AutoToolModule();
        }

        return var3.id_0249(
                class_3532.method_15363(
                    var2 * 255.0F, 0.0F, 255.0F
                )
            )
            .Cls_623();
    }

    private void id_9533(
        class_287 var1,
        Matrix4f var2,
        float var3,
        float var4,
        float var5,
        float var6,
        float var7,
        float var8,
        float var9,
        float var10,
        float var11,
        float var12,
        float var13,
        float var14,
        int var15,
        int var16,
        int var17,
        int var18
    ) {
        var1.method_22918(var2, var3, var4, var5).method_1336(var15, var16, var17, var18);
        var1.method_22918(var2, var6, var7, var8).method_1336(var15, var16, var17, var18);
        var1.method_22918(var2, var9, var10, var11).method_1336(var15, var16, var17, var18);
        var1.method_22918(var2, var12, var13, var14).method_1336(var15, var16, var17, var18);
    }

    private void id_9509(class_287 var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
        var1.method_22918(var2, var3, var4, var5).method_39415(var9);
        var1.method_22918(var2, var6, var7, var8).method_39415(var9);
    }

    private int id_9530(int var1, float var2) {
        int var3 = 0;

        if (Cls_834.id_0021()) {
            var3 = class_3532.method_15340(Math.round(var1 * var2), 0, 255);
            return var3;
        }

        Cls_834.id_0022();
        throw null;
    }

    private static class_243 id_9513(HitMarkerModule var0) {
        return var0.Cls_001();
    }

    private static class_243 id_1300(class_238 var0) {
        return var0.method_1005();
    }

    private static class_238 id_9514(class_1309 var0) {
        return var0.method_5829();
    }

    private static float id_9522(float var0) {
        return class_3532.method_15374(var0);
    }

    private static double id_7500(double var0) {
        return Math.sin(var0);
    }

    private static void id_9531(
        HitMarkerModule var0,
        class_287 var1,
        Matrix4f var2,
        float var3,
        float var4,
        float var5,
        float var6,
        float var7,
        float var8,
        float var9,
        float var10,
        float var11,
        float var12,
        float var13,
        float var14,
        int var15,
        int var16,
        int var17,
        int var18
    ) {
        var0.id_9533(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18);
    }

    private static int id_4022(HitMarkerModule var0, int var1, float var2) {
        return var0.id_9530(var1, var2);
    }

    private static String[] id_9534(String var0) {
        return var0.split("\u0001\u0012", -1);
    }

    private static float id_9521(float var0) {
        return class_3532.method_15374(var0);
    }

    private static boolean id_9535(Cls_658 var0) {
        return var0.id_0525();
    }

    private static double id_9517(class_1309 var0) {
        return var0.method_23318();
    }

    private static double Cls_621(double var0) {
        return Math.cos(var0);
    }

    private static boolean id_4560(class_1309 var0) {
        return var0.method_31481();
    }

    private static float id_9512(Cls_772 var0) {
        return var0.id_0036();
    }

    private static String id_6620(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -754880051 ^ var2 - var5) + id_9506, 26) ^ PhysicsAuditorModule + var5 * -655907051);
        }

        return new String(var4);
    }

    private static double id_9527(double var0) {
        return Math.cos(var0);
    }

    private static int id_9529(HitMarkerModule var0, int var1, float var2) {
        return var0.id_9530(var1, var2);
    }

    private static class_243 id_9515(class_243 var0, class_243 var1) {
        return var0.method_1019(var1);
    }

    private static class_243 id_9511(HitMarkerModule var0, float var1, float var2) {
        return var0.id_0312(var1, var2);
    }

    private static class_243 id_9516(class_238 var0) {
        return var0.method_1005();
    }

    private static boolean id_9510(Cls_802 var0) {
        return var0.id_0504();
    }

    private static void id_9528(
        HitMarkerModule var0,
        class_287 var1,
        Matrix4f var2,
        float var3,
        float var4,
        float var5,
        float var6,
        float var7,
        float var8,
        float var9,
        float var10,
        float var11,
        float var12,
        float var13,
        float var14,
        int var15,
        int var16,
        int var17,
        int var18
    ) {
        var0.id_9533(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18);
    }

    private static int id_9532(HitMarkerModule var0, int var1, float var2) {
        return var0.id_9530(var1, var2);
    }

    private static float id_9301(class_1309 var0) {
        return var0.method_17682();
    }

    private static boolean id_9519(Cls_214 var0) {
        return var0.id_0179();
    }

    private static Optional<class_243> id_5571(class_238 var0, class_243 var1, class_243 var2) {
        return var0.method_992(var1, var2);
    }

    private static double id_6434(class_1309 var0) {
        return var0.method_23317();
    }

    private void id_9505(Cls_657 var1) {
        if (!this.id_9503.isEmpty() && mc.field_1687 != null && mc.field_1773 != null) {
            long var2 = System.currentTimeMillis();
            long var4 = Math.max(1L, Math.round(this.id_4306.id_0175()));

            for (Cls_102 var7 : this.id_9503) {
                if (var2 - var7.id_2024 >= var4) {
                    this.id_9503.remove(var7);
                }
            }

            if (!this.id_9503.isEmpty()) {
                RenderSystem.enableBlend();
                RenderSystem.blendFuncSeparate(class_4535.SRC_ALPHA, class_4534.ONE_MINUS_SRC_ALPHA, class_4535.ONE, class_4534.ONE_MINUS_SRC_ALPHA);
                RenderSystem.disableCull();
                RenderSystem.depthMask(false);
                if (this.id_9502.id_0179()) {
                    RenderSystem.disableDepthTest();
                } else {
                    RenderSystem.enableDepthTest();
                }

                RenderSystem.setShader(class_10142.field_53876);
                class_4184 var14 = var1.id_2095();
                class_243 var8 = var14.method_19326();
                boolean var9 = this.id_9492.id_0328() || this.id_9494.id_0328();
                boolean var10 = this.id_9493.id_0328() || this.id_9494.id_0328();
                if (var9) {
                    class_287 var11 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);

                    for (Cls_102 var13 : this.id_9503) {
                        this.id_9525(var11, var1.id_0335(), var8, var13, var2, var4, var1.id_0333());
                    }

                    class_286.method_43433(var11.method_60800());
                }

                if (var10) {
                    RenderSystem.lineWidth(this.id_9500.id_0175());
                    class_287 var15 = class_289.method_1348().method_60827(class_5596.field_29344, class_290.field_1576);

                    for (Cls_102 var17 : this.id_9503) {
                        this.id_9523(var15, var1.id_0335(), var8, var17, var2, var4, var1.id_0333());
                    }

                    class_286.method_43433(var15.method_60800());
                    RenderSystem.lineWidth(1.0F);
                }

                RenderSystem.defaultBlendFunc();
                RenderSystem.depthMask(true);
                RenderSystem.enableDepthTest();
                RenderSystem.enableCull();
                RenderSystem.disableBlend();
            }
        }
    }

    private boolean FreeLookModule(class_1309 var1) {
        boolean var2 = false;

        block1: {
            if (!(var1 instanceof class_1657)) {
                if (!(var1 instanceof class_1296)) {
                    if (!(var1 instanceof class_1421)) {
                        var2 = id_9535(this.id_2644);
                        break block1;
                    }
                }

                var2 = this.Cls_135.id_0525();
            } else {
                var2 = this.id_9497.id_0525();
            }
        }

        return var2;
    }

    private boolean Cls_502() {
        return this.id_9492.id_0328();
    }

    private static int id_6629(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private boolean id_9498() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_4662.id_0328();
        }
    }
}
