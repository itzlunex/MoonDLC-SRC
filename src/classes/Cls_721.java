package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_10444;
import net.minecraft.class_128;
import net.minecraft.class_129;
import net.minecraft.class_1309;
import net.minecraft.class_148;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_241;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_308;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import net.minecraft.class_742;
import net.minecraft.class_811;
import net.minecraft.class_4597.class_4598;
import us.movy.moondlc.Moondlc;
import us.movy.moondlc.mixin.accessors.DrawContextAccessor;

public class Cls_721 extends class_332 implements Cls_412 {
    private final class_332 id_9981;

    protected Cls_721(class_332 var1) {
        super(class_310.method_1551(), ((DrawContextAccessor)var1).getVertexConsumers());
        this.id_9981 = var1;
    }

    public static Cls_721 of(class_332 var0) {
        return new Cls_721(var0);
    }

    public class_4587 getContext() {
        return this.method_51448();
    }

    public void drawRoundedRect(float var1, float var2, float var3, float var4, Cls_691 var5, Cls_080 var6) {
        Cls_097.id_1974(this.method_51448(), var1, var2, var3, var4, var5, var6);
    }

    public void drawRoundedRect(float var1, float var2, float var3, float var4, Cls_691 var5, Cls_349 var6) {
        Cls_097.id_1970(this.method_51448(), var1, var2, var3, var4, var5, var6);
    }

    public void drawTexture(class_2960 var1, Cls_735 var2) {
        this.drawTexture(var1, var2, Cls_349.Cls_121);
    }

    public void drawTexture(class_2960 var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, Cls_349 var10) {
        Cls_097.Cls_161(this.method_51448(), var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
    }

    public void drawTexture(class_2960 var1, Cls_735 var2, Cls_349 var3) {
        Cls_097.id_1298(this.method_51448(), var1, var2.id_1363(), var2.AutoWebModule(), var2.id_1364(), var2.id_1365(), var3);
    }

    public void drawTexture(class_2960 var1, float var2, float var3, float var4, float var5) {
        Cls_097.id_1298(this.method_51448(), var1, var2, var3, var4, var5, Cls_349.Cls_121);
    }

    public void drawTexture(class_2960 var1, float var2, float var3, float var4, float var5, Cls_349 var6) {
        Cls_097.id_1298(this.method_51448(), var1, var2, var3, var4, var5, var6);
    }

    public void drawText(Cls_481 var1, class_2561 var2, float var3, float var4) {
        Cls_372.id_2480(var1.id_0250(), var2, var1.id_8276(), this.method_51448().method_23760().method_23761(), var3, var4, 0.0F);
    }

    public void drawText(Cls_481 var1, String var2, float var3, float var4, Cls_349 var5) {
        Cls_372.id_0860(var1.id_0250(), var2, var1.id_8276(), var5.Cls_623(), this.method_51448().method_23760().method_23761(), var3, var4, 0.0F);
    }

    public void popMatrix() {
        jmbwxl5m(v7cu6s9e1(this));
    }

    public void pushMatrix() {
        this.method_51448().method_22903();
    }

    public void drawSquircleTexture(class_2960 var1, float var2, float var3, float var4, float var5, float var6, Cls_691 var7, Cls_349 var8) {
        Cls_097.Cls_755(this.method_51448(), var1, var2, var3, var4, var5, var6, var7, var8);
    }

    public class_4597 getVertexConsumerProvider() {
        return ((DrawContextAccessor)this).getVertexConsumers();
    }

    private static String crashItemFoil(class_1799 var0) throws Exception {
        return String.valueOf(var0.method_7958());
    }

    private static String crashItemType(class_1799 var0) throws Exception {
        return String.valueOf(var0.method_7909());
    }

    private static String crashItemComponents(class_1799 var0) throws Exception {
        return String.valueOf(var0.method_57353());
    }

    public void drawSprite(Cls_225 var1, float var2, float var3, float var4, float var5, Cls_349 var6) {
        Cls_097.id_1985(this.method_51448(), var1, var2, var3, var4, var5, var6);
    }

    public void drawShadow(float var1, float var2, float var3, float var4, float var5, Cls_691 var6, Cls_349 var7) {
        Cls_097.id_0477(this.method_51448(), var1, var2, var3, var4, var5, var6, var7);
    }

    public void drawRect(float var1, float var2, float var3, float var4, Cls_349 var5) {
        Cls_097.id_1268(this.method_51448(), var1, var2, var3, var4, var5);
    }

    public void drawHead(class_1309 var1, float var2, float var3, float var4, Cls_691 var5, Cls_349 var6) {
        Cls_097.id_1964(this.method_51448(), var1, var2, var3, var4, var5, var6);
    }

    public void drawHead(class_742 var1, float var2, float var3, float var4, Cls_691 var5, Cls_349 var6) {
        Cls_097.id_1986(this.method_51448(), var1, var2, var3, var4, var5, var6);
    }

    public void drawLine(class_241 var1, class_241 var2, Cls_349 var3) {
        Cls_097.id_1976(this.method_51448(), var1, var2, var3);
    }

    private static void jmbwxl5m(class_4587 var0) {
        var0.method_22909();
    }

    public void drawItem(class_1792 var1, float var2, float var3, float var4) {
        this.drawItem(var1.method_7854(), var2, var3, var4);
    }

    public void drawItem(class_1799 var1, float var2, float var3, float var4) {
        this.method_51448().method_22903();
        this.method_51448().method_46416(var2, var3, 0.0F);
        this.method_51448().method_22905(var4, var4, var4);
        class_308.method_24210();
        this.method_51427(var1, 0, 0);
        class_308.method_24210();
        this.method_51448().method_22909();
    }

    public void drawBezier(class_241 var1, class_241 var2, class_241 var3, class_241 var4, Cls_349 var5, int var6) {
        Cls_097.id_1978(this.method_51448(), var1, var2, var3, var4, var5, var6);
    }

    private static class_4587 v7cu6s9e1(Cls_721 var0) {
        return var0.method_51448();
    }

    public class_332 getOriginalContext() {
        return this.id_9981;
    }

    public void drawClientRect(float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
        float var8 = Cls_645.id_9769();
        if (Cls_645.id_2369()) {
            this.drawBlurredRect(var1, var2, var3, var4, 45.0F, var7, Cls_691.all(var8), Cls_349.Cls_121.id_0249(255.0F * var5 * Cls_645.id_2370()));
        }

        if (Cls_645.id_2371()) {
            this.drawLiquidGlass(
                var1, var2, var3, var4, var7, Math.max(0.0F, Cls_645.id_9767() - Cls_645.id_9767() * 0.85F * var6), Cls_691.all(var8), Cls_349.Cls_121.id_0249(255.0F * var5 * Cls_645.id_2366())
            );
        }

        boolean var9 = Moondlc.getInstance().getThemeManager().id_2364() == Cls_410.id_0523;
        float var10 = Cls_645.id_9768() / 100.0F;
        float var11 = var9 ? 0.8F - (0.8F - var10) * Cls_645.id_2366() : 0.7F;
        this.drawSquircle(var1, var2, var3, var4, var7, Cls_691.all(var8), Cls_312.id_2365().id_0249(255.0F * var11 * var5));
    }

    public void drawBlurredRect(float var1, float var2, float var3, float var4, float var5, float var6, Cls_691 var7, Cls_349 var8) {
        Cls_097.id_1957(this.method_51448(), var1, var2, var3, var4, var5, var6, var7, var8);
    }

    public void drawBlurredRect(float var1, float var2, float var3, float var4, float var5, Cls_691 var6, Cls_349 var7) {
        Cls_097.id_1980(this.method_51448(), var1, var2, var3, var4, var5, var6, var7);
    }

    public void drawLiquidGlass(float var1, float var2, float var3, float var4, float var5, float var6, Cls_691 var7, Cls_349 var8) {
        var7 = new Cls_691(
            var7.topLeftRadius() * var5 / 2.0F,
            var7.topRightRadius() * var5 / 2.0F,
            var7.bottomLeftRadius() * var5 / 2.0F,
            var7.bottomRightRadius() * var5 / 2.0F
        );
        float var9 = Math.abs(var6 - 0.08F) < 1.0E-4F ? Cls_645.id_9767() : var6;
        Cls_097.id_1981(
            this.method_51448(),
            var1 - 5.0F * Cls_645.id_2370(),
            var2 - 5.0F * Cls_645.id_2370(),
            var3 + 10.0F * Cls_645.id_2370(),
            var4 + 10.0F * Cls_645.id_2370(),
            var7,
            var8,
            var8.id_0326() / 255.0F * Cls_645.id_2366(),
            (Cls_645.id_9765() + (var4 == 240.0F ? 2.0F : 1.0F)) * Cls_645.id_2366(),
            var8.id_0249(255.0F),
            1.0F,
            true,
            0.0F,
            var9 * Cls_645.id_2366(),
            var5,
            false
        );
    }

    public void drawLiquidGlass(float var1, float var2, float var3, float var4, float var5, Cls_691 var6, Cls_349 var7, boolean var8) {
        var6 = new Cls_691(
            var6.topLeftRadius() * var5 / 2.0F,
            var6.topRightRadius() * var5 / 2.0F,
            var6.bottomLeftRadius() * var5 / 2.0F,
            var6.bottomRightRadius() * var5 / 2.0F
        );
        Cls_097.id_1981(
            this.method_51448(),
            var1,
            var2,
            var3,
            var4,
            var6,
            var7,
            var7.id_0326() / 255.0F,
            Cls_645.id_9765() + (var4 == 240.0F ? 2.0F : 1.0F),
            var7.id_0249(255.0F),
            1.0F,
            true,
            0.0F,
            Cls_645.id_9767(),
            var5,
            var8
        );
    }

    public void drawRoundedTexture(class_2960 var1, float var2, float var3, float var4, float var5, Cls_691 var6, Cls_349 var7) {
        Cls_097.id_1969(this.method_51448(), var1, var2, var3, var4, var5, var6, var7);
    }

    public void drawRoundedTexture(class_2960 var1, float var2, float var3, float var4, float var5, Cls_691 var6) {
        Cls_097.id_1987(this.method_51448(), var1, var2, var3, var4, var5, var6);
    }

    public void drawRoundedBorder(float var1, float var2, float var3, float var4, float var5, Cls_691 var6, Cls_349 var7) {
        Cls_097.id_1973(this.method_51448(), var1, var2, var3, var4, var5, var6, var7);
    }

    private void drawBatchItem(class_1309 var1, class_1937 var2, class_1799 var3, int var4, int var5, int var6) {
        this.drawBatchItem(var1, var2, var3, var4, var5, var6, 0);
    }

    public void drawBatchItem(class_1799 var1, int var2, int var3) {
        this.drawBatchItem(mc.field_1724, mc.field_1687, var1, var2, var3, 0);
    }

    private void drawBatchItem(class_1309 var1, class_1937 var2, class_1799 var3, int var4, int var5, int var6, int var7) {
        class_4587 var8 = this.method_51448();
        class_10444 var9 = ((DrawContextAccessor)this.id_9981).getItemRenderState();
        class_4598 var10 = ((DrawContextAccessor)this.id_9981).getVertexConsumers();
        if (!var3.method_7960()) {
            mc.method_65386().method_65598(var9, var3, class_811.field_4317, false, var2, var1, var6);
            var8.method_22903();
            var8.method_46416(var4 + 8, var5 + 8, 150 + (var9.method_65607() ? var7 : 0));

            try {
                var8.method_22905(16.0F, -16.0F, 16.0F);
                boolean var11 = !var9.method_65608();
                if (var11) {
                    class_308.method_24210();
                }

                var9.method_65604(var8, var10, 15728880, class_4608.field_21444);
                if (var11) {
                    class_308.method_24211();
                }
            } catch (Throwable var14) {
                class_128 var12 = class_128.method_560(var14, "Rendering item");
                class_129 var13 = var12.method_562("Item being rendered");
                var13.method_577("Item Type", () -> crashItemType(var3));
                var13.method_577("Item Components", () -> crashItemComponents(var3));
                var13.method_577("Item Foil", () -> crashItemFoil(var3));
                throw new class_148(var12);
            }

            var8.method_22909();
        }
    }

    private static String[] hxogjc5yak08(String var0) {
        return var0.split("\u0003\u001c", -1);
    }

    public void drawFadeoutText(Cls_481 var1, String var2, float var3, float var4, Cls_349 var5, float var6, float var7) {
        Cls_372.id_6167(var1.id_0250(), var2, var1.id_8276(), var5.Cls_623(), this.method_51448().method_23760().method_23761(), var3, var4, 0.0F, true, var6, var7);
    }

    public void drawFadeoutText(Cls_481 var1, String var2, float var3, float var4, Cls_349 var5, float var6, float var7, float var8) {
        Cls_372.Cls_713(var1.id_0250(), var2, var1.id_8276(), var5.Cls_623(), this.method_51448().method_23760().method_23761(), var3, var4, 0.0F, true, var6, var7, var8);
    }

    public void drawLoadingRect(float var1, float var2, float var3, float var4, float var5, Cls_691 var6, Cls_349 var7) {
        Cls_097.id_1977(this.method_51448(), var1, var2, var3, var4, var5, var6, var7);
    }

    public void drawSquircle(float var1, float var2, float var3, float var4, float var5, Cls_691 var6, Cls_349 var7) {
        Cls_097.id_1989(this.method_51448(), var1, var2, var3, var4, var5, var6, var7);
    }

    public void drawRightText(Cls_481 var1, String var2, float var3, float var4, Cls_349 var5) {
        this.drawText(var1, var2, var3 - var1.id_0250().id_4633(var2, var1.id_8276()), var4, var5);
    }

    public void drawCenteredText(Cls_481 var1, String var2, float var3, float var4, Cls_349 var5) {
        this.drawText(var1, var2, var3 - var1.id_0250().id_4633(var2, var1.id_8276()) / 2.0F, var4, var5);
    }
}
