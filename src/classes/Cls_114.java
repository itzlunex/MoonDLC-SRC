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
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.item.ModelTransformationMode;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import us.movy.moondlc.mixin.accessors.DrawContextAccessor;

public class Cls_114 extends DrawContext implements Cls_595 {
    private final DrawContext id_2295;

    protected Cls_114(DrawContext var1) {
        super(MinecraftClient.getInstance(), ((DrawContextAccessor)var1).getVertexConsumers());
        this.id_2295 = var1;
    }

    public static Cls_114 of(DrawContext var0) {
        return new Cls_114(var0);
    }

    public void drawRoundedRect(float var1, float var2, float var3, float var4, Cls_146 var5, Cls_574 var6) {
        Cls_446.id_2296(this.getMatrices(), var1, var2, var3, var4, var5, var6);
    }

    public void drawRoundedRect(float var1, float var2, float var3, float var4, Cls_146 var5, Cls_752 var6) {
        Cls_446.id_2297(this.getMatrices(), var1, var2, var3, var4, var5, var6);
    }

    public void drawTexture(Identifier var1, Cls_744 var2) {
        this.drawTexture(var1, var2, Cls_574.id_2298);
    }

    public void drawTexture(Identifier var1, float var2, float var3, float var4, float var5) {
        Cls_446.id_2299(this.getMatrices(), var1, var2, var3, var4, var5, Cls_574.id_2298);
    }

    public void drawTexture(Identifier var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, Cls_574 var10) {
        Cls_446.id_2300(this.getMatrices(), var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
    }

    public void drawTexture(Identifier var1, float var2, float var3, float var4, float var5, Cls_574 var6) {
        Cls_446.id_2299(this.getMatrices(), var1, var2, var3, var4, var5, var6);
    }

    public void drawTexture(Identifier var1, Cls_744 var2, Cls_574 var3) {
        Cls_446.id_2299(this.getMatrices(), var1, var2.id_2301(), var2.id_2302(), var2.Cls_437(), var2.id_1008(), var3);
    }

    public void drawText(Cls_099 var1, String var2, float var3, float var4, Cls_574 var5) {
        Cls_591.id_2303(var1.id_2007(), var2, var1.id_2011(), var5.id_2304(), this.getMatrices().peek().getPositionMatrix(), var3, var4, 0.0F);
    }

    public void drawText(Cls_099 var1, Text var2, float var3, float var4) {
        Cls_591.id_2305(var1.id_2007(), var2, var1.id_2011(), this.getMatrices().peek().getPositionMatrix(), var3, var4, 0.0F);
    }

    public void popMatrix() {
        this.getMatrices().pop();
    }

    public void pushMatrix() {
        this.getMatrices().push();
    }

    private static String deobf_lambda_drawBatchItem_2(ItemStack var0) throws Exception {
        return String.valueOf(var0.hasGlint());
    }

    private static String deobf_lambda_drawBatchItem_0(ItemStack var0) throws Exception {
        return String.valueOf(var0.getItem());
    }

    private static String deobf_lambda_drawBatchItem_1(ItemStack var0) throws Exception {
        return String.valueOf(var0.getComponents());
    }

    public void drawSprite(Cls_111 var1, float var2, float var3, float var4, float var5, Cls_574 var6) {
        Cls_446.id_2306(this.getMatrices(), var1, var2, var3, var4, var5, var6);
    }

    public void drawShadow(float var1, float var2, float var3, float var4, float var5, Cls_146 var6, Cls_574 var7) {
        Cls_446.id_2307(this.getMatrices(), var1, var2, var3, var4, var5, var6, var7);
    }

    public void drawRect(float var1, float var2, float var3, float var4, Cls_574 var5) {
        Cls_446.id_2308(this.getMatrices(), var1, var2, var3, var4, var5);
    }

    public void drawHead(LivingEntity var1, float var2, float var3, float var4, Cls_146 var5, Cls_574 var6) {
        Cls_446.id_2309(this.getMatrices(), var1, var2, var3, var4, var5, var6);
    }

    public void drawHead(AbstractClientPlayerEntity var1, float var2, float var3, float var4, Cls_146 var5, Cls_574 var6) {
        Cls_446.id_2310(this.getMatrices(), var1, var2, var3, var4, var5, var6);
    }

    public void drawLine(Vec2f var1, Vec2f var2, Cls_574 var3) {
        Cls_446.id_2311(this.getMatrices(), var1, var2, var3);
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

    public void drawItem(Item var1, float var2, float var3, float var4) {
        this.drawItem(var1.getDefaultStack(), var2, var3, var4);
    }

    public void drawBezier(Vec2f var1, Vec2f var2, Vec2f var3, Vec2f var4, Cls_574 var5, int var6) {
        Cls_446.id_2312(this.getMatrices(), var1, var2, var3, var4, var5, var6);
    }

    public void drawClientRect(float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
        this.drawSquircle(var1, var2, var3, var4, var7, Cls_146.all(6.0F), id_2313.id_2314().id_2315(178.5F));
    }

    public void drawBlurredRect(float var1, float var2, float var3, float var4, float var5, Cls_146 var6, Cls_574 var7) {
        Cls_446.id_2316(this.getMatrices(), var1, var2, var3, var4, var5, var6, var7);
    }

    public void drawBlurredRect(float var1, float var2, float var3, float var4, float var5, float var6, Cls_146 var7, Cls_574 var8) {
        Cls_446.id_2317(this.getMatrices(), var1, var2, var3, var4, var5, var6, var7, var8);
    }

    public void drawLiquidGlass(float var1, float var2, float var3, float var4, float var5, float var6, Cls_146 var7, Cls_574 var8) {
        var7 = new Cls_146(
            var7.topLeftRadius() * var5 / 2.0F,
            var7.topRightRadius() * var5 / 2.0F,
            var7.bottomLeftRadius() * var5 / 2.0F,
            var7.bottomRightRadius() * var5 / 2.0F
        );
        Cls_446.id_0903(
            this.getMatrices(),
            var1 - 5.0F,
            var2 - 5.0F,
            var3 + 10.0F,
            var4 + 10.0F,
            var7,
            var8,
            var8.id_2318() / 255.0F,
            var4 == 240.0F ? 100 : 50,
            var8.id_2315(255.0F),
            1.0F,
            true,
            0.0F,
            var6,
            var5,
            false
        );
    }

    public void drawLiquidGlass(float var1, float var2, float var3, float var4, float var5, Cls_146 var6, Cls_574 var7, boolean var8) {
        var6 = new Cls_146(
            var6.topLeftRadius() * var5 / 2.0F,
            var6.topRightRadius() * var5 / 2.0F,
            var6.bottomLeftRadius() * var5 / 2.0F,
            var6.bottomRightRadius() * var5 / 2.0F
        );
        Cls_446.id_0492(
            this.getMatrices(),
            var1,
            var2,
            var3,
            var4,
            var6,
            var7,
            var7.id_2318() / 255.0F,
            var4 == 240.0F ? 100.0F : 50.0F,
            var7.id_2315(255.0F),
            1.0F,
            true,
            0.0F,
            0.08F,
            var5,
            var8
        );
    }

    public void drawRoundedTexture(Identifier var1, float var2, float var3, float var4, float var5, Cls_146 var6, Cls_574 var7) {
        Cls_446.id_2319(this.getMatrices(), var1, var2, var3, var4, var5, var6, var7);
    }

    public void drawRoundedTexture(Identifier var1, float var2, float var3, float var4, float var5, Cls_146 var6) {
        Cls_446.id_2320(this.getMatrices(), var1, var2, var3, var4, var5, var6);
    }

    public void drawRoundedBorder(float var1, float var2, float var3, float var4, float var5, Cls_146 var6, Cls_574 var7) {
        Cls_446.id_2321(this.getMatrices(), var1, var2, var3, var4, var5, var6, var7);
    }

    private void drawBatchItem(LivingEntity var1, World var2, ItemStack var3, int var4, int var5, int var6, int var7) {
        MatrixStack var8 = this.getMatrices();
        ItemRenderState var9 = ((DrawContextAccessor)this.id_2295).getItemRenderState();
        Immediate var10 = ((DrawContextAccessor)this.id_2295).getVertexConsumers();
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
                var13.add("Item Type", () -> deobf_lambda_drawBatchItem_0(var3));
                var13.add("Item Components", () -> deobf_lambda_drawBatchItem_1(var3));
                var13.add("Item Foil", () -> deobf_lambda_drawBatchItem_2(var3));
                throw new CrashException(var12);
            }

            var8.pop();
        }
    }

    public void drawBatchItem(ItemStack var1, int var2, int var3) {
        this.drawBatchItem(mc.player, mc.world, var1, var2, var3, 0);
    }

    private void drawBatchItem(LivingEntity var1, World var2, ItemStack var3, int var4, int var5, int var6) {
        this.drawBatchItem(var1, var2, var3, var4, var5, var6, 0);
    }

    public void drawFadeoutText(Cls_099 var1, String var2, float var3, float var4, Cls_574 var5, float var6, float var7, float var8) {
        Cls_591.id_2322(var1.id_2007(), var2, var1.id_2011(), var5.id_2304(), this.getMatrices().peek().getPositionMatrix(), var3, var4, 0.0F, true, var6, var7, var8);
    }

    public void drawFadeoutText(Cls_099 var1, String var2, float var3, float var4, Cls_574 var5, float var6, float var7) {
        Cls_591.id_2323(var1.id_2007(), var2, var1.id_2011(), var5.id_2304(), this.getMatrices().peek().getPositionMatrix(), var3, var4, 0.0F, true, var6, var7);
    }

    public void drawLoadingRect(float var1, float var2, float var3, float var4, float var5, Cls_146 var6, Cls_574 var7) {
        Cls_446.id_2324(this.getMatrices(), var1, var2, var3, var4, var5, var6, var7);
    }

    public void drawSquircle(float var1, float var2, float var3, float var4, float var5, Cls_146 var6, Cls_574 var7) {
        Cls_446.id_2325(this.getMatrices(), var1, var2, var3, var4, var5, var6, var7);
    }

    public void drawRightText(Cls_099 var1, String var2, float var3, float var4, Cls_574 var5) {
        this.drawText(var1, var2, var3 - var1.id_2007().id_2008(var2, var1.id_2011()), var4, var5);
    }

    public void drawCenteredText(Cls_099 var1, String var2, float var3, float var4, Cls_574 var5) {
        this.drawText(var1, var2, var3 - var1.id_2007().id_2008(var2, var1.id_2011()) / 2.0F, var4, var5);
    }

    private static String[] lfcvesp1pryrk(String var0) {
        return var0.split("\u0003\u0014", -1);
    }
}
