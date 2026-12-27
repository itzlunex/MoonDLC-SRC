package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.class_10142;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_293.class_5596;
import net.minecraft.class_4587.class_4665;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Tracers", category = ModuleCategory.Cls_213, desc = "Draws lines to tracked entities")
public class TracersModule extends ModuleBase {
    private final Cls_214 id_6433 = new Cls_214(this, "Players").id_0305(true);
    private final Cls_214 id_6434 = new Cls_214(this, "Mobs").id_0305(false);
    private final Cls_214 id_5339 = new Cls_214(this, "Show Friends").id_0305(true);
    private final Cls_366 id_6435 = new Cls_366(this, "Max Distance")
        .id_0154(8.0F)
        .id_0155(256.0F)
        .id_0156(4.0F)
        .id_0157(64.0F);
    private final Cls_366 id_6436 = new Cls_366(this, "Line Width")
        .id_0154(0.0F)
        .id_0155(6.0F)
        .id_0156(0.1F)
        .id_0157(1.5F);
    private final Cls_575 Cls_537 = new Cls_575(this, "Target Point");
    private final Cls_743 id_0485 = new Cls_743(this.Cls_537, "Head");
    private final Cls_743 Cls_802 = new Cls_743(this.Cls_537, "Body").id_1416();
    private final Cls_743 id_6437 = new Cls_743(this.Cls_537, "Legs");
    private final Cls_208 id_4983 = new Cls_208(this, "Player Color")
        .id_0303(
            new Cls_349(
                255.0F,
                255.0F,
                255.0F,
                255.0F
            )
        );
    private final Cls_208 id_6438 = new Cls_208(this, "Friend Color")
        .id_0303(
            new Cls_349(
                0.0F,
                195.0F,
                255.0F,
                255.0F
            )
        );
    private final Cls_208 id_5927 = new Cls_208(this, "Mob Color")
        .id_0303(
            new Cls_349(
                255.0F,
                181.0F,
                71.0F,
                255.0F
            )
        );
    private final Cls_255<Cls_657> id_6439 = this::id_6440;
    private static final int id_6441 = -576449624;
    private static final int id_6442 = 712854276;

    @Override
    public void nt() {
    }

    @Override
    public void nc() {
    }

    private static String id_6446(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateLeft(var1 ^ var3 ^ 293397094 ^ var2 ^ var5 * 392066273 ^ id_6441, 20) ^ id_6442);
        }

        return new String(var4);
    }

    private static int id_1428(Color var0) {
        return var0.getAlpha();
    }

    private static class_4588 Cls_575(class_287 var0, Matrix4f var1, float var2, float var3, float var4) {
        return var0.method_22918(var1, var2, var3, var4);
    }

    private boolean id_6449(class_1309 var1) {
        if (var1 instanceof class_1657 var2) {
            if (!this.id_6433.id_0179()) {
                return false;
            } else {
                return id_6450(Moondlc.getInstance().getFriendManager(), var2.method_5477().getString()) && !id_6451(this.id_5339) ? false : !id_6452(var2);
            }
        } else {
            return this.id_6434.id_0179() && var1 instanceof class_1308;
        }
    }

    private void id_6453(class_4587 var1, float var2) {
        if (!mc.field_1690.field_1842 && mc.field_1724 != null && mc.field_1687 != null) {
            if (!(this.id_6436.id_0175() <= 0.0F)) {
                class_243 var3 = mc.field_1773.method_19418().method_19326();
                class_243 var4 = class_243.method_1030(mc.field_1724.method_5695(var2), mc.field_1724.method_5705(var2));
                class_243 var5 = var4.method_1021(0.1);
                class_4665 var6 = var1.method_23760();
                RenderSystem.enableBlend();
                RenderSystem.defaultBlendFunc();
                RenderSystem.disableCull();
                RenderSystem.disableDepthTest();
                GL11.glEnable(2848);
                GL11.glHint(3154, 4354);
                RenderSystem.setShader(class_10142.field_53864);
                RenderSystem.lineWidth(this.id_6436.id_0175());
                class_287 var7 = class_289.method_1348().method_60827(class_5596.field_27377, class_290.field_29337);
                boolean var8 = false;

                for (class_1297 var10 : mc.field_1687.method_18112()) {
                    if (var10 instanceof class_1309 var11 && var11 != mc.field_1724 && var11.method_5805() && this.id_6449(var11)) {
                        double var12 = mc.field_1724.method_5739(var11);
                        if (!(var12 > this.id_6435.id_0175())) {
                            class_243 var14;
                            if (this.Cls_537.id_1907("Head")) {
                                var14 = var11.method_30950(var2).method_1031(0.0, var11.method_18381(var11.method_18376()), 0.0);
                            } else if (this.Cls_537.id_1907("Body")) {
                                var14 = var11.method_30950(var2).method_1031(0.0, var11.method_17682() / 2.0, 0.0);
                            } else {
                                var14 = var11.method_30950(var2);
                            }

                            Color var15 = this.id_6454(var11);
                            this.id_6455(var7, var6, var5, var14.method_1020(var3), var15);
                            var8 = true;
                        }
                    }
                }

                if (var8) {
                    class_286.method_43433(var7.method_60800());
                }

                GL11.glDisable(2848);
                RenderSystem.lineWidth(1.0F);
                RenderSystem.enableDepthTest();
                RenderSystem.enableCull();
                RenderSystem.disableBlend();
            }
        }
    }

    private void id_6455(class_287 var1, class_4665 var2, class_243 var3, class_243 var4, Color var5) {
        Vector3f var6 = this.id_6456(
            (float)(var4.field_1352 - var3.field_1352), (float)(var4.field_1351 - var3.field_1351), (float)(var4.field_1350 - var3.field_1350)
        );
        Cls_575(var1, var2.method_23761(), (float)var3.field_1352, (float)var3.field_1351, (float)var3.field_1350)
            .method_1336(var5.getRed(), var5.getGreen(), var5.getBlue(), id_1428(var5))
            .method_60831(var2, var6.x, var6.y, var6.z);
        var1.method_22918(var2.method_23761(), (float)var4.field_1352, (float)var4.field_1351, (float)var4.field_1350)
            .method_1336(var5.getRed(), var5.getGreen(), id_6457(var5), id_6458(var5))
            .method_60831(var2, var6.x, var6.y, var6.z);
    }

    private Color id_6454(class_1309 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return var1 instanceof class_1657 var2
                ? new Color((id_5451(id_6459()).id_0177(id_6460(var2).getString()) ? this.id_6438.id_0337() : id_6461(this.id_4983)).Cls_623(), true)
                : new Color(this.id_5927.id_0337().Cls_623(), true);
        }
    }

    private void id_6440(Cls_657 var1) {
        this.id_6453(var1.id_0335(), var1.id_0333());
    }

    private Vector3f id_6456(float var1, float var2, float var3) {
        float var4 = 0.0F;
        Vector3f var5 = null;

        var4 = id_6464(var1 * var1 + var2 * var2 + var3 * var3);
        if (var4 <= 1.0E-4F) {
            var5 = new Vector3f(0.0F, 1.0F, 0.0F);
        } else {
            var5 = new Vector3f(var1 / var4, var2 / var4, var3 / var4);
        }

        return var5;
    }

    private static boolean id_6452(class_1657 var0) {
        return var0.method_7325();
    }

    private static class_2561 id_6460(class_1657 var0) {
        return var0.method_5477();
    }

    private static int id_6458(Color var0) {
        return var0.getAlpha();
    }

    private static Moondlc id_6459() {
        return Moondlc.getInstance();
    }

    private static Cls_349 id_6461(Cls_208 var0) {
        return var0.id_0337();
    }

    private static int id_6457(Color var0) {
        return var0.getBlue();
    }

    private static Cls_769 id_5451(Moondlc var0) {
        return var0.getFriendManager();
    }

    private static String[] id_6448(String var0) {
        return var0.split("\b\u000e", -1);
    }

    private static String[] nnu4uv9f0(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_6450(Cls_769 var0, String var1) {
        return var0.id_0177(var1);
    }

    private static float id_6464(float var0) {
        return class_3532.method_15355(var0);
    }

    private static boolean id_6451(Cls_214 var0) {
        return var0.id_0179();
    }
}
