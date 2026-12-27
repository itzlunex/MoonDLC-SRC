package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import net.minecraft.class_10142;
import net.minecraft.class_10156;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_284;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_591;
import net.minecraft.class_5944;
import net.minecraft.class_630;
import net.minecraft.class_6367;
import net.minecraft.class_9801;
import net.minecraft.class_293.class_5596;
import net.minecraft.class_4587.class_4665;
import net.minecraft.class_630.class_628;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

public final class Cls_020 {
    private static final class_10156 Cls_026 = null;
    private static final class_10156 id_0723 = null;
    private static final class_10156 id_0724 = null;
    private static final class_10156 id_0725 = null;
    private static final Map id_0726 = new java.util.HashMap();
    private static final Map id_0727 = new java.util.HashMap();
    private static final Field id_0728 = null;
    private static final Field id_0729 = null;
    private class_6367 id_0730;
    private long id_0731 = -9223372036854775808L;
    private static final int id_0365 = 967540057;
    private static final int Cls_437 = 653626740;

    public Cls_020() {
    }

    private static String Cls_163(String var0, int var1, int var2, int var3) {
        return id_0737(var0, var1, var2, var3);
    }

    private Cls_401 id_0738(class_4665 var1, float var2, float var3, float var4, class_243 var5) {
        Vector3f var6 = var1.method_23761().transformPosition(var2, var3, var4, new Vector3f());
        double var7 = var6.x + var5.field_1352;
        double var9 = var6.y + var5.field_1351;
        double var11 = var6.z + var5.field_1350;
        Vector2f var13 = Cls_047.id_0701(var7, var9, var11);
        return !this.id_0739(var13)
            ? new Cls_401(var2, var3, var4, this.id_0740(var2, var4), this.id_0741(var3), true)
            : new Cls_401(var2, var3, var4, this.id_0742(var13), this.id_0743(var13), true);
    }

    private void id_0744(int var1, int var2) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        block1: {
            if (this.id_0730 != null) {
                if (this.id_0730.field_1482 == var1) {
                    if (this.id_0730.field_1481 == var2) {
                        break block1;
                    }
                }

                this.id_0730.method_1234(var1, var2);
            } else {
                this.id_0730 = new class_6367(var1, var2, false);
            }
        }
    }

    private class_10156 id_0746(Cls_488 var1) {
        class_10156 var2 = null;

        if (!id_0749(var1)) {
            if (var1.id_0748()) {
                var2 = id_0724;
            } else if (var1.id_0747()) {
                var2 = id_0725;
            } else {
                var2 = Cls_026;
            }
        } else {
            var2 = id_0723;
        }

        return var2;
    }

    private static int id_0750(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    public void id_0751(class_4587 var1, class_591 var2, Cls_488 var3) {
        if (var3.id_0752()) {
            this.id_0753(var1, var2, var3);
        } else if (var3.id_0394()) {
            this.id_0754(var1, var2, var3);
        } else {
            if (var3.id_0755() || var3.id_0756() || var3.id_0748() || var3.id_0747()) {
                this.id_0757(var1, var2, var3);
            }
        }
    }

    private static class_284 id_0758(class_5944 var0, String var1) {
        return var0.method_34582(var1);
    }

    private void id_0757(class_4587 var1, class_591 var2, Cls_488 var3) {
        if (!this.id_0759()) {
            this.id_0754(var1, var2, var3);
        } else {
            boolean var4 = !var3.id_0760();
            int var5 = var3.id_0761();
            Cls_349 var6 = var3.id_0762();
            RenderSystem.enableCull();
            GL11.glEnable(2960);
            GL11.glClear(1024);
            GL11.glStencilMask(255);
            GL11.glStencilFunc(514, 0, 255);
            GL11.glStencilOp(7680, 7680, 7681);

            for (int var7 = 0; var7 < var5; var7++) {
                float var8 = var7 * 0.011F;
                int var9 = Math.max(18, Math.round(var3.id_0763() / (1.0F + var7 * 0.95F)));
                this.id_0764(var1, var2.field_3398, var4, var8, var9, var6, var3);
                this.id_0764(var1, var2.field_3391, var4, var8, var9, var6, var3);
                this.id_0764(var1, var2.field_3401, var4, var8, var9, var6, var3);
                this.id_0764(var1, var2.field_27433, var4, var8, var9, var6, var3);
                this.id_0764(var1, var2.field_3392, var4, var8, var9, var6, var3);
                this.id_0764(var1, var2.field_3397, var4, var8, var9, var6, var3);
            }

            GL11.glDisable(2960);
        }
    }

    private float id_0742(Vector2f var1) {
        float var2 = Math.max(1.0F, class_310.method_1551().method_22683().method_4486());
        return class_3532.method_15363(var1.x / var2, 0.0F, 1.0F);
    }

    private static boolean id_0749(Cls_488 var0) {
        return var0.id_0756();
    }

    private void id_0764(class_4587 var1, class_630 var2, boolean var3, float var4, int var5, Cls_349 var6, Cls_488 var7) {
        if (var2 != null && !var2.field_38456 && var2.field_3665) {
            var1.method_22903();
            var2.method_22703(var1);
            class_4665 var8 = var1.method_23760();

            for (class_628 var10 : this.id_0765(var2)) {
                float var11 = var10.field_3645 / 16.0F - var4;
                float var12 = var10.field_3644 / 16.0F - var4;
                float var13 = var10.field_3643 / 16.0F - var4;
                float var14 = var10.field_3648 / 16.0F + var4;
                float var15 = var10.field_3647 / 16.0F + var4;
                float var16 = var10.field_3646 / 16.0F + var4;
                this.id_0766(var8, var11, var12, var13, var14, var15, var16, var3, var5, var6, var7);
            }

            for (class_630 var18 : this.id_0767(var2)) {
                this.id_0764(var1, var18, var3, var4, var5, var6, var7);
            }

            var1.method_22909();
        }
    }

    private boolean id_0739(Vector2f var1) {
        return var1.x != 3.4028235E38F
            && var1.y != 3.4028235E38F
            && !Float.isNaN(var1.x)
            && !Float.isNaN(var1.y);
    }

    private static String id_0768(String var0, int var1, int var2, int var3) {
        return id_0737(var0, var1, var2, var3);
    }

    private static void id_0769(class_284 var0, float var1) {
        var0.method_1251(var1);
    }

    private static String id_0770(String var0, int var1, int var2, int var3) {
        return id_0737(var0, var1, var2, var3);
    }

    private void id_0771(class_4587 var1, class_630 var2, int var3, int var4, boolean var5, float var6, float var7) {
        if (var2 != null && !var2.field_38456 && var2.field_3665) {
            var1.method_22903();
            var2.method_22703(var1);
            class_4665 var8 = var1.method_23760();

            for (class_628 var10 : this.id_0765(var2)) {
                float var11 = var10.field_3645 / 16.0F - var7;
                float var12 = var10.field_3644 / 16.0F - var7;
                float var13 = var10.field_3643 / 16.0F - var7;
                float var14 = var10.field_3648 / 16.0F + var7;
                float var15 = var10.field_3647 / 16.0F + var7;
                float var16 = var10.field_3646 / 16.0F + var7;
                this.id_0772(var8, var11, var12, var13, var14, var15, var16, var3, var4, var5, var6);
            }

            for (class_630 var18 : this.id_0767(var2)) {
                this.id_0771(var1, var18, var3, var4, var5, var6, var7);
            }

            var1.method_22909();
        }
    }

    private List<class_628> id_0765(class_630 var1) {
        List var2 = (List)id_0726.get(var1);
        if (var2 != null) {
            return var2;
        }

        if (id_0728 == null) {
            return List.of();
        }

        try {
            List var3 = (List)id_0728.get(var1);
            var2 = var3 != null && !var3.isEmpty() ? id_0776(var3) : id_0777();
            id_0726.put(var1, var2);
            return var2;
        } catch (Exception var6) {
            return id_0778();
        }
    }

    private void id_0779(class_4665 var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, boolean var9) {
        int var10 = var8 >> 24 & 0xFF;
        int var11 = var8 >> 16 & 0xFF;
        int var12 = var8 >> 8 & 0xFF;
        int var13 = var8 & 0xFF;
        Matrix4f var14 = var1.method_23761();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableCull();
        if (!var9) {
            RenderSystem.disableDepthTest();
        } else {
            RenderSystem.enableDepthTest();
            RenderSystem.depthFunc(515);
        }

        RenderSystem.depthMask(false);
        RenderSystem.setShader(class_10142.field_53876);
        class_287 var15 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);
        var15.method_22918(var14, var2, var3, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var3, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var3, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var3, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var6, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var6, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var6, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var6, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var3, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var6, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var6, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var3, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var3, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var3, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var6, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var6, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var3, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var3, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var6, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var2, var6, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var3, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var6, var4).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var6, var7).method_1336(var11, var12, var13, var10);
        var15.method_22918(var14, var5, var3, var7).method_1336(var11, var12, var13, var10);
        class_286.method_43433(var15.method_60800());
        RenderSystem.depthMask(true);
        if (!var9) {
            RenderSystem.enableDepthTest();
        }

        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private float id_0743(Vector2f var1) {
        float var2 = 0.0F;
        float var3 = 0.0F;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        var2 = Math.max(1.0F, class_310.method_1551().method_22683().method_4502());
        var3 = class_3532.method_15363(1.0F - var1.y / var2, 0.0F, 1.0F);
        return var3;
    }

    private static float id_0331(Cls_488 var0) {
        return var0.id_0780();
    }

    public void id_0781() {
        if (this.id_0730 != null) {
            this.id_0730.method_1238();
            this.id_0730 = null;
        }

        this.id_0731 = -9223372036854775808L;
    }

    private long id_0782(class_310 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            long var2 = var1.field_1687 != null ? var1.field_1687.method_8510() : 0L;
            int var4 = Math.round(var1.method_61966().method_60637(false) * 10000.0F);
            return var2 << 16 ^ var4 & (65535L);
        }
    }

    private static String id_0737(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 1774696460) + var2 ^ var5 * -1976814271) ^ id_0365) + Cls_437);
        }

        return new String(var4);
    }

    private void id_0766(class_4665 var1, float var2, float var3, float var4, float var5, float var6, float var7, boolean var8, int var9, Cls_349 var10, Cls_488 var11) {
        if (this.id_0730 != null && var9 > 0) {
            class_310 var12 = class_310.method_1551();
            if (var12.method_1561().field_4686 != null) {
                class_243 var13 = var12.method_1561().field_4686.method_19326();
                Cls_401 var14 = this.id_0738(var1, var2, var3, var4, var13);
                Cls_401 var15 = this.id_0738(var1, var2, var3, var7, var13);
                Cls_401 var16 = this.id_0738(var1, var2, var6, var4, var13);
                Cls_401 var17 = this.id_0738(var1, var2, var6, var7, var13);
                Cls_401 var18 = this.id_0738(var1, var5, var3, var4, var13);
                Cls_401 var19 = this.id_0738(var1, var5, var3, var7, var13);
                Cls_401 var20 = this.id_0738(var1, var5, var6, var4, var13);
                Cls_401 var21 = this.id_0738(var1, var5, var6, var7, var13);
                RenderSystem.enableBlend();
                RenderSystem.defaultBlendFunc();
                RenderSystem.enableCull();
                if (!var8) {
                    RenderSystem.disableDepthTest();
                } else {
                    RenderSystem.enableDepthTest();
                    RenderSystem.depthFunc(515);
                }

                GL11.glEnable(32823);
                GL11.glPolygonOffset(-1.2F, -1.2F);
                RenderSystem.depthMask(false);
                RenderSystem.setShaderTexture(0, this.id_0730.method_30277());
                class_5944 var22 = RenderSystem.setShader(this.id_0746(var11));
                this.id_0783(var22, var10, var11);
                class_287 var23 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
                Matrix4f var24 = var1.method_23761();
                boolean var25 = false;
                var25 |= this.id_0784(var23, var24, var14, var18, var19, var15, var9);
                var25 |= this.id_0784(var23, var24, var16, var17, var21, var20, var9);
                var25 |= this.id_0784(var23, var24, var14, var16, var20, var18, var9);
                var25 |= this.id_0784(var23, var24, var15, var19, var21, var17, var9);
                var25 |= this.id_0784(var23, var24, var14, var15, var17, var16, var9);
                var25 |= this.id_0784(var23, var24, var18, var20, var21, var19, var9);
                if (var25) {
                    class_286.method_43433(var23.method_60800());
                } else {
                    class_9801 var26 = var23.method_60794();
                    if (var26 != null) {
                        var26.close();
                    }
                }

                RenderSystem.depthMask(true);
                GL11.glDisable(32823);
                GL11.glPolygonOffset(0.0F, 0.0F);
                if (var8) {
                    RenderSystem.depthFunc(515);
                } else {
                    RenderSystem.enableDepthTest();
                }

                RenderSystem.enableCull();
                RenderSystem.disableBlend();
            }
        }
    }

    private static class_284 id_0785(class_5944 var0, String var1) {
        return var0.method_34582(var1);
    }

    private static String id_0786(String var0, int var1, int var2, int var3) {
        return id_0737(var0, var1, var2, var3);
    }

    private static class_284 id_0010(class_5944 var0, String var1) {
        return var0.method_34582(var1);
    }

    private boolean id_0759() {
        class_310 var1 = class_310.method_1551();
        class_276 var2 = var1.method_1522();
        if (var2 == null) {
            return false;
        }

        long var3 = this.id_0782(var1);
        if (this.id_0730 != null && this.id_0731 == var3) {
            return true;
        }

        this.id_0744(var2.field_1482, var2.field_1481);
        this.id_0730.method_1235(false);
        GL30.glBindFramebuffer(36008, var2.field_1476);
        GL30.glBlitFramebuffer(
            0,
            0,
            var2.field_1482,
            var2.field_1481,
            0,
            0,
            this.id_0730.field_1482,
            this.id_0730.field_1481,
            16384,
            9729
        );
        var2.method_1235(false);
        this.id_0731 = var3;
        return true;
    }

    private void id_0754(class_4587 var1, class_591 var2, Cls_488 var3) {
        boolean var4 = !var3.id_0760();
        Cls_349 var5 = var3.id_0762();
        int var6 = var3.id_0761();
        RenderSystem.enableCull();
        GL11.glEnable(2960);
        GL11.glClear(1024);
        GL11.glStencilMask(255);
        GL11.glStencilFunc(514, 0, 255);
        GL11.glStencilOp(7680, 7680, 7681);

        for (int var7 = 0; var7 < var6; var7++) {
            float var8 = var7 * 0.012F;
            int var9 = Math.max(8, Math.round(var3.id_0763() / (1.0F + var7 * 1.5F)));
            int var10 = Math.max(4, Math.round(var3.id_0787() / (1.0F + var7 * 1.5F)));
            int var11 = new Cls_349(var5.id_0349(), var5.id_0325(), var5.id_0352(), var9).Cls_623();
            int var12 = new Cls_349(var5.id_0349(), var5.id_0325(), var5.id_0352(), var10).Cls_623();
            this.id_0771(var1, var2.field_3398, var11, var12, var4, var3.Cls_619(), var8);
            this.id_0771(var1, var2.field_3391, var11, var12, var4, var3.Cls_619(), var8);
            this.id_0771(var1, var2.field_3401, var11, var12, var4, var3.Cls_619(), var8);
            this.id_0771(var1, var2.field_27433, var11, var12, var4, var3.Cls_619(), var8);
            this.id_0771(var1, var2.field_3392, var11, var12, var4, var3.Cls_619(), var8);
            this.id_0771(var1, var2.field_3397, var11, var12, var4, var3.Cls_619(), var8);
        }

        GL11.glDisable(2960);
    }

    private void id_0788(class_4587 var1, class_630 var2, int var3, boolean var4, float var5) {
        if (var2 != null && !var2.field_38456 && var2.field_3665) {
            var1.method_22903();
            var2.method_22703(var1);
            class_4665 var6 = var1.method_23760();

            for (class_628 var8 : this.id_0765(var2)) {
                float var9 = var8.field_3645 / 16.0F - var5;
                float var10 = var8.field_3644 / 16.0F - var5;
                float var11 = var8.field_3643 / 16.0F - var5;
                float var12 = var8.field_3648 / 16.0F + var5;
                float var13 = var8.field_3647 / 16.0F + var5;
                float var14 = var8.field_3646 / 16.0F + var5;
                this.id_0779(var6, var9, var10, var11, var12, var13, var14, var3, var4);
            }

            for (class_630 var16 : this.id_0767(var2)) {
                this.id_0788(var1, var16, var3, var4, var5);
            }

            var1.method_22909();
        }
    }

    private List<class_630> id_0767(class_630 var1) {
        List var2 = (List)id_0727.get(var1);
        if (var2 != null) {
            return var2;
        }

        if (id_0729 == null) {
            return List.of();
        }

        try {
            Map var3 = (Map)id_0789(id_0729, var1);
            if (var3 != null && !var3.isEmpty()) {
                ArrayList var4 = new ArrayList(var3.size());

                for (Object var6 : var3.values()) {
                    if (var6 instanceof class_630 var7) {
                        var4.add(var7);
                    }
                }

                var2 = var4.isEmpty() ? List.of() : List.copyOf(var4);
            } else {
                var2 = List.of();
            }

            id_0727.put(var1, var2);
            return var2;
        } catch (Exception var10) {
            return id_0790();
        }
    }

    private void id_0772(class_4665 var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, boolean var10, float var11) {
        int var12 = var8 >> 24 & 0xFF;
        int var13 = var8 >> 16 & 0xFF;
        int var14 = var8 >> 8 & 0xFF;
        int var15 = var8 & 0xFF;
        int var16 = var9 >> 24 & 0xFF;
        int var17 = var9 >> 16 & 0xFF;
        int var18 = var9 >> 8 & 0xFF;
        int var19 = var9 & 0xFF;
        Matrix4f var20 = var1.method_23761();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableCull();
        if (!var10) {
            RenderSystem.disableDepthTest();
        } else {
            RenderSystem.enableDepthTest();
            RenderSystem.depthFunc(515);
        }

        GL11.glEnable(32823);
        GL11.glPolygonOffset(-1.0F, -1.0F);
        RenderSystem.depthMask(false);
        RenderSystem.setShader(class_10142.field_53876);
        class_287 var21 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);
        var21.method_22918(var20, var2, var3, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var3, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var3, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var3, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var6, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var6, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var6, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var6, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var3, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var6, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var6, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var3, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var3, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var3, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var6, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var6, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var3, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var3, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var6, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var2, var6, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var3, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var6, var4).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var6, var7).method_1336(var17, var18, var19, var16);
        var21.method_22918(var20, var5, var3, var7).method_1336(var17, var18, var19, var16);
        class_286.method_43433(var21.method_60800());
        RenderSystem.depthMask(true);
        if (var11 > 0.0F) {
            GL11.glPolygonOffset(-2.0F, -2.0F);
            GL11.glEnable(2848);
            GL11.glHint(3154, 4354);
            RenderSystem.setShader(class_10142.field_53864);
            RenderSystem.lineWidth(var11);
            class_287 var22 = class_289.method_1348().method_60827(class_5596.field_27377, class_290.field_29337);
            this.id_0792(var22, var1, var2, var3, var4, var5, var3, var4, var13, var14, var15, var12);
            this.id_0792(var22, var1, var5, var3, var4, var5, var3, var7, var13, var14, var15, var12);
            this.id_0792(var22, var1, var5, var3, var7, var2, var3, var7, var13, var14, var15, var12);
            this.id_0792(var22, var1, var2, var3, var7, var2, var3, var4, var13, var14, var15, var12);
            this.id_0792(var22, var1, var2, var6, var4, var5, var6, var4, var13, var14, var15, var12);
            this.id_0792(var22, var1, var5, var6, var4, var5, var6, var7, var13, var14, var15, var12);
            this.id_0792(var22, var1, var5, var6, var7, var2, var6, var7, var13, var14, var15, var12);
            this.id_0792(var22, var1, var2, var6, var7, var2, var6, var4, var13, var14, var15, var12);
            this.id_0792(var22, var1, var2, var3, var4, var2, var6, var4, var13, var14, var15, var12);
            this.id_0792(var22, var1, var5, var3, var4, var5, var6, var4, var13, var14, var15, var12);
            this.id_0792(var22, var1, var5, var3, var7, var5, var6, var7, var13, var14, var15, var12);
            this.id_0792(var22, var1, var2, var3, var7, var2, var6, var7, var13, var14, var15, var12);
            class_286.method_43433(var22.method_60800());
            RenderSystem.lineWidth(1.0F);
            GL11.glDisable(2848);
            GL11.glDisable(32823);
            GL11.glPolygonOffset(0.0F, 0.0F);
        }

        if (var10) {
            RenderSystem.depthFunc(515);
        } else {
            RenderSystem.enableDepthTest();
        }

        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private void id_0753(class_4587 var1, class_591 var2, Cls_488 var3) {
        boolean var4 = !var3.id_0760();
        int var5 = var3.id_0761();
        Cls_349 var6 = var3.id_0793();
        RenderSystem.enableCull();
        GL11.glEnable(2960);
        GL11.glClear(1024);
        GL11.glStencilMask(255);
        GL11.glStencilFunc(514, 0, 255);
        GL11.glStencilOp(7680, 7680, 7681);

        for (int var7 = 0; var7 < var5; var7++) {
            float var8 = var7 * 0.008F;
            int var9 = Math.max(4, Math.round(var3.id_0763() / (1.0F + var7 * 0.85F)));
            int var10 = new Cls_349(var6.id_0349(), var6.id_0325(), var6.id_0352(), var9).Cls_623();
            this.id_0788(var1, var2.field_3398, var10, var4, var8);
            this.id_0788(var1, var2.field_3391, var10, var4, var8);
            this.id_0788(var1, var2.field_3401, var10, var4, var8);
            this.id_0788(var1, var2.field_27433, var10, var4, var8);
            this.id_0788(var1, var2.field_3392, var10, var4, var8);
            this.id_0788(var1, var2.field_3397, var10, var4, var8);
        }

        GL11.glDisable(2960);
    }

    private void id_0783(class_5944 var1, Cls_349 var2, Cls_488 var3) {
        if (var1 != null) {
            if (var1.method_34582(id_0794("\uf753\ueb5fŁ혪\uf1b8怽蛏劋糿", -908818349, id_0795(-2065022975) ^ 1733085722, -875896961)) != null) {
                id_0796(var1, "TintColor")
                    .method_1249(
                        var2.id_0349() / 255.0F,
                        var2.id_0325() / 255.0F,
                        var2.id_0352() / 255.0F
                    );
            }

            if (var1.method_34582(id_0797("ㄒ⒞䜀ၫ㱩ꙧ삐鳀늢鼚讜凱", id_0750(306019914, 4), 1335966627, -875896961))
                != null) {
                id_0769(var1.method_34582("TintStrength"), var3.id_0798());
            }

            if (id_0785(var1, id_0737("셭镡뜏ꁄ찊ᖌれ⳹䊪\u0fe6id_0799", 2079762515, id_0800(1744825295) ^ -1398710905, -875896961)) != null) {
                id_0801(var1, "TintOpacity").method_1251(id_0331(var3));
            }

            if (var3.id_0756()) {
                if (id_0758(var1, "Time") != null) {
                    id_0802(var1, id_0786("㣅ⲩ㻄ួ", id_0803(-341657859) ^ -1246660628, 2040168179, -875896961))
                        .method_1251((float)(System.nanoTime() / 1.0E9) * var3.id_0804());
                }

                if (id_0805(var1, "Distortion") != null) {
                    var1.method_34582("Distortion").method_1251(var3.id_0806());
                }
            }

            if (var3.id_0748()) {
                if (var1.method_34582(id_0770("⥷㴛ຖ䠯", id_0807(-1790199926) ^ 897629126, id_0808(1971839120) ^ -1610561651, -875896961))
                    != null) {
                    var1.method_34582("Time").method_1251((float)(System.nanoTime() / 1.0E9));
                }

                if (var1.method_34582(
                        id_0809("梹紦佖蠀摔\uee57\ud8d5ҽ", id_0810(-463995754) ^ -1490875478, 257130274, -875896961)
                    )
                    != null) {
                    id_0811(id_0010(var1, "BlurSize"), var3.id_0812());
                }

                if (id_0813(var1, "Refraction") != null) {
                    id_0814(var1, "Refraction").method_1251(var3.id_0815());
                }

                if (var1.method_34582("Brightness") != null) {
                    var1.method_34582("Brightness").method_1251(var3.id_0816());
                }

                if (var1.method_34582("EnableChromatic") != null) {
                    var1.method_34582("EnableChromatic").method_35649(var3.id_0817() ? 1 : 0);
                }
            }

            if (var3.id_0747()) {
                Cls_349 var4 = var3.id_0818();
                if (var1.method_34582("SmokeColor") != null) {
                    var1.method_34582("SmokeColor")
                        .method_1249(
                            var4.id_0349() / 255.0F,
                            var4.id_0325() / 255.0F,
                            var4.id_0352() / 255.0F
                        );
                }

                if (var1.method_34582("SmokeIntensity") != null) {
                    var1.method_34582("SmokeIntensity").method_1251(var3.id_0178());
                }

                if (var1.method_34582("Time") != null) {
                    var1.method_34582("Time")
                        .method_1251((float)(System.nanoTime() / 1.0E9) * var3.id_0819());
                }
            }
        }
    }

    private float id_0740(float var1, float var2) {
        float var3 = 0.0F;

        if (Cls_834.id_0021()) {
            var3 = class_3532.method_15363(
                0.5F
                    + var1 * 0.36F
                    + var2 * 0.18F,
                0.0F,
                1.0F
            );
            return var3;
        }

        Cls_834.id_0022();
        throw null;
    }

    private boolean id_0784(class_287 var1, Matrix4f var2, Cls_401 var3, Cls_401 var4, Cls_401 var5, Cls_401 var6, int var7) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (var3.valid() && var4.valid() && var5.valid() && var6.valid()) {
            int var8 = class_3532.method_15340(var7, 0, 255) << (24) | 16777215;
            var1.method_22918(var2, var3.x(), var3.y(), var3.z()).method_22913(var5.u(), var5.v()).method_39415(var8);
            var1.method_22918(var2, var4.x(), var4.y(), var4.z()).method_22913(var6.u(), var6.v()).method_39415(var8);
            var1.method_22918(var2, var5.x(), var5.y(), var5.z()).method_22913(var3.u(), var3.v()).method_39415(var8);
            var1.method_22918(var2, var6.x(), var6.y(), var6.z()).method_22913(var4.u(), var4.v()).method_39415(var8);
            return true;
        } else {
            return false;
        }
    }

    private float id_0741(float var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return class_3532.method_15363(
            0.55F - var1 * 0.22F, 0.0F, 1.0F
        );
    }

    private void id_0792(
        class_287 var1, class_4665 var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10, int var11, int var12
    ) {
        float var13 = var6 - var3;
        float var14 = var7 - var4;
        float var15 = var8 - var5;
        float var16 = (float)Math.sqrt(var13 * var13 + var14 * var14 + var15 * var15);
        if (var16 != 0.0F) {
            Vector3f var17 = var2.method_56820(var13 / var16, var14 / var16, var15 / var16, new Vector3f());
            Matrix4f var18 = var2.method_23761();
            var1.method_22918(var18, var3, var4, var5).method_1336(var9, var10, var11, var12).method_22914(var17.x, var17.y, var17.z);
            var1.method_22918(var18, var6, var7, var8).method_1336(var9, var10, var11, var12).method_22914(var17.x, var17.y, var17.z);
        }
    }

    private static void id_0811(class_284 var0, float var1) {
        var0.method_1251(var1);
    }

    private static String id_0809(String var0, int var1, int var2, int var3) {
        return id_0737(var0, var1, var2, var3);
    }

    private static class_284 id_0814(class_5944 var0, String var1) {
        return var0.method_34582(var1);
    }

    private static Object id_0789(Field var0, Object var1) {
        try {
            return var0.get(var1);
        } catch (IllegalAccessException varEx) {
            throw new RuntimeException(varEx);
        }
    }

    private static int id_0795(int var0) {
        return Integer.reverse(var0);
    }

    private static class_284 id_0801(class_5944 var0, String var1) {
        return var0.method_34582(var1);
    }

    private static int id_0808(int var0) {
        return Integer.reverse(var0);
    }

    private static int id_0803(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_0794(String var0, int var1, int var2, int var3) {
        return id_0737(var0, var1, var2, var3);
    }

    private static class_284 id_0805(class_5944 var0, String var1) {
        return var0.method_34582(var1);
    }

    private static int id_0810(int var0) {
        return Integer.reverse(var0);
    }

    private static List id_0778() {
        return List.of();
    }

    private static class_284 id_0813(class_5944 var0, String var1) {
        return var0.method_34582(var1);
    }

    private static int id_0800(int var0) {
        return Integer.reverse(var0);
    }

    private static class_284 id_0802(class_5944 var0, String var1) {
        return var0.method_34582(var1);
    }

    private static String id_0797(String var0, int var1, int var2, int var3) {
        return id_0737(var0, var1, var2, var3);
    }

    private static List id_0777() {
        return List.of();
    }

    private static int id_0807(int var0) {
        return Integer.reverse(var0);
    }

    private static List id_0776(Collection var0) {
        return List.copyOf(var0);
    }

    private static List id_0790() {
        return List.of();
    }

    private static class_284 id_0796(class_5944 var0, String var1) {
        return var0.method_34582(var1);
    }
}
