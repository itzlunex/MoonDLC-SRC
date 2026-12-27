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

public final class Cls_805 {
    private static class_10156 id_11399 = new Cls_733(us.movy.moondlc.Moondlc.id("chams/mirror"), class_290.field_1575).id_10025;
    private static class_10156 id_9765 = new Cls_733(us.movy.moondlc.Moondlc.id("chams/liquid"), class_290.field_1575).id_10025;
    private static class_10156 id_11400 = new Cls_733(us.movy.moondlc.Moondlc.id("chams/glass"), class_290.field_1575).id_10025;
    private static class_10156 id_6457 = new Cls_733(us.movy.moondlc.Moondlc.id("chams/smoke"), class_290.field_1575).id_10025;
    private static Map id_8473 = new java.util.concurrent.ConcurrentHashMap<>();
    private static Map id_11401 = new java.util.concurrent.ConcurrentHashMap<>();
    private static Field id_11361;
    private static Field id_0519;
    public class_6367 id_11402;
    public long id_8873 = -9223372036854775808L;
    private static final int id_11403 = -1028137353;
    private static final int id_0951 = 260209363;

    public Cls_805() {
    }

    private static int id_10354(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static class_284 id_2821(class_5944 var0, String var1) {
        return var0.method_34582(var1);
    }

    private static class_284 id_7324(class_5944 var0, String var1) {
        return var0.method_34582(var1);
    }

    public void id_8792(class_4665 var1, float var2, float var3, float var4, float var5, float var6, float var7, boolean var8, int var9, Cls_349 var10, Cls_833 var11) {
        if (this.id_11402 != null && var9 > 0) {
            class_310 var12 = class_310.method_1551();
            if (var12.method_1561().field_4686 != null) {
                class_243 var13 = var12.method_1561().field_4686.method_19326();
                Cls_243 var14 = this.Cls_081(var1, var2, var3, var4, var13);
                Cls_243 var15 = this.Cls_081(var1, var2, var3, var7, var13);
                Cls_243 var16 = this.Cls_081(var1, var2, var6, var4, var13);
                Cls_243 var17 = this.Cls_081(var1, var2, var6, var7, var13);
                Cls_243 var18 = this.Cls_081(var1, var5, var3, var4, var13);
                Cls_243 var19 = this.Cls_081(var1, var5, var3, var7, var13);
                Cls_243 var20 = this.Cls_081(var1, var5, var6, var4, var13);
                Cls_243 var21 = this.Cls_081(var1, var5, var6, var7, var13);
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
                RenderSystem.setShaderTexture(0, this.id_11402.method_30277());
                class_5944 var22 = RenderSystem.setShader(this.id_10305(var11));
                this.id_11404(var22, var10, var11);
                class_287 var23 = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
                Matrix4f var24 = var1.method_23761();
                boolean var25 = false;
                var25 |= this.id_0466(var23, var24, var14, var18, var19, var15, var9);
                var25 |= this.id_0466(var23, var24, var16, var17, var21, var20, var9);
                var25 |= this.id_0466(var23, var24, var14, var16, var20, var18, var9);
                var25 |= this.id_0466(var23, var24, var15, var19, var21, var17, var9);
                var25 |= this.id_0466(var23, var24, var14, var15, var17, var16, var9);
                var25 |= this.id_0466(var23, var24, var18, var20, var21, var19, var9);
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

    private static String Cls_078(String var0, int var1, int var2, int var3) {
        return Cls_268(var0, var1, var2, var3);
    }

    private static String id_0864(String var0, int var1, int var2, int var3) {
        return Cls_268(var0, var1, var2, var3);
    }

    private static String id_4808(String var0, int var1, int var2, int var3) {
        return Cls_268(var0, var1, var2, var3);
    }

    public Cls_243 Cls_081(class_4665 var1, float var2, float var3, float var4, class_243 var5) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        Vector3f var6 = var1.method_23761().transformPosition(var2, var3, var4, new Vector3f());
        double var7 = var6.x + var5.field_1352;
        double var9 = var6.y + var5.field_1351;
        double var11 = var6.z + var5.field_1350;
        Vector2f var13 = Cls_047.id_0701(var7, var9, var11);
        return !this.id_8003(var13)
            ? new Cls_243(var2, var3, var4, this.id_11405(var2, var4), this.id_11406(var3), true)
            : new Cls_243(var2, var3, var4, this.id_3765(var13), this.Cls_793(var13), true);
    }

    public void id_8118(class_4587 var1, class_630 var2, int var3, int var4, boolean var5, float var6, float var7) {
        if (var2 != null && !var2.field_38456 && var2.field_3665) {
            var1.method_22903();
            var2.method_22703(var1);
            class_4665 var8 = var1.method_23760();

            for (class_628 var10 : this.id_11407(var2)) {
                float var11 = var10.field_3645 / 16.0F - var7;
                float var12 = var10.field_3644 / 16.0F - var7;
                float var13 = var10.field_3643 / 16.0F - var7;
                float var14 = var10.field_3648 / 16.0F + var7;
                float var15 = var10.field_3647 / 16.0F + var7;
                float var16 = var10.field_3646 / 16.0F + var7;
                this.id_8648(var8, var11, var12, var13, var14, var15, var16, var3, var4, var5, var6);
            }

            for (class_630 var18 : this.Cls_556(var2)) {
                this.id_8118(var1, var18, var3, var4, var5, var6, var7);
            }

            var1.method_22909();
        }
    }

    public class_10156 id_10305(Cls_833 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (var1.id_11408()) {
            return id_9765;
        } else if (var1.id_11409()) {
            return id_11400;
        } else {
            return var1.id_10273() ? id_6457 : id_11399;
        }
    }

    private static float id_7436(Cls_349 var0) {
        return var0.id_0352();
    }

    private static String id_0548(String var0, int var1, int var2, int var3) {
        return Cls_268(var0, var1, var2, var3);
    }

    private static class_284 id_0536(class_5944 var0, String var1) {
        return var0.method_34582(var1);
    }

    private static int id_7992(int var0) {
        return Integer.reverse(var0);
    }

    public boolean id_8003(Vector2f var1) {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return var1.x != 3.4028235E38F
                && var1.y != 3.4028235E38F
                && !Float.isNaN(var1.x)
                && !Float.isNaN(var1.y);
        }
    }

    private static void id_10069(class_284 var0, int var1) {
        var0.method_35649(var1);
    }

    public void id_8741(class_4587 var1, class_591 var2, Cls_833 var3) {
        if (var3.id_7934()) {
            this.id_11410(var1, var2, var3);
        } else if (var3.id_11411()) {
            this.id_11412(var1, var2, var3);
        } else {
            if (var3.id_11413() || var3.id_11408() || var3.id_11409() || var3.id_10273()) {
                this.id_11414(var1, var2, var3);
            }
        }
    }

    public void id_10106() {
        if (this.id_11402 != null) {
            this.id_11402.method_1238();
            this.id_11402 = null;
        }

        this.id_8873 = -9223372036854775808L;
    }

    public boolean id_11272() {
        class_310 var1 = class_310.method_1551();
        class_276 var2 = var1.method_1522();
        if (var2 == null) {
            return false;
        }

        long var3 = this.id_11415(var1);
        if (this.id_11402 != null && this.id_8873 == var3) {
            return true;
        }

        this.Cls_043(var2.field_1482, var2.field_1481);
        this.id_11402.method_1235(false);
        GL30.glBindFramebuffer(36008, var2.field_1476);
        GL30.glBlitFramebuffer(
            0, 0, var2.field_1482, var2.field_1481, 0, 0, this.id_11402.field_1482, this.id_11402.field_1481, 16384, 9729
        );
        var2.method_1235(false);
        this.id_8873 = var3;
        return true;
    }

    public float id_3765(Vector2f var1) {
        float var2 = 0.0F;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        var2 = Math.max(1.0F, class_310.method_1551().method_22683().method_4486());
        return class_3532.method_15363(var1.x / var2, 0.0F, 1.0F);
    }

    public boolean id_0466(class_287 var1, Matrix4f var2, Cls_243 var3, Cls_243 var4, Cls_243 var5, Cls_243 var6, int var7) {
        int var8 = 0;
        boolean var9 = false;

        block1: {
            if (var3.valid()) {
                if (var4.valid()) {
                    if (var5.valid()) {
                        if (var6.valid()) {
                            var8 = class_3532.method_15340(var7, 0, 255) << (24)
                                | 16777215;
                            var1.method_22918(var2, var3.x(), var3.y(), var3.z()).method_22913(var5.u(), var5.v()).method_39415(var8);
                            var1.method_22918(var2, var4.x(), var4.y(), var4.z()).method_22913(var6.u(), var6.v()).method_39415(var8);
                            var1.method_22918(var2, var5.x(), var5.y(), var5.z()).method_22913(var3.u(), var3.v()).method_39415(var8);
                            var1.method_22918(var2, var6.x(), var6.y(), var6.z()).method_22913(var4.u(), var4.v()).method_39415(var8);
                            var9 = true;
                            break block1;
                        }
                    }
                }
            }

            var9 = false;
        }

        return var9;
    }

    public void id_2208(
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

    public float Cls_793(Vector2f var1) {
        float var2 = 0.0F;
        float var3 = 0.0F;

        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        var2 = Math.max(1.0F, class_310.method_1551().method_22683().method_4502());
        var3 = class_3532.method_15363(1.0F - var1.y / var2, 0.0F, 1.0F);
        return var3;
    }

    private static String[] id_9292(String var0) {
        return var0.split("\u0002\u0016", -1);
    }

    private static int id_5489(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    public void id_11416(class_4587 var1, class_630 var2, int var3, boolean var4, float var5) {
        if (var2 != null && !var2.field_38456 && var2.field_3665) {
            var1.method_22903();
            var2.method_22703(var1);
            class_4665 var6 = var1.method_23760();

            for (class_628 var8 : this.id_11407(var2)) {
                float var9 = var8.field_3645 / 16.0F - var5;
                float var10 = var8.field_3644 / 16.0F - var5;
                float var11 = var8.field_3643 / 16.0F - var5;
                float var12 = var8.field_3648 / 16.0F + var5;
                float var13 = var8.field_3647 / 16.0F + var5;
                float var14 = var8.field_3646 / 16.0F + var5;
                this.id_11417(var6, var9, var10, var11, var12, var13, var14, var3, var4);
            }

            for (class_630 var16 : this.Cls_556(var2)) {
                this.id_11416(var1, var16, var3, var4, var5);
            }

            var1.method_22909();
        }
    }

    public void id_11419(class_4587 var1, class_630 var2, boolean var3, float var4, int var5, Cls_349 var6, Cls_833 var7) {
        if (var2 != null && !var2.field_38456 && var2.field_3665) {
            var1.method_22903();
            var2.method_22703(var1);
            class_4665 var8 = var1.method_23760();

            for (class_628 var10 : this.id_11407(var2)) {
                float var11 = var10.field_3645 / 16.0F - var4;
                float var12 = var10.field_3644 / 16.0F - var4;
                float var13 = var10.field_3643 / 16.0F - var4;
                float var14 = var10.field_3648 / 16.0F + var4;
                float var15 = var10.field_3647 / 16.0F + var4;
                float var16 = var10.field_3646 / 16.0F + var4;
                this.id_8792(var8, var11, var12, var13, var14, var15, var16, var3, var5, var6, var7);
            }

            for (class_630 var18 : this.Cls_556(var2)) {
                this.id_11419(var1, var18, var3, var4, var5, var6, var7);
            }

            var1.method_22909();
        }
    }

    public void id_8648(class_4665 var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, boolean var10, float var11) {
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
            this.id_2208(var22, var1, var2, var3, var4, var5, var3, var4, var13, var14, var15, var12);
            this.id_2208(var22, var1, var5, var3, var4, var5, var3, var7, var13, var14, var15, var12);
            this.id_2208(var22, var1, var5, var3, var7, var2, var3, var7, var13, var14, var15, var12);
            this.id_2208(var22, var1, var2, var3, var7, var2, var3, var4, var13, var14, var15, var12);
            this.id_2208(var22, var1, var2, var6, var4, var5, var6, var4, var13, var14, var15, var12);
            this.id_2208(var22, var1, var5, var6, var4, var5, var6, var7, var13, var14, var15, var12);
            this.id_2208(var22, var1, var5, var6, var7, var2, var6, var7, var13, var14, var15, var12);
            this.id_2208(var22, var1, var2, var6, var7, var2, var6, var4, var13, var14, var15, var12);
            this.id_2208(var22, var1, var2, var3, var4, var2, var6, var4, var13, var14, var15, var12);
            this.id_2208(var22, var1, var5, var3, var4, var5, var6, var4, var13, var14, var15, var12);
            this.id_2208(var22, var1, var5, var3, var7, var5, var6, var7, var13, var14, var15, var12);
            this.id_2208(var22, var1, var2, var3, var7, var2, var6, var7, var13, var14, var15, var12);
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

    public void id_11414(class_4587 var1, class_591 var2, Cls_833 var3) {
        if (!this.id_11272()) {
            this.id_11412(var1, var2, var3);
        } else {
            boolean var4 = !var3.id_11420();
            int var5 = var3.id_0368();
            Cls_349 var6 = var3.id_11421();
            RenderSystem.enableCull();
            GL11.glEnable(2960);
            GL11.glClear(1024);
            GL11.glStencilMask(255);
            GL11.glStencilFunc(514, 0, 255);
            GL11.glStencilOp(7680, 7680, 7681);

            for (int var7 = 0; var7 < var5; var7++) {
                float var8 = var7 * 0.011F;
                int var9 = Math.max(18, Math.round(var3.id_11422() / (1.0F + var7 * 0.95F)));
                this.id_11419(var1, var2.field_3398, var4, var8, var9, var6, var3);
                this.id_11419(var1, var2.field_3391, var4, var8, var9, var6, var3);
                this.id_11419(var1, var2.field_3401, var4, var8, var9, var6, var3);
                this.id_11419(var1, var2.field_27433, var4, var8, var9, var6, var3);
                this.id_11419(var1, var2.field_3392, var4, var8, var9, var6, var3);
                this.id_11419(var1, var2.field_3397, var4, var8, var9, var6, var3);
            }

            GL11.glDisable(2960);
        }
    }

    public List<class_628> id_11407(class_630 var1) {
        List var2 = (List)id_8473.get(var1);
        if (var2 != null) {
            return var2;
        }

        if (id_11361 == null) {
            return List.of();
        }

        try {
            List var3 = (List)id_11361.get(var1);
            var2 = var3 != null && !var3.isEmpty() ? List.copyOf(var3) : List.of();
            id_8473.put(var1, var2);
            return var2;
        } catch (Exception var6) {
            return List.of();
        }
    }

    public void id_11417(class_4665 var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, boolean var9) {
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

    public List<class_630> Cls_556(class_630 var1) {
        List var2 = (List)id_11401.get(var1);
        if (var2 != null) {
            return var2;
        }

        if (id_0519 == null) {
            return List.of();
        }

        try {
            Map var3 = (Map)id_11424(id_0519, var1);
            if (var3 != null && !var3.isEmpty()) {
                ArrayList var4 = new ArrayList(var3.size());

                for (Object var6 : var3.values()) {
                    if (var6 instanceof class_630 var7) {
                        var4.add(var7);
                    }
                }

                var2 = var4.isEmpty() ? List.of() : id_11425(var4);
            } else {
                var2 = List.of();
            }

            id_11401.put(var1, var2);
            return var2;
        } catch (Exception var10) {
            return List.of();
        }
    }

    public void id_11410(class_4587 var1, class_591 var2, Cls_833 var3) {
        boolean var4 = !var3.id_11420();
        int var5 = var3.id_0368();
        Cls_349 var6 = var3.Cls_251();
        RenderSystem.enableCull();
        GL11.glEnable(2960);
        GL11.glClear(1024);
        GL11.glStencilMask(255);
        GL11.glStencilFunc(514, 0, 255);
        GL11.glStencilOp(7680, 7680, 7681);

        for (int var7 = 0; var7 < var5; var7++) {
            float var8 = var7 * 0.008F;
            int var9 = Math.max(4, Math.round(var3.id_11422() / (1.0F + var7 * 0.85F)));
            int var10 = new Cls_349(var6.id_0349(), var6.id_0325(), var6.id_0352(), var9).Cls_623();
            this.id_11416(var1, var2.field_3398, var10, var4, var8);
            this.id_11416(var1, var2.field_3391, var10, var4, var8);
            this.id_11416(var1, var2.field_3401, var10, var4, var8);
            this.id_11416(var1, var2.field_27433, var10, var4, var8);
            this.id_11416(var1, var2.field_3392, var10, var4, var8);
            this.id_11416(var1, var2.field_3397, var10, var4, var8);
        }

        GL11.glDisable(2960);
    }

    public void id_11412(class_4587 var1, class_591 var2, Cls_833 var3) {
        boolean var4 = !var3.id_11420();
        Cls_349 var5 = var3.id_11421();
        int var6 = var3.id_0368();
        RenderSystem.enableCull();
        GL11.glEnable(2960);
        GL11.glClear(1024);
        GL11.glStencilMask(255);
        GL11.glStencilFunc(514, 0, 255);
        GL11.glStencilOp(7680, 7680, 7681);

        for (int var7 = 0; var7 < var6; var7++) {
            float var8 = var7 * 0.012F;
            int var9 = Math.max(8, Math.round(var3.id_11422() / (1.0F + var7 * 1.5F)));
            int var10 = Math.max(4, Math.round(var3.id_11426() / (1.0F + var7 * 1.5F)));
            int var11 = new Cls_349(var5.id_0349(), var5.id_0325(), var5.id_0352(), var9).Cls_623();
            int var12 = new Cls_349(var5.id_0349(), var5.id_0325(), var5.id_0352(), var10).Cls_623();
            this.id_8118(var1, var2.field_3398, var11, var12, var4, var3.id_11427(), var8);
            this.id_8118(var1, var2.field_3391, var11, var12, var4, var3.id_11427(), var8);
            this.id_8118(var1, var2.field_3401, var11, var12, var4, var3.id_11427(), var8);
            this.id_8118(var1, var2.field_27433, var11, var12, var4, var3.id_11427(), var8);
            this.id_8118(var1, var2.field_3392, var11, var12, var4, var3.id_11427(), var8);
            this.id_8118(var1, var2.field_3397, var11, var12, var4, var3.id_11427(), var8);
        }

        GL11.glDisable(2960);
    }

    public void id_11404(class_5944 var1, Cls_349 var2, Cls_833 var3) {
        if (!Cls_834.id_0021()) {
            id_2997();
            throw null;
        }

        if (var1 != null) {
            if (var1.method_34582("TintColor") != null) {
                id_7324(var1, "TintColor")
                    .method_1249(
                        Cls_301(var2) / 255.0F,
                        var2.id_0325() / 255.0F,
                        var2.id_0352() / 255.0F
                    );
            }

            if (var1.method_34582("TintStrength") != null) {
                id_0536(var1, id_0864("ኛໍ椗䖪ꇠ鱼", -1780644637, id_10354(-1923106407, 23), -1820322307).concat("rength"))
                    .method_1251(var3.id_11428());
            }

            if (id_11429(
                    var1,
                    Cls_078(
                        "\ue983\uf5d5鈏뺲嫤杠Δ‹챖\ue890\uf530",
                        id_0185(1018211768, 22),
                        -2048188643,
                        -1820322307
                    )
                )
                != null) {
                var1.method_34582("TintOpacity").method_1251(var3.id_11430());
            }

            if (var3.id_11408()) {
                if (var1.method_34582(
                        Cls_268("岆䃐✉\u0ba6", id_11431(1913382855, 4), 334446625, -1820322307)
                    )
                    != null) {
                    id_11432(var1, Cls_268("釿趩\uea70웟", -942493269, 1229899319, id_11396(1879228338, 27)))
                        .method_1251((float)(System.nanoTime() / 1.0E9) * var3.id_11433());
                }

                if (Cls_040(var1, "Distortion") != null) {
                    id_11434(var1.method_34582("Distortion"), var3.id_9088());
                }
            }

            if (var3.id_11409()) {
                if (var1.method_34582("Time") != null) {
                    id_8653(
                        var1.method_34582(
                            Cls_268("헳즥깼苓", id_11435(-1298117436) ^ 195549672, 1884135413, -1820322307)
                        ),
                        (float)(System.nanoTime() / 1.0E9)
                    );
                }

                if (var1.method_34582("BlurSize") != null) {
                    var1.method_34582("BlurSize").method_1251(id_11436(var3));
                }

                if (var1.method_34582(
                        id_4808(
                            "\u1af3id_11437慱䷂ꦼ鐅\uf0f7퍅㼦᯼",
                            -34716651,
                            id_5489(-1613719452, 28),
                            -1820322307
                        )
                    )
                    != null) {
                    var1.method_34582("Refraction").method_1251(var3.Cls_211());
                }

                if (var1.method_34582("Brightness") != null) {
                    var1.method_34582(
                            Cls_268("id_11438᪭絫凂떠蠇\uecf8콜⌮ߴ", 1583925007, -1234200074, id_11439(-1550106924) ^ -1191392200)
                        )
                        .method_1251(var3.id_11440());
                }

                if (var1.method_34582("EnableChromatic") != null) {
                    id_10069(id_2821(var1, "EnableChromatic"), id_11441(var3) ? 1 : 0);
                }
            }

            if (var3.id_10273()) {
                Cls_349 var4 = var3.id_9600();
                if (var1.method_34582("SmokeColor") != null) {
                    var1.method_34582("SmokeColor")
                        .method_1249(
                            var4.id_0349() / 255.0F,
                            var4.id_0325() / 255.0F,
                            id_7436(var4) / 255.0F
                        );
                }

                if (var1.method_34582(
                        Cls_268("㹧∲䗭楎购낺푸", id_7992(631545353) ^ -1686477449, -284189040, -1820322307).concat("tensity")
                    )
                    != null) {
                    var1.method_34582("SmokeIntensity").method_1251(var3.id_11442());
                }

                if (var1.method_34582("Time") != null) {
                    var1.method_34582("Time")
                        .method_1251((float)(System.nanoTime() / 1.0E9) * var3.id_11443());
                }
            }
        }
    }

    public float id_11405(float var1, float var2) {
        return class_3532.method_15363(
            0.5F
                + var1 * 0.36F
                + var2 * 0.18F,
            0.0F,
            1.0F
        );
    }

    public void Cls_043(int var1, int var2) {
        block1: {
            if (this.id_11402 == null) {
                this.id_11402 = new class_6367(var1, var2, false);
            } else {
                if (this.id_11402.field_1482 == var1) {
                    if (this.id_11402.field_1481 == var2) {
                        break block1;
                    }
                }

                this.id_11402.method_1234(var1, var2);
            }
        }
    }

    public float id_11406(float var1) {
        return class_3532.method_15363(
            0.55F
                - var1 * 0.22F,
            0.0F,
            1.0F
        );
    }

    public long id_11415(class_310 var1) {
        long var2 = var1.field_1687 != null ? var1.field_1687.method_8510() : 0L;
        int var4 = Math.round(var1.method_61966().method_60637(false) * 10000.0F);
        return var2 << (16) ^ var4 & (65535L);
    }

    private static int id_11396(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static List id_11425(Collection var0) {
        return List.copyOf(var0);
    }

    private static class_284 Cls_040(class_5944 var0, String var1) {
        return var0.method_34582(var1);
    }

    private static int id_0185(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static String id_11444(String var0, int var1, int var2, int var3) {
        return Cls_268(var0, var1, var2, var3);
    }

    private static int id_11435(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_11445(String var0, int var1, int var2, int var3) {
        return Cls_268(var0, var1, var2, var3);
    }

    private static String id_11446(String var0, int var1, int var2, int var3) {
        return Cls_268(var0, var1, var2, var3);
    }

    private static float Cls_301(Cls_349 var0) {
        return var0.id_0349();
    }

    private static int id_11431(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static class_284 id_11432(class_5944 var0, String var1) {
        return var0.method_34582(var1);
    }

    private static String Cls_268(String var0, int var1, int var2, int var3) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1076821200 ^ var2 - var5) + id_0951, 8) ^ id_11403 + var5 * -457776219);
        }

        return new String(var4);
    }

    private static Object id_11424(Field var0, Object var1) {
        try {
            return var0.get(var1);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    private static void id_2997() {
        Cls_834.id_0022();
    }

    private static void id_11434(class_284 var0, float var1) {
        var0.method_1251(var1);
    }

    private static void id_8653(class_284 var0, float var1) {
        var0.method_1251(var1);
    }

    private static float id_11436(Cls_833 var0) {
        return var0.id_11447();
    }

    private static class_284 id_11429(class_5944 var0, String var1) {
        return var0.method_34582(var1);
    }

    private static String[] ywsq8y3v(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String id_11448(String var0, int var1, int var2, int var3) {
        return Cls_268(var0, var1, var2, var3);
    }

    private static boolean id_11441(Cls_833 var0) {
        return var0.id_11449();
    }

    private static int id_11439(int var0) {
        return Integer.reverse(var0);
    }
}
