package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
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
import net.minecraft.class_4608;
import net.minecraft.class_742;
import net.minecraft.class_811;
import net.minecraft.class_4597.class_4598;
import us.movy.moondlc.mixin.accessors.DrawContextAccessor;

public class Cls_114 extends class_332 implements Cls_595 {
    private final class_332 id_2295;
    private static final int whtt406 = 1005740772;
    private static final int ptgl43x = -79900057;

    protected Cls_114(class_332 var1) {
        super(class_310.method_1551(), ((DrawContextAccessor)var1).getVertexConsumers());
        this.id_2295 = var1;
    }



    public static Cls_114 of(class_332 var0) {
        return new Cls_114(var0);
    }

    public void drawRoundedRect(float var1, float var2, float var3, float var4, Cls_146 var5, Cls_574 var6) {
        Cls_446.id_2296(this.method_51448(), var1, var2, var3, var4, var5, var6);
    }

    public void drawRoundedRect(float var1, float var2, float var3, float var4, Cls_146 var5, Cls_752 var6) {
        Cls_446.id_2297(this.method_51448(), var1, var2, var3, var4, var5, var6);
    }

    public void drawTexture(class_2960 var1, Cls_744 var2) {
        this.drawTexture(var1, var2, Cls_574.id_2298);
    }

    public void drawTexture(class_2960 var1, float var2, float var3, float var4, float var5) {
        Cls_446.id_2299(this.method_51448(), var1, var2, var3, var4, var5, Cls_574.id_2298);
    }

    public void drawTexture(class_2960 var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, Cls_574 var10) {
        Cls_446.id_2300(this.method_51448(), var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
    }

    public void drawTexture(class_2960 var1, float var2, float var3, float var4, float var5, Cls_574 var6) {
        Cls_446.id_2299(this.method_51448(), var1, var2, var3, var4, var5, var6);
    }

    public void drawTexture(class_2960 var1, Cls_744 var2, Cls_574 var3) {
        Cls_446.id_2299(this.method_51448(), var1, var2.id_2301(), var2.id_2302(), var2.Cls_437(), var2.id_1008(), var3);
    }

    public void drawText(Cls_099 var1, String var2, float var3, float var4, Cls_574 var5) {
        Cls_591.id_2303(var1.id_2007(), var2, var1.id_2011(), var5.id_2304(), this.method_51448().method_23760().method_23761(), var3, var4, 0.0F);
    }

    public void drawText(Cls_099 var1, class_2561 var2, float var3, float var4) {
        Cls_591.id_2305(var1.id_2007(), var2, var1.id_2011(), this.method_51448().method_23760().method_23761(), var3, var4, 0.0F);
    }

    public void popMatrix() {
        this.method_51448().method_22909();
    }

    public void pushMatrix() {
        this.method_51448().method_22903();
    }

    private static String deobf_lambda_drawBatchItem_2(class_1799 var0) throws Exception {
        return String.valueOf(var0.method_7958());
    }

    private static String deobf_lambda_drawBatchItem_0(class_1799 var0) throws Exception {
        return String.valueOf(var0.method_7909());
    }

    private static String deobf_lambda_drawBatchItem_1(class_1799 var0) throws Exception {
        return String.valueOf(var0.method_57353());
    }

    public void drawSprite(Cls_111 var1, float var2, float var3, float var4, float var5, Cls_574 var6) {
        Cls_446.id_2306(this.method_51448(), var1, var2, var3, var4, var5, var6);
    }

    public void drawShadow(float var1, float var2, float var3, float var4, float var5, Cls_146 var6, Cls_574 var7) {
        Cls_446.id_2307(this.method_51448(), var1, var2, var3, var4, var5, var6, var7);
    }

    public void drawRect(float var1, float var2, float var3, float var4, Cls_574 var5) {
        Cls_446.id_2308(this.method_51448(), var1, var2, var3, var4, var5);
    }

    public void drawHead(class_1309 var1, float var2, float var3, float var4, Cls_146 var5, Cls_574 var6) {
        Cls_446.id_2309(this.method_51448(), var1, var2, var3, var4, var5, var6);
    }

    public void drawHead(class_742 var1, float var2, float var3, float var4, Cls_146 var5, Cls_574 var6) {
        Cls_446.id_2310(this.method_51448(), var1, var2, var3, var4, var5, var6);
    }

    public void drawLine(class_241 var1, class_241 var2, Cls_574 var3) {
        Cls_446.id_2311(this.method_51448(), var1, var2, var3);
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

    public void drawItem(class_1792 var1, float var2, float var3, float var4) {
        this.drawItem(var1.method_7854(), var2, var3, var4);
    }

    public void drawBezier(class_241 var1, class_241 var2, class_241 var3, class_241 var4, Cls_574 var5, int var6) {
        Cls_446.id_2312(this.method_51448(), var1, var2, var3, var4, var5, var6);
    }

    public void drawClientRect(float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
        boolean var8 = true;
        this.drawSquircle(var1, var2, var3, var4, var7, Cls_146.all(6.0F), id_2313.id_2314().id_2315(178.5F));
    }

    public void drawBlurredRect(float var1, float var2, float var3, float var4, float var5, Cls_146 var6, Cls_574 var7) {
        Cls_446.id_2316(this.method_51448(), var1, var2, var3, var4, var5, var6, var7);
    }

    public void drawBlurredRect(float var1, float var2, float var3, float var4, float var5, float var6, Cls_146 var7, Cls_574 var8) {
        Cls_446.id_2317(this.method_51448(), var1, var2, var3, var4, var5, var6, var7, var8);
    }

    public void drawLiquidGlass(float var1, float var2, float var3, float var4, float var5, float var6, Cls_146 var7, Cls_574 var8) {
        var7 = new Cls_146(
            var7.topLeftRadius() * var5 / 2.0F,
            var7.topRightRadius() * var5 / 2.0F,
            var7.bottomLeftRadius() * var5 / 2.0F,
            var7.bottomRightRadius() * var5 / 2.0F
        );
        Cls_446.id_0903(
            this.method_51448(),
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
            this.method_51448(),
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

    public void drawRoundedTexture(class_2960 var1, float var2, float var3, float var4, float var5, Cls_146 var6, Cls_574 var7) {
        Cls_446.id_2319(this.method_51448(), var1, var2, var3, var4, var5, var6, var7);
    }

    public void drawRoundedTexture(class_2960 var1, float var2, float var3, float var4, float var5, Cls_146 var6) {
        Cls_446.id_2320(this.method_51448(), var1, var2, var3, var4, var5, var6);
    }

    public void drawRoundedBorder(float var1, float var2, float var3, float var4, float var5, Cls_146 var6, Cls_574 var7) {
        Cls_446.id_2321(this.method_51448(), var1, var2, var3, var4, var5, var6, var7);
    }

    private void drawBatchItem(class_1309 var1, class_1937 var2, class_1799 var3, int var4, int var5, int var6, int var7) {
        class_4587 var8 = this.method_51448();
        class_10444 var9 = ((DrawContextAccessor)this.id_2295).getItemRenderState();
        class_4598 var10 = ((DrawContextAccessor)this.id_2295).getVertexConsumers();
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
                var13.method_577("Item Type", () -> deobf_lambda_drawBatchItem_0(var3));
                var13.method_577("Item Components", () -> deobf_lambda_drawBatchItem_1(var3));
                var13.method_577("Item Foil", () -> deobf_lambda_drawBatchItem_2(var3));
                throw new class_148(var12);
            }

            var8.method_22909();
        }
    }

    public void drawBatchItem(class_1799 var1, int var2, int var3) {
        this.drawBatchItem(mc.field_1724, mc.field_1687, var1, var2, var3, 0);
    }

    private void drawBatchItem(class_1309 var1, class_1937 var2, class_1799 var3, int var4, int var5, int var6) {
        this.drawBatchItem(var1, var2, var3, var4, var5, var6, 0);
    }

    public void drawFadeoutText(Cls_099 var1, String var2, float var3, float var4, Cls_574 var5, float var6, float var7, float var8) {
        Cls_591.id_2322(var1.id_2007(), var2, var1.id_2011(), var5.id_2304(), this.method_51448().method_23760().method_23761(), var3, var4, 0.0F, true, var6, var7, var8);
    }

    public void drawFadeoutText(Cls_099 var1, String var2, float var3, float var4, Cls_574 var5, float var6, float var7) {
        Cls_591.id_2323(var1.id_2007(), var2, var1.id_2011(), var5.id_2304(), this.method_51448().method_23760().method_23761(), var3, var4, 0.0F, true, var6, var7);
    }

    public void drawLoadingRect(float var1, float var2, float var3, float var4, float var5, Cls_146 var6, Cls_574 var7) {
        Cls_446.id_2324(this.method_51448(), var1, var2, var3, var4, var5, var6, var7);
    }

    public void drawSquircle(float var1, float var2, float var3, float var4, float var5, Cls_146 var6, Cls_574 var7) {
        Cls_446.id_2325(this.method_51448(), var1, var2, var3, var4, var5, var6, var7);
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

    private static CallSite sqj9vzubff(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ whtt406 ^ var1.hashCode() ^ var5 + ptgl43x ^ var8 * -357052113 ^ whtt406, 10) ^ ptgl43x
                );
            }

            String[] var9 = lfcvesp1pryrk(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[1], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[2], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[2], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
