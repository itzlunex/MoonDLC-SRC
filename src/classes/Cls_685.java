package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import us.movy.moondlc.Moondlc;

public class Cls_685 {
    private final Cls_754 id_4692;
    private final String id_10265;
    private final String id_10266;
    private final Cls_447 id_10267 = new Cls_447();
    private final long Cls_632;
    private final Cls_740 id_5226 = new Cls_740(400L, Cls_546.Cls_561);
    private final Cls_740 id_2816 = new Cls_740(300L, Cls_546.id_2327);
    private final Cls_740 id_1960 = new Cls_740(300L, Cls_546.Cls_453);
    private static final int mnov8tr8 = 839003520;
    private static final int rxmoeyo = -1236661510;

    public Cls_685(Cls_754 var1, String var2, String var3) {
        this.id_4692 = var1;
        this.id_10265 = var2;
        this.id_10266 = var3;
        this.Cls_632 = 2000L;
    }



    public void id_5696() {
        this.id_5226.id_0252(400L);
        this.id_5226.id_0254(this.id_10267.Cls_363(this.Cls_632) ? Cls_546.id_2363 : Cls_546.Cls_561);
        this.id_5226.id_0255(this.id_10267.Cls_363(this.Cls_632) ? 0.0F : 1.0F);
    }

    public Cls_740 id_5698() {
        return this.id_5226;
    }

    public void id_5697(Cls_721 var1, float var2) {
        float var3 = Math.max(Cls_295.id_1147.id_1295(7.0F).id_0234(this.id_10265), Cls_295.id_2372.id_1295(6.0F).id_0234(this.id_10266));
        float var4 = var3 + 32.0F;
        this.id_1960.id_0254(Cls_546.id_2327);
        this.id_1960.id_0252(300L);
        float var5 = var1.method_51421() / 2.0F - var4 / 2.0F;
        float var6 = var1.method_51443() - 90.0F - this.id_1960.id_0255(var2);
        float var7 = 26.0F;
        int var8 = (int)(255.0F * this.id_5226.id_0228());
        Cls_653.id_2367(var1.method_51448(), var5 + var4 / 2.0F, var6 + 12.0F + var7 / 2.0F, 0.5F + 0.5F * this.id_5226.id_0228());
        if (Cls_645.id_2371()) {
            var1.drawLiquidGlass(var5, var6, var4, var7, 7.0F, 0.08F, Cls_691.all(7.0F), Cls_349.Cls_121.id_0249(255.0F * this.id_5226.id_0228() * Cls_645.id_2366()));
            var1.drawSquircle(var5, var6, var4, var7, 7.0F, Cls_691.all(7.0F), Cls_312.id_2365().id_0249(255.0F * (0.8F - 0.6F * Cls_645.id_2366()) * this.id_5226.id_0228()));
        } else {
            var1.drawBlurredRect(var5, var6, var4, var7, 45.0F, 7.0F, Cls_691.all(7.0F), Cls_349.Cls_121.id_0249(255.0F * this.id_5226.id_0228() * Cls_645.id_2370()));
            var1.drawSquircle(var5, var6, var4, var7, 7.0F, Cls_691.all(7.0F), new Cls_349(0.0F, 0.0F, 0.0F).id_0249((int)(140.25F * this.id_5226.id_0228())));
            var1.drawRoundedRect(
                var5 + var7 / 2.0F - 9.0F, var6 + var7 / 2.0F - 9.0F, 18.0F, 18.0F, Cls_691.all(4.0F), new Cls_349(0.0F, 0.0F, 0.0F).id_0249((int)(51.0F * this.id_5226.id_0228()))
            );
        }

        var1.drawTexture(
            Moondlc.id("icons/" + this.id_4692.getName() + ".png"),
            var5 + var7 / 2.0F - 4.5F,
            var6 + var7 / 2.0F - 4.5F,
            10.0F,
            10.0F,
            this.id_4692.getColor().id_0249(var8 * 0.8F)
        );
        var1.drawText(Cls_295.id_1147.id_1295(7.0F), this.id_10265, var5 + 27.0F, var6 + 7.0F, Cls_349.Cls_121.id_0249(var8));
        var1.drawText(Cls_295.id_2372.id_1295(6.0F), this.id_10266, var5 + 27.0F, var6 + 15.0F, Cls_349.Cls_121.id_0249(var8));
        Cls_653.id_0257(var1.method_51448());
    }

    public Cls_447 id_5699() {
        return this.id_10267;
    }

    public boolean id_5702() {
        return this.id_5226.id_0228() == 0.0F && this.id_10267.Cls_363(this.Cls_632);
    }

    public long id_5700() {
        return this.Cls_632;
    }

    public Cls_740 id_10268() {
        return this.id_2816;
    }

    private static String[] bm80i9m3(String var0) {
        return var0.split("\u0003\u001e", -1);
    }

    public Cls_754 id_10269() {
        return this.id_4692;
    }

    public Cls_740 id_10270() {
        return this.id_1960;
    }

    public String id_9688() {
        return this.id_10266;
    }

    public String id_8295() {
        return this.id_10265;
    }

    private static CallSite du8b0df4gdyv8(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.reverse((var4 ^ mnov8tr8 ^ var1.hashCode() ^ var5 + rxmoeyo + var8 * 1597300955) + mnov8tr8) ^ rxmoeyo);
            }

            String[] var9 = bm80i9m3(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[0], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[3], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[3], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }
}
