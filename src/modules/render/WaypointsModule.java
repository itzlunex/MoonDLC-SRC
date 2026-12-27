package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.Map.Entry;
import net.minecraft.class_10142;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_7833;
import net.minecraft.class_9801;
import net.minecraft.class_293.class_5596;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Waypoints", category = ModuleCategory.Cls_213, desc = "World waypoints by coordinates. Use $wp")
public class WaypointsModule extends ModuleBase {
    private static WaypointsModule id_2479;
    private final Cls_575 id_2480 = new Cls_575(this, "Arrow Style");
    private final Cls_743 id_2481 = new Cls_743(this.id_2480, "2D").id_1416();
    private final Cls_743 id_0816 = new Cls_743(this.id_2480, "3D");
    private final Cls_208 id_1696 = new Cls_208(this, "Arrow Color")
        .id_0303(
            new Cls_349(
                255.0F,
                255.0F,
                255.0F,
                255.0F
            )
        );
    private final Cls_208 id_1311 = new Cls_208(this, "Text Color")
        .id_0303(
            new Cls_349(
                255.0F,
                255.0F,
                255.0F,
                255.0F
            )
        );
    private float id_1397 = 25.0F;
    private static class_2960 id_2424 = Moondlc.id("textures/images/waypoints/arrow.png");
    private static class_2960 id_2484 = Moondlc.id("textures/images/waypoints/arrow_3d.png");
    private final Cls_255<Cls_021> id_2485 = this::id_2486;
    private static final int IgnoreEntityModule = -357970345;
    private static final int id_2487 = 803132307;

    public WaypointsModule() {
        id_2479 = this;
    }

    private static String id_2489(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ -1997238094 ^ var2 ^ var5 * 1749673041 ^ IgnoreEntityModule, 25) ^ id_2487);
        }

        return new String(var4);
    }

    public static WaypointsModule id_2490() {
        return id_2479;
    }

    private void id_2486(Cls_021 var1) {
        if (mc.field_1724 != null && mc.field_1687 != null && !mc.field_1690.field_1842) {
            Cls_696 var2 = Moondlc.getInstance().getWayPointsManager();
            if (var2 != null && !var2.id_2493().isEmpty()) {
                double var3 = mc.field_1724.method_23317();
                double var5 = mc.field_1724.method_23321();
                float var7 = mc.field_1724.method_36454();
                int var8 = mc.method_22683().method_4486() / 2;
                int var9 = mc.method_22683().method_4502() / 2;
                double var10 = mc.field_1724.method_23317() - mc.field_1724.field_6014;
                double var12 = mc.field_1724.method_23321() - mc.field_1724.field_5969;
                float var14 = (float)Math.sqrt(var10 * var10 + var12 * var12) * 20.0F;
                float var15 = class_3532.method_16439(
                    class_3532.method_15363(var14 / 8.0F, 0.0F, 1.0F),
                    25.0F,
                    45.0F
                );
                this.id_1397 = this.id_1397 + (var15 - this.id_1397) * 0.1F;
                Cls_721 var16 = var1.id_0821();
                class_4587 var17 = var16.method_51448();

                for (Entry var19 : var2.id_2493()) {
                    String var20 = (String)var19.getKey();
                    class_243 var21 = (class_243)var19.getValue();
                    double var22 = var21.field_1352 - var3;
                    double var24 = var21.field_1350 - var5;
                    double var26 = Math.sqrt(var22 * var22 + var24 * var24);
                    if (!(var26 < 0.1)) {
                        double var28 = Math.toDegrees(Math.atan2(var24, var22));
                        double var30 = class_3532.method_15338(var28 - var7 + 180.0);
                        float var32 = (float)(var8 + Math.cos(Math.toRadians(var30)) * this.id_1397);
                        float var33 = (float)(var9 + Math.sin(Math.toRadians(var30)) * this.id_1397);
                        var17.method_22903();
                        var17.method_46416(var32, var33, 0.0F);
                        var17.method_22907(
                            class_7833.field_40718.rotationDegrees((float)var30 + 90.0F)
                        );
                        boolean var34 = this.id_2480.id_1907("3D");
                        if (var34) {
                            this.id_2494(
                                var17,
                                -5.0F,
                                -5.0F,
                                10.0F,
                                10.0F,
                                this.id_1696.id_0337()
                            );
                        } else {
                            this.Cls_214(
                                var17,
                                -5.0F,
                                -5.0F,
                                10.0F,
                                10.0F,
                                this.id_1696.id_0337()
                            );
                        }

                        var17.method_22909();
                        Color var35 = new Color(this.id_1311.id_0337().Cls_623());
                        float var36 = var33 + 5.0F;
                        Cls_121.id_1879.id_2495(var17, var20, var32, var36, 6.4F, var35);
                        Cls_121.id_1879
                            .id_2495(
                                var17,
                                String.format("%.0fm", var26),
                                var32,
                                var36 + 6.4F + 2.0F,
                                4.4F,
                                var35
                            );
                    }
                }
            }
        }
    }

    private void id_2494(class_4587 var1, float var2, float var3, float var4, float var5, Cls_349 var6) {
        var1.method_22903();
        Matrix4f var7 = var1.method_23760().method_23761();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShader(class_10142.field_53880);
        RenderSystem.setShaderTexture(0, id_2484);
        float var8 = var6.id_0349() / 255.0F;
        float var9 = var6.id_0325() / 255.0F;
        float var10 = var6.id_0352() / 255.0F;
        float var11 = var6.id_0326() / 255.0F;
        class_287 var12 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
        var12.method_22918(var7, var2, var3, -1.0F).method_22913(0.0F, 0.0F).method_22915(var8 * 0.4F, var9 * 0.4F, var10 * 0.4F, var11);
        var12.method_22918(var7, var2, var3 + var5, -1.0F).method_22913(0.0F, 1.0F).method_22915(var8 * 0.4F, var9 * 0.4F, var10 * 0.4F, var11);
        var12.method_22918(var7, var2 + var4, var3 + var5, -1.0F).method_22913(1.0F, 1.0F).method_22915(var8 * 0.4F, var9 * 0.4F, var10 * 0.4F, var11);
        var12.method_22918(var7, var2 + var4, var3, -1.0F).method_22913(1.0F, 0.0F).method_22915(var8 * 0.4F, var9 * 0.4F, var10 * 0.4F, var11);
        class_9801 var13 = var12.method_60794();
        if (var13 != null) {
            class_286.method_43433(var13);
        }

        var12 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
        var12.method_22918(var7, var2, var3, -0.5F).method_22913(0.0F, 0.0F).method_22915(var8 * 0.7F, var9 * 0.7F, var10 * 0.7F, var11);
        var12.method_22918(var7, var2, var3 + var5, -0.5F).method_22913(0.0F, 1.0F).method_22915(var8 * 0.7F, var9 * 0.7F, var10 * 0.7F, var11);
        var12.method_22918(var7, var2 + var4, var3 + var5, -0.5F).method_22913(1.0F, 1.0F).method_22915(var8 * 0.7F, var9 * 0.7F, var10 * 0.7F, var11);
        var12.method_22918(var7, var2 + var4, var3, -0.5F).method_22913(1.0F, 0.0F).method_22915(var8 * 0.7F, var9 * 0.7F, var10 * 0.7F, var11);
        class_9801 var14 = var12.method_60794();
        if (var14 != null) {
            class_286.method_43433(var14);
        }

        var12 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
        var12.method_22918(var7, var2, var3, 0.0F).method_22913(0.0F, 0.0F).method_22915(var8, var9, var10, var11);
        var12.method_22918(var7, var2, var3 + var5, 0.0F).method_22913(0.0F, 1.0F).method_22915(var8, var9, var10, var11);
        var12.method_22918(var7, var2 + var4, var3 + var5, 0.0F).method_22913(1.0F, 1.0F).method_22915(var8, var9, var10, var11);
        var12.method_22918(var7, var2 + var4, var3, 0.0F).method_22913(1.0F, 0.0F).method_22915(var8, var9, var10, var11);
        class_9801 var15 = var12.method_60794();
        if (var15 != null) {
            class_286.method_43433(var15);
        }

        RenderSystem.disableBlend();
        var1.method_22909();
    }

    private static String[] id_2497(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private void Cls_214(class_4587 var1, float var2, float var3, float var4, float var5, Cls_349 var6) {
        var1.method_22903();
        Matrix4f var7 = var1.method_23760().method_23761();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShader(class_10142.field_53880);
        RenderSystem.setShaderTexture(0, id_2424);
        class_287 var8 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
        float var9 = var6.id_0349() / 255.0F;
        float var10 = var6.id_0325() / 255.0F;
        float var11 = var6.id_0352() / 255.0F;
        float var12 = var6.id_0326() / 255.0F;
        var8.method_22918(var7, var2, var3, 0.0F).method_22913(0.0F, 0.0F).method_22915(var9, var10, var11, var12);
        var8.method_22918(var7, var2, var3 + var5, 0.0F).method_22913(0.0F, 1.0F).method_22915(var9, var10, var11, var12);
        var8.method_22918(var7, var2 + var4, var3 + var5, 0.0F).method_22913(1.0F, 1.0F).method_22915(var9, var10, var11, var12);
        var8.method_22918(var7, var2 + var4, var3, 0.0F).method_22913(1.0F, 0.0F).method_22915(var9, var10, var11, var12);
        class_9801 var13 = var8.method_60794();
        if (var13 != null) {
            class_286.method_43433(var13);
        }

        RenderSystem.disableBlend();
        var1.method_22909();
    }
}
