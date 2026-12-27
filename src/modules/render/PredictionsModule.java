package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.platform.GlStateManager.class_4534;
import com.mojang.blaze3d.platform.GlStateManager.class_4535;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.class_10142;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1667;
import net.minecraft.class_1676;
import net.minecraft.class_1684;
import net.minecraft.class_1685;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_3857;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import net.minecraft.class_239.class_240;
import net.minecraft.class_293.class_5596;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Predictions", category = ModuleCategory.Cls_213, desc = "Predicts projectile trajectories")
public class PredictionsModule extends ModuleBase {
    private final Cls_214 id_9272 = new Cls_214(this, "Ender Pearl").id_0305(true);
    private final Cls_214 id_4523 = new Cls_214(this, "Trident").id_0305(false);
    private final Cls_214 Cls_266 = new Cls_214(this, "Arrow").id_0305(false);
    private final Cls_214 id_10467 = new Cls_214(this, "Through walls").id_0305(true);
    private final Cls_214 id_11691 = new Cls_214(this, "Friendly indicator").id_0305(false);
    private final Cls_208 id_4839 = new Cls_208(this, "Friend Color", this::id_11692)
        .id_0303(new Cls_349(0.0F, 255.0F, 0.0F, 255.0F));
    private final Cls_214 id_11693 = new Cls_214(this, "Show Thrower").id_0305(true);
    private final Cls_208 id_7757 = new Cls_208(this, "Panel Color")
        .id_0303(
            new Cls_349(
                18.0F,
                19.0F,
                24.0F,
                142.0F
            )
        );
    private final Cls_214 id_11161 = new Cls_214(this, "Liquid").id_0305(false);
    private final List<id_11693> id_3908 = new ArrayList<>();
    private final Cls_255<Cls_657> id_6447 = this::id_9638;
    private final Cls_255<Cls_021> id_11030 = this::id_11191;
    private static final int id_6185 = -510387573;
    private static final int Cls_031 = -1398970839;

    private void id_11191(Cls_021 var1) {
        this.id_11694(var1);
    }

    private class_243 id_11217(class_1297 var1, class_243 var2) {
        class_243 var3 = var2;
        var3 = id_1283(var1)
            ? var3.method_1021(0.8)
            : id_10070(var3, 0.99);
        if (!var1.method_5740()) {
            var3 = var3.method_1023(0.0, 0.03, 0.0);
        }

        return var3;
    }

    private void id_11696(Cls_657 var1) {
        class_4587 var2 = var1.id_0335();
        this.id_3908.clear();
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(false);
        RenderSystem.enableBlend();
        RenderSystem.blendFuncSeparate(class_4535.SRC_ALPHA, class_4534.ONE_MINUS_SRC_ALPHA, class_4535.ONE, class_4534.ZERO);
        RenderSystem.setShader(class_10142.field_53876);

        for (class_1297 var4 : mc.field_1687.method_18112()) {
            boolean var5 = var4 instanceof class_1684;
            boolean var6 = var4 instanceof class_1685 var7 && !var7.method_7441() && !var7.field_36331;
            boolean var14 = var4 instanceof class_1667;
            if ((var5 && this.id_9272.id_0179() || var6 && this.id_4523.id_0179() || var14 && this.Cls_266.id_0179())
                && (!var14 && !var6 || !(var4.method_18798().method_1027() < 0.001))) {
                UUID var8 = ((class_1676)var4).method_24921() != null ? ((class_1676)var4).method_24921().method_5667() : null;
                class_1657 var9 = var8 != null ? mc.field_1687.method_18470(var8) : null;
                boolean var10 = false;
                String var11 = "Unknown";
                if (var9 != null) {
                    String var12 = var9.method_5477().getString();
                    var10 = Moondlc.getInstance().getFriendManager().id_0177(var12) || var12.equals(mc.method_1548().method_1676());
                    var11 = mc.method_1548().method_1676().equals(var12) ? "You" : var12;
                }

                class_1799 var15;
                if (var4 instanceof class_3857 var13) {
                    var15 = var13.method_7495();
                } else if (var4 instanceof class_1685) {
                    var15 = new class_1799(class_1802.field_8547);
                } else if (var4 instanceof class_1667) {
                    var15 = new class_1799(class_1802.field_8107);
                } else {
                    var15 = new class_1799(class_1802.field_8634);
                }

                this.id_10521(var4, var10, var15, var11, var2);
            }
        }

        RenderSystem.depthMask(true);
        RenderSystem.enableDepthTest();
        RenderSystem.disableBlend();
    }

    private void id_11694(Cls_021 var1) {
        Cls_721 var2 = var1.id_0821();
        class_4587 var3 = var2.method_51448();
        Cls_481 var4 = Cls_295.id_2372.id_1295(7.0F);

        for (id_11693 var6 : this.id_3908) {
            class_241 var7 = Cls_027.id_0878(new class_243(var6.id_1297.field_1352, var6.id_1297.field_1351, var6.id_1297.field_1350));
            if (var7 != null) {
                float var8 = 4.0F;
                float var9 = 4.0F;
                float var10 = 1.0F;
                float var11 = 16.0F * var10;
                String var12 = String.format("%.1fs", var6.id_7160 * 50 / 1000.0);
                float var13 = var4.id_0234(var12);
                float var14 = Math.max(var11, var13) + var8 * 2.0F;
                float var15 = var9 * 2.0F + var11 + 2.0F + var4.id_8276();
                float var16 = var7.field_1343 - var14 / 2.0F;
                float var17 = var7.field_1342;
                if (this.id_11161.id_0179()) {
                    var2.drawLiquidGlass(var16, var17, var14, var15, 1.0F, Cls_691.all(2.0F), this.id_7757.id_0337(), true);
                } else {
                    var2.drawRoundedRect(var16, var17, var14, var15, Cls_691.all(2.0F), this.id_7757.id_0337());
                }

                float var18 = var16 + (var14 - var11) / 2.0F;
                float var19 = var17 + var9;
                var2.drawItem(var6.id_5052, var18, var19, var10);
                float var20 = var16 + (var14 - var13) / 2.0F;
                float var21 = var17 + var9 + var11 + 2.0F;
                var2.drawText(var4, var12, var20, var21, Cls_312.id_2373());
                if (this.id_11693.id_0179() && !var6.id_10953.contains("Unknown")) {
                    float var22 = var4.id_0234(var6.id_10953);
                    float var23 = var7.field_1343 - var22 / 2.0F;
                    float var24 = var17 + var15 + 2.0F;
                    Cls_349 var25 = var6.id_8994 && this.id_11691.id_0179() ? this.id_4839.id_0337() : Cls_312.id_2373();
                    var2.drawText(var4, var6.id_10953, var23, var24, var25);
                }
            }
        }
    }

    private void id_9638(Cls_657 var1) {
        this.id_11696(var1);
    }

    private boolean id_11692() {
        return !this.id_11691.id_0179();
    }

    private static String[] id_11183(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static class_243 id_10070(class_243 var0, double var1) {
        return var0.method_1021(var1);
    }

    private static String id_11697(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ -1988552220) + var2 ^ var5 * -1331484375) ^ id_6185) + Cls_031);
        }

        return new String(var4);
    }

    private static String[] tn2x85h4q(String var0) {
        return var0.split("\u0003\u0014", -1);
    }

    private void id_10521(class_1297 var1, boolean var2, class_1799 var3, String var4, class_4587 var5) {
        Cls_349 var6 = var2 && this.id_11691.id_0179() ? this.id_4839.id_0337() : Cls_312.AutoToolModule();
        class_243 var7 = var1.method_18798();
        class_243 var8 = var1.method_19538();
        int var10 = 0;
        float var11 = var6.id_0349() / 255.0F;
        float var12 = var6.id_0325() / 255.0F;
        float var13 = var6.id_0352() / 255.0F;
        float var14 = var6.id_0326() / 255.0F;

        for (int var15 = 0; var15 <= 149; var15++) {
            class_243 var9 = var8;
            var8 = var8.method_1019(var7);
            var7 = this.id_11217(var1, var7);
            boolean var16 = this.id_10467.id_0179();
            Matrix4f var17 = var5.method_23760().method_23761();
            class_287 var18 = class_289.method_1348().method_60827(class_5596.field_29344, class_290.field_1576);
            if (var16) {
                var18.method_22918(var17, (float)var9.field_1352, (float)var9.field_1351, (float)var9.field_1350).method_22915(var11, var12, var13, var14);
            }

            class_3965 var19 = mc.field_1687.method_17742(new class_3959(var9, var8, class_3960.field_17558, class_242.field_1348, var1));
            if (var19.method_17783() == class_240.field_1332) {
                var8 = var19.method_17784();
            }

            if (var16) {
                var18.method_22918(var17, (float)var8.field_1352, (float)var8.field_1351, (float)var8.field_1350).method_22915(var11, var12, var13, var14);
                class_286.method_43433(var18.method_60800());
            } else {
                var18.method_60800();
            }

            if (var19.method_17783() == class_240.field_1332 || var8.field_1351 < -128.0) {
                this.id_3908.add(new id_11693(var8, var10, var2, var3, var4));
                break;
            }

            var10++;
        }
    }

    private static boolean id_1283(class_1297 var0) {
        return var0.method_5799();
    }
}
