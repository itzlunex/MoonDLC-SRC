package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec2f;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.client.render.DiffuseLighting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.item.ModelTransformationMode;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import us.movy.moondlc.Moondlc;
import us.movy.moondlc.mixin.accessors.DrawContextAccessor;

public class Cls_721 extends DrawContext implements Cls_412 {
    private final DrawContext id_9981;

    protected Cls_721(DrawContext var1) {
        super(MinecraftClient.getInstance(), ((DrawContextAccessor)var1).getVertexConsumers());
        this.id_9981 = var1;
    }

    public static Cls_721 of(DrawContext var0) {
        return new Cls_721(var0);
    }

    public MatrixStack getContext() {
        return this.getMatrices();
    }

    public void drawRoundedRect(float var1, float var2, float var3, float var4, Cls_691 var5, Cls_080 var6) {
        Cls_097.id_1974(this.getMatrices(), var1, var2, var3, var4, var5, var6);
    }

    public void drawRoundedRect(float var1, float var2, float var3, float var4, Cls_691 var5, Cls_349 var6) {
        Cls_097.id_1970(this.getMatrices(), var1, var2, var3, var4, var5, var6);
    }

    public void drawTexture(Identifier var1, Cls_735 var2) {
        this.drawTexture(var1, var2, Cls_349.Cls_121);
    }

    public void drawTexture(Identifier var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, Cls_349 var10) {
        Cls_097.Cls_161(this.getMatrices(), var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
    }

    public void drawTexture(Identifier var1, Cls_735 var2, Cls_349 var3) {
        Cls_097.id_1298(this.getMatrices(), var1, var2.id_1363(), var2.AutoWebModule(), var2.id_1364(), var2.id_1365(), var3);
    }

    public void drawTexture(Identifier var1, float var2, float var3, float var4, float var5) {
        Cls_097.id_1298(this.getMatrices(), var1, var2, var3, var4, var5, Cls_349.Cls_121);
    }

    public void drawTexture(Identifier var1, float var2, float var3, float var4, float var5, Cls_349 var6) {
        Cls_097.id_1298(this.getMatrices(), var1, var2, var3, var4, var5, var6);
    }

    public void drawText(Cls_481 var1, Text var2, float var3, float var4) {
        Cls_372.id_2480(var1.id_0250(), var2, var1.id_8276(), this.getMatrices().peek().getPositionMatrix(), var3, var4, 0.0F);
    }

    public void drawText(Cls_481 var1, String var2, float var3, float var4, Cls_349 var5) {
        Cls_372.id_0860(var1.id_0250(), var2, var1.id_8276(), var5.Cls_623(), this.getMatrices().peek().getPositionMatrix(), var3, var4, 0.0F);
    }

    public void popMatrix() {
        jmbwxl5m(v7cu6s9e1(this));
    }

    public void pushMatrix() {
        this.getMatrices().push();
    }

    public void drawSquircleTexture(Identifier var1, float var2, float var3, float var4, float var5, float var6, Cls_691 var7, Cls_349 var8) {
        Cls_097.Cls_755(this.getMatrices(), var1, var2, var3, var4, var5, var6, var7, var8);
    }

    public VertexConsumerProvider getVertexConsumerProvider() {
        return ((DrawContextAccessor)this).getVertexConsumers();
    }

    private static String crashItemFoil(ItemStack var0) throws Exception {
        return String.valueOf(var0.hasGlint());
    }

    private static String crashItemType(ItemStack var0) throws Exception {
        return String.valueOf(var0.getItem());
    }

    private static String crashItemComponents(ItemStack var0) throws Exception {
        return String.valueOf(var0.getComponents());
    }

    public void drawSprite(Cls_225 var1, float var2, float var3, float var4, float var5, Cls_349 var6) {
        Cls_097.id_1985(this.getMatrices(), var1, var2, var3, var4, var5, var6);
    }

    public void drawShadow(float var1, float var2, float var3, float var4, float var5, Cls_691 var6, Cls_349 var7) {
        Cls_097.id_0477(this.getMatrices(), var1, var2, var3, var4, var5, var6, var7);
    }

    public void drawRect(float var1, float var2, float var3, float var4, Cls_349 var5) {
        Cls_097.id_1268(this.getMatrices(), var1, var2, var3, var4, var5);
    }

    public void drawHead(LivingEntity var1, float var2, float var3, float var4, Cls_691 var5, Cls_349 var6) {
        Cls_097.id_1964(this.getMatrices(), var1, var2, var3, var4, var5, var6);
    }

    public void drawHead(AbstractClientPlayerEntity var1, float var2, float var3, float var4, Cls_691 var5, Cls_349 var6) {
        Cls_097.id_1986(this.getMatrices(), var1, var2, var3, var4, var5, var6);
    }

    public void drawLine(Vec2f var1, Vec2f var2, Cls_349 var3) {
        Cls_097.id_1976(this.getMatrices(), var1, var2, var3);
    }

    private static void jmbwxl5m(MatrixStack var0) {
        var0.pop();
    }

    public void drawItem(Item var1, float var2, float var3, float var4) {
        this.drawItem(var1.getDefaultStack(), var2, var3, var4);
    }

    public void drawItem(ItemStack var1, float var2, float var3, float var4) {
        this.getMatrices().push();
        this.getMatrices().translate(var2, var3, 0.0F);
        this.getMatrices().scale(var4, var4, var4);
        DiffuseLighting.disableGuiDepthLighting();
        this.drawItem(var1, 0, 0);
        DiffuseLighting.disableGuiDepthLighting();
        this.getMatrices().pop();
    }

    public void drawBezier(Vec2f var1, Vec2f var2, Vec2f var3, Vec2f var4, Cls_349 var5, int var6) {
        Cls_097.id_1978(this.getMatrices(), var1, var2, var3, var4, var5, var6);
    }

    private static MatrixStack v7cu6s9e1(Cls_721 var0) {
        return var0.getMatrices();
    }

    public DrawContext getOriginalContext() {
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
        Cls_097.id_1957(this.getMatrices(), var1, var2, var3, var4, var5, var6, var7, var8);
    }

    public void drawBlurredRect(float var1, float var2, float var3, float var4, float var5, Cls_691 var6, Cls_349 var7) {
        Cls_097.id_1980(this.getMatrices(), var1, var2, var3, var4, var5, var6, var7);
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
            this.getMatrices(),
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
            this.getMatrices(),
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

    public void drawRoundedTexture(Identifier var1, float var2, float var3, float var4, float var5, Cls_691 var6, Cls_349 var7) {
        Cls_097.id_1969(this.getMatrices(), var1, var2, var3, var4, var5, var6, var7);
    }

    public void drawRoundedTexture(Identifier var1, float var2, float var3, float var4, float var5, Cls_691 var6) {
        Cls_097.id_1987(this.getMatrices(), var1, var2, var3, var4, var5, var6);
    }

    public void drawRoundedBorder(float var1, float var2, float var3, float var4, float var5, Cls_691 var6, Cls_349 var7) {
        Cls_097.id_1973(this.getMatrices(), var1, var2, var3, var4, var5, var6, var7);
    }

    private void drawBatchItem(LivingEntity var1, World var2, ItemStack var3, int var4, int var5, int var6) {
        this.drawBatchItem(var1, var2, var3, var4, var5, var6, 0);
    }

    public void drawBatchItem(ItemStack var1, int var2, int var3) {
        this.drawBatchItem(mc.player, mc.world, var1, var2, var3, 0);
    }

    private void drawBatchItem(LivingEntity var1, World var2, ItemStack var3, int var4, int var5, int var6, int var7) {
        MatrixStack var8 = this.getMatrices();
        ItemRenderState var9 = ((DrawContextAccessor)this.id_9981).getItemRenderState();
        Immediate var10 = ((DrawContextAccessor)this.id_9981).getVertexConsumers();
        if (!var3.isEmpty()) {
            mc.getItemModelManager().update(var9, var3, ModelTransformationMode.GUI, false, var2, var1, var6);
            var8.push();
            var8.translate(var4 + 8, var5 + 8, 150 + (var9.hasDepth() ? var7 : 0));

            try {
                var8.scale(16.0F, -16.0F, 16.0F);
                boolean var11 = !var9.isSideLit();
                if (var11) {
                    DiffuseLighting.disableGuiDepthLighting();
                }

                var9.render(var8, var10, 15728880, OverlayTexture.DEFAULT_UV);
                if (var11) {
                    DiffuseLighting.enableGuiDepthLighting();
                }
            } catch (Throwable var14) {
                CrashReport var12 = CrashReport.create(var14, "Rendering item");
                CrashReportSection var13 = var12.addElement("Item being rendered");
                var13.add("Item Type", () -> crashItemType(var3));
                var13.add("Item Components", () -> crashItemComponents(var3));
                var13.add("Item Foil", () -> crashItemFoil(var3));
                throw new CrashException(var12);
            }

            var8.pop();
        }
    }

    private static String[] hxogjc5yak08(String var0) {
        return var0.split("\u0003\u001c", -1);
    }

    public void drawFadeoutText(Cls_481 var1, String var2, float var3, float var4, Cls_349 var5, float var6, float var7) {
        Cls_372.id_6167(var1.id_0250(), var2, var1.id_8276(), var5.Cls_623(), this.getMatrices().peek().getPositionMatrix(), var3, var4, 0.0F, true, var6, var7);
    }

    public void drawFadeoutText(Cls_481 var1, String var2, float var3, float var4, Cls_349 var5, float var6, float var7, float var8) {
        Cls_372.Cls_713(var1.id_0250(), var2, var1.id_8276(), var5.Cls_623(), this.getMatrices().peek().getPositionMatrix(), var3, var4, 0.0F, true, var6, var7, var8);
    }

    public void drawLoadingRect(float var1, float var2, float var3, float var4, float var5, Cls_691 var6, Cls_349 var7) {
        Cls_097.id_1977(this.getMatrices(), var1, var2, var3, var4, var5, var6, var7);
    }

    public void drawSquircle(float var1, float var2, float var3, float var4, float var5, Cls_691 var6, Cls_349 var7) {
        Cls_097.id_1989(this.getMatrices(), var1, var2, var3, var4, var5, var6, var7);
    }

    public void drawRightText(Cls_481 var1, String var2, float var3, float var4, Cls_349 var5) {
        this.drawText(var1, var2, var3 - var1.id_0250().id_4633(var2, var1.id_8276()), var4, var5);
    }

    public void drawCenteredText(Cls_481 var1, String var2, float var3, float var4, Cls_349 var5) {
        this.drawText(var1, var2, var3 - var1.id_0250().id_4633(var2, var1.id_8276()) / 2.0F, var4, var5);
    }
}
