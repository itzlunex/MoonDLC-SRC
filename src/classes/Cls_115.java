package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_437;
import us.movy.moondlc.Moondlc;

public class Cls_115 extends Cls_797 implements Cls_341, Cls_079 {
    private final Cls_740 id_2326 = new Cls_740(300L, 0.0F, Cls_546.id_2327);
    private final Cls_740 id_2328 = new Cls_740(300L, 0.0F, Cls_546.id_0201);
    protected final Cls_740 id_2329 = new Cls_740(300L, 0.0F, Cls_546.id_0201);
    private final Cls_740 id_2330 = new Cls_740(300L, 0.0F, Cls_546.id_2327);
    private final Cls_170 id_2331 = new Cls_170(300L);
    private final Cls_170 id_2332 = new Cls_170(200L);
    private final String id_2333;
    private boolean id_2334;
    private float id_2335;
    private boolean id_2336;
    private boolean id_2337;
    private float id_2338;
    private float id_2339;
    private boolean id_2340;
    private boolean id_2341;
    private boolean id_2342;
    private final boolean id_2343;
    private final Cls_740 id_2344 = new Cls_740(500L, Cls_546.id_2345);
    private final Cls_740 id_2346 = new Cls_740(500L, Cls_546.id_2345);
    private final Cls_740 id_2347 = new Cls_740(500L, Cls_546.id_2345);
    private final Cls_740 id_2348 = new Cls_740(500L, Cls_546.id_2345);
    private float id_1632;
    private float id_1500;
    private float id_2349;
    private float id_2350;
    public static final List<id_1786> id_2351 = new ArrayList<>();
    private static final int ls5hg52nrg6ee = -1642099988;
    private static final int g5b2dkiduc6 = 2110087807;

    public Cls_115(float var1, float var2, float var3, boolean var4, Cls_349 var5, String var6) {
        super(var1, var2, 143.0F, var4 ? 160.0F : 136.0F);
        this.id_2335 = var3;
        this.id_2343 = var4;
        this.id_2334 = true;
        this.id_2332.id_2352(var5);
        this.id_2333 = var6;
        this.Cls_255(var5);
    }



    public void Cls_255(Cls_349 var1) {
        this.id_1632 = var1.id_2353();
        this.id_1500 = var1.id_2354();
        this.id_2349 = var1.id_2355();
        this.id_2350 = var1.id_0326() / 255.0F;
        this.id_2332.id_2356(var1);
    }

    @Override
    public void id_0230(double var1, double var3, Cls_402 var5) {
        boolean var6 = id_2351.size() < 10;
        float var7 = 0.0F;
        float var8 = 0.0F;

        for (id_1786 var10 : id_2351) {
            if (Cls_066.id_1351(this.id_0233 + 45.0F + var7, this.id_0245 + this.id_0238 - 36.0F + var8, 11.0, 11.0, var1, var3)) {
                if (var5.getButtonIndex() != 0) {
                    var10.id_2357 = false;
                    Moondlc.getInstance().getFileManager().id_2358("client");
                } else {
                    this.Cls_255(var10.id_2359);
                }

                return;
            }

            if (var10.id_2359.id_2353() == this.id_1632 && var10.id_2359.id_2355() == this.id_2349 && var10.id_2359.id_2354() == this.id_1500) {
                var6 = false;
            }

            var7 += 20.0F;
            if (45.0F + var7 > this.id_0246) {
                var7 = 0.0F;
                var8 += 18.0F;
            }
        }

        if (Cls_066.id_1351(this.id_0233 + 45.0F + var7, this.id_0245 + this.id_0238 - 36.0F + var8, 11.0, 11.0, var1, var3) && var6) {
            id_2351.add(new id_1786(this.id_2360()));
            Moondlc.getInstance().getFileManager().id_2358("client");
        } else if (var5.getButtonIndex() != 0) {
            this.id_2337 = false;
        } else {
            if (this.id_2337) {
                Cls_349 var11 = Cls_349.id_2361((float)(var1 * id_1358.id_1359()), (float)(mc.method_22683().method_4502() - var3 * id_1358.id_1359()));
                this.Cls_255(var11);
                this.id_2337 = false;
            }

            if (Cls_066.id_1351(this.id_0233 + 7.0F, this.id_0245 + 6.0F, 8.0, 8.0, var1, var3)) {
                this.id_2337 = true;
            } else if (Cls_066.id_1351(this.id_0233 + this.id_0246 - 15.0F, this.id_0245 + 5.0F, 10.0, 10.0, var1, var3)) {
                this.id_2334 = false;
                this.id_2335 = 2.0F;
            } else if (Cls_066.id_1351(this.id_0233 + this.id_0246 - 18.0F, this.id_0245 + 20.0F, 12.0, 70.0, var1, var3)) {
                this.id_2340 = true;
            } else if (Cls_066.id_1351(this.id_0233 + 6.0F, this.id_0245 + 20.0F, 114.0, 70.0, var1, var3)) {
                this.id_2341 = true;
            } else if (Cls_066.id_1351(this.id_0233 + 6.0F, this.id_0245 + 102.0F, 100.0, 12.0, var1, var3)) {
                this.id_2342 = true;
            } else if (this.id_0231(var1, var3)) {
                this.id_2336 = true;
                this.id_2338 = (float)(var1 - this.id_0233);
                this.id_2339 = (float)(var3 - this.id_0245);
            }
        }
    }

    @Override
    protected void Cls_332(Cls_128 var1) {
        if (this.id_2340) {
            this.id_1632 = Cls_066.Cls_357(0.0F, 1.0F, this.id_0245 + 22.0F, 66.0F, var1.getMouseY());
        }

        if (this.id_2341) {
            this.id_1500 = 1.0F - Cls_066.Cls_357(0.0F, 1.0F, this.id_0233 + 6.0F, 114.0F, var1.getMouseX());
            this.id_2349 = 1.0F - Cls_066.Cls_357(0.0F, 1.0F, this.id_0245 + 20.0F, 70.0F, var1.getMouseY());
        }

        if (this.id_2342) {
            this.id_2350 = Cls_066.Cls_357(0.0F, 1.0F, this.id_0233 + 7.0F, 88.0F, var1.getMouseX());
        }

        if (this.id_2336) {
            this.id_0233 = var1.getMouseX() - this.id_2338;
            this.id_0245 = var1.getMouseY() - this.id_2339;
        }

        id_2351.removeIf(Cls_115::id_2362);
        this.id_2330.id_0254(this.id_2337 ? Cls_546.Cls_561 : Cls_546.id_2363);
        this.id_2330.id_0240(this.id_2337);
        this.id_2326.id_0254(this.id_2334 ? Cls_546.Cls_561 : Cls_546.id_2363);
        this.id_2326.id_0240(this.id_2334);
        this.id_2328.id_0240(this.id_2326.id_0228() >= 0.6F);
        this.id_2329.id_0240(this.id_2336);
        this.id_2344.id_0255(this.id_1632);
        this.id_2346.id_0255(1.0F - this.id_1500);
        this.id_2347.id_0255(1.0F - this.id_2349);
        this.id_2348.id_0255(this.id_2350);
        this.id_2331.id_2356(Cls_349.id_0686(this.id_1632, 1.0F, 1.0F));
        boolean var2 = Moondlc.getInstance().getThemeManager().id_2364() == Cls_410.id_0523;
        Cls_349 var3 = Cls_312.id_2365().id_0249(255.0F * (var2 ? 0.9F - 0.6F * Cls_645.id_2366() : 0.7F));
        Cls_349 var4 = Cls_349.id_0686(this.id_1632, this.id_1500, this.id_2349);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, Math.min(1.0F, this.id_2326.id_0228()));
        Cls_653.id_2367(var1.getContext(), this.id_0233 + this.id_0246 / this.id_2335, this.id_0245 + this.id_0238 / this.id_2335, 0.5F + this.id_2326.id_0228() * 0.5F);
        Cls_074.id_0244(var1.getContext(), this.id_0233 + 1.0F, this.id_0245 + 1.0F, this.id_0246 - 2.0F, this.id_0238 - 2.0F);
        var1.drawShadow(
            this.id_0233 - 5.0F, this.id_0245 - 5.0F, this.id_0246 + 10.0F, this.id_0238 + 10.0F, 15.0F, Cls_691.all(6.0F), Cls_349.id_2368.id_0249(255.0F * (0.1F + 0.15F * this.id_2329.id_0228()))
        );
        Cls_074.id_0258();
        if (Cls_645.id_2369()) {
            var1.drawBlurredRect(this.id_0233, this.id_0245, this.id_0246, this.id_0238, 45.0F, 7.0F, Cls_691.all(6.0F), Cls_349.Cls_121.id_0249(255.0F * this.id_2326.id_0228() * Cls_645.id_2370()));
        }

        if (Cls_645.id_2371()) {
            var1.drawLiquidGlass(
                this.id_0233, this.id_0245, this.id_0246, this.id_0238, 7.0F, 0.05F - 0.03F * this.id_2329.id_0228(), Cls_691.all(6.0F), Cls_349.Cls_121.id_0249(255.0F * this.id_2326.id_0228() * Cls_645.id_2366())
            );
        }

        var1.drawSquircle(this.id_0233, this.id_0245, this.id_0246, this.id_0238, 7.0F, Cls_691.all(6.0F), var3);
        Cls_074.id_0244(var1.getContext(), this.id_0233, this.id_0245, this.id_0246, this.id_0238);
        var1.drawCenteredText(Cls_295.id_2372.id_1295(7.0F), this.id_2333, this.id_0233 + this.id_0246 / 2.0F, this.id_0245 + 7.0F, Cls_312.id_2373());
        var1.drawTexture(Moondlc.id("icons/colorpicker/pipette.png"), this.id_0233 + 7.0F, this.id_0245 + 6.0F, 8.0F, 8.0F);
        if (Cls_066.id_1360(this.id_0233 + 7.0F, this.id_0245 + 6.0F, 8.0, 8.0, var1.getMouseX(), var1.getMouseY())) {
            Cls_636.id_0015(Cls_224.id_1101);
        }

        var1.drawRoundedRect(this.id_0233 + this.id_0246 - 15.0F, this.id_0245 + 5.0F, 10.0F, 10.0F, Cls_691.all(5.0F), Cls_312.Cls_100());
        var1.drawTexture(Moondlc.id("icons/colorpicker/xmark.png"), this.id_0233 + this.id_0246 - 15.0F, this.id_0245 + 5.0F, 10.0F, 10.0F);
        if (Cls_066.id_1360(this.id_0233 + this.id_0246 - 15.0F, this.id_0245 + 5.0F, 10.0, 10.0, var1.getMouseX(), var1.getMouseY())) {
            Cls_636.id_0015(Cls_224.id_1101);
        }

        var1.drawRoundedTexture(Moondlc.id("textures/hue.png"), this.id_0233 + this.id_0246 - 18.0F, this.id_0245 + 20.0F, 12.0F, 70.0F, Cls_691.all(4.0F));
        var1.drawRoundedRect(this.id_0233 + this.id_0246 - 16.0F, this.id_0245 + 22.0F + 64.0F * this.id_2344.id_0228(), 8.0F, 2.0F, Cls_691.all(0.2F), Cls_312.id_1988);
        if (Cls_066.id_1361(this.id_0233 + this.id_0246 - 18.0F, this.id_0245 + 20.0F, 12.0, 70.0, var1) || this.id_2340) {
            Cls_636.id_0015(Cls_224.id_2374);
        }

        var1.drawRoundedRect(this.id_0233 + 6.0F, this.id_0245 + 20.0F, 114.0F, 70.0F, Cls_691.all(4.0F), Cls_080.id_1609(this.id_2331.id_2375(), Cls_312.Cls_099, Cls_312.id_1988, Cls_312.Cls_099));
        var1.drawRoundedRect(
            this.id_0233 + 6.0F + 114.0F * this.id_2346.id_0228() - 3.5F, this.id_0245 + 20.0F + 70.0F * this.id_2347.id_0228() - 3.5F, 7.0F, 7.0F, Cls_691.all(2.5F), Cls_312.id_1988
        );
        var1.drawRoundedRect(this.id_0233 + 7.0F + 114.0F * this.id_2346.id_0228() - 3.5F, this.id_0245 + 21.0F + 70.0F * this.id_2347.id_0228() - 3.5F, 5.0F, 5.0F, Cls_691.all(1.5F), var4);
        if (Cls_066.id_1361(this.id_0233 + 6.0F, this.id_0245 + 20.0F, 114.0, 70.0, var1) || this.id_2341) {
            Cls_636.id_0015(Cls_224.id_2376);
        }

        if (this.id_2343) {
            var1.drawText(Cls_295.id_2372.id_1295(5.0F), Cls_681.id_1398("colorpicker.opacity").toUpperCase(), this.id_0233 + 6.0F, this.id_0245 + 95.0F, Cls_312.id_2373().id_0249(191.25F));
            var1.drawRoundedTexture(Moondlc.id("textures/empty.png"), this.id_0233 + 6.0F, this.id_0245 + 102.0F, 100.0F, 12.0F, Cls_691.all(5.0F));
            var1.drawRoundedRect(this.id_0233 + 6.0F - 0.5F, this.id_0245 + 102.0F - 0.5F, 101.0F, 13.0F, Cls_691.all(5.0F), new Cls_553(var4.id_0249(0.0F), var4));
            var1.drawRoundedRect(this.id_0233 + this.id_0246 - 32.0F, this.id_0245 + 102.0F, 26.0F, 12.0F, Cls_691.all(2.0F), Cls_312.Cls_100().id_0249(255.0F));
            var1.drawCenteredText(Cls_295.id_2372.id_1295(6.0F), (int)(this.id_2350 * 100.0F) + "%", this.id_0233 + this.id_0246 - 32.0F + 13.0F, this.id_0245 + 106.0F, Cls_312.id_2373());
            var1.drawRoundedBorder(this.id_0233 + 7.0F + 88.0F * this.id_2348.id_0228(), this.id_0245 + 103.0F, 10.0F, 10.0F, 0.5F, Cls_691.all(4.0F), Cls_312.id_1988);
            var1.drawRoundedRect(this.id_0233 + 8.0F + 88.0F * this.id_2348.id_0228(), this.id_0245 + 104.0F, 8.0F, 8.0F, Cls_691.all(3.0F), this.id_2360());
            if (Cls_066.id_1361(this.id_0233 + 6.0F, this.id_0245 + 102.0F, 100.0, 12.0, var1) || this.id_2342) {
                Cls_636.id_0015(Cls_224.id_2377);
            }
        }

        var1.drawRoundedRect(this.id_0233 + 6.0F, this.id_0245 + this.id_0238 - 36.0F, 29.0F, 29.0F, Cls_691.all(5.0F), this.id_2360());
        float var5 = 0.0F;
        float var6 = 0.0F;

        for (id_1786 var8 : id_2351) {
            var8.id_2378.id_0240(var8.id_2357);
            var8.id_2379.id_0240(var8.id_2359.id_2353() == this.id_1632 && var8.id_2359.id_2355() == this.id_2349 && var8.id_2359.id_2354() == this.id_1500);
            if (var8.id_2379.id_0228() > 0.0F) {
                float var9 = var8.id_2379.id_0228();
                var1.drawRoundedRect(
                    this.id_0233 + 45.0F + var5, this.id_0245 + this.id_0238 - 36.0F + var6, 11.0F, 11.0F, Cls_691.all(4.5F), var8.id_2359.id_0249(255.0F * var8.id_2378.id_0228())
                );
                var1.drawRoundedBorder(
                    this.id_0233 + 45.0F + var5 - 1.0F + 2.0F * var9,
                    this.id_0245 + this.id_0238 - 36.0F + var6 - 1.0F + 2.0F * var9,
                    13.0F - 4.0F * var9,
                    13.0F - 4.0F * var9,
                    0.5F,
                    Cls_691.all(6.5F - 2.0F * var9),
                    Cls_312.id_1988.id_0249(255.0F * var8.id_2378.id_0228() * var8.id_2379.id_0228())
                );
            } else {
                var1.drawRoundedRect(
                    this.id_0233 + 45.0F + var5, this.id_0245 + this.id_0238 - 36.0F + var6, 11.0F, 11.0F, Cls_691.all(4.5F), var8.id_2359.id_0249(255.0F * var8.id_2378.id_0228())
                );
            }

            if (Cls_066.id_1361(this.id_0233 + 45.0F + var5, this.id_0245 + this.id_0238 - 36.0F + var6, 11.0, 11.0, var1)) {
                Cls_636.id_0015(Cls_224.id_1101);
            }

            var5 += 20.0F * var8.id_2378.id_0228();
            if (45.0F + var5 > this.id_0246) {
                var5 = 0.0F;
                var6 += 18.0F * var8.id_2378.id_0228();
            }
        }

        if (id_2351.size() < 10) {
            var1.drawRoundedRect(this.id_0233 + 45.0F + var5, this.id_0245 + this.id_0238 - 36.0F + var6, 11.0F, 11.0F, Cls_691.all(4.5F), Cls_312.Cls_100());
            var1.drawTexture(Moondlc.id("icons/colorpicker/plus.png"), this.id_0233 + 45.0F + var5, this.id_0245 + this.id_0238 - 36.0F + var6, 11.0F, 11.0F);
            if (Cls_066.id_1361(this.id_0233 + 45.0F + var5, this.id_0245 + this.id_0238 - 36.0F + var6, 11.0, 11.0, var1)) {
                Cls_636.id_0015(Cls_224.id_1101);
            }
        }

        Cls_074.id_0258();
        Cls_653.id_0257(var1.getContext());
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        if (this.id_2330.id_0228() > 0.0F) {
            Cls_735 var10 = new Cls_735(var1.getMouseX(), var1.getMouseY() + 10, 45.0F + Cls_295.id_1294.id_1295(6.0F).id_0234(Cls_681.id_1398("colorpicker.click_to_sample")), 30.0F);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, Math.min(1.0F, this.id_2330.id_0228()));
            Cls_653.id_2367(var1.getContext(), var10.id_1363() + var10.id_1364() / 2.0F, var10.AutoWebModule() + var10.id_1365() / 2.0F, 0.5F + this.id_2330.id_0228() * 0.5F);
            var1.drawBlurredRect(var10.id_1363(), var10.AutoWebModule(), var10.id_1364(), var10.id_1365(), 45.0F, 7.0F, Cls_691.all(6.0F), Cls_349.Cls_121.id_0249(255.0F * this.id_2330.id_0228()));
            var1.drawSquircle(var10.id_1363(), var10.AutoWebModule(), var10.id_1364(), var10.id_1365(), 7.0F, Cls_691.all(6.0F), Cls_312.id_2365().id_0249(255.0F * (var2 ? 0.8F : 0.7F)));
            Cls_349 var11 = Cls_349.id_2361((float)(var1.getMouseX() * id_1358.id_1359()), (float)(mc.method_22683().method_4502() - var1.getMouseY() * id_1358.id_1359()));
            var1.drawRoundedRect(var10.id_1363() + 5.0F, var10.AutoWebModule() + 5.0F, var10.id_1365() - 10.0F, var10.id_1365() - 10.0F, Cls_691.all(5.0F), var11);
            var1.drawTexture(Moondlc.id("icons/colorpicker/click.png"), var10.id_1363() + var10.id_1365(), var10.AutoWebModule() + 16.0F, 6.0F, 6.0F);
            var1.drawText(
                Cls_295.id_1294.id_1295(6.0F),
                String.format("RGB %s %s %s", (int)var11.id_0349(), (int)var11.id_0325(), (int)var11.id_0352()),
                var10.id_1363() + var10.id_1365(),
                var10.AutoWebModule() + 8.0F,
                Cls_312.id_2373()
            );
            var1.drawText(Cls_295.id_1294.id_1295(6.0F), Cls_681.id_1398("colorpicker.click_to_sample"), var10.id_1363() + var10.id_1365() + 8.0F, var10.AutoWebModule() + 17.0F, Cls_312.id_2373().id_0249(200.0F));
            Cls_653.id_0257(var1.getContext());
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        }
    }

    public boolean id_2380() {
        return this.id_2336;
    }

    public Cls_349 id_2360() {
        this.id_2332.id_2356(Cls_349.id_0686(this.id_1632, this.id_1500, this.id_2349).id_0249(this.id_2343 ? 255.0F * this.id_2350 : 255.0F));
        return this.id_2332.id_2375();
    }

    public String id_2381() {
        return this.id_2333;
    }

    public void id_2382(boolean var1) {
        this.id_2334 = var1;
    }

    public boolean id_2383() {
        return this.id_2337;
    }

    public boolean id_2384() {
        return this.id_2334;
    }

    @Override
    public void Cls_125(int var1, int var2, int var3) {
        if (class_437.method_25438(var1)) {
            mc.field_1774.method_1455(this.id_2360().id_2385());
        } else if (class_437.method_25437(var1)) {
            String var4 = mc.field_1774.method_1460();

            try {
                this.Cls_255(Cls_349.id_2386(var4));
            } catch (Exception var6) {
            }
        }

        super.Cls_125(var1, var2, var3);
    }

    @Override
    public void Cls_373(double var1, double var3, Cls_402 var5) {
        this.id_2336 = false;
        this.id_2341 = false;
        this.id_2340 = false;
        this.id_2342 = false;
    }

    public Cls_740 id_2387() {
        return this.id_2326;
    }

    private static CallSite fbdgkfrw9g1(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.rotateLeft(var4 ^ ls5hg52nrg6ee ^ var1.hashCode() ^ var5 + g5b2dkiduc6 ^ var8 * -281987567 ^ ls5hg52nrg6ee, 10)
                        ^ g5b2dkiduc6
                );
            }

            String[] var9 = pae9q48x3q1ntz(new String(var7));
            int var10 = Integer.parseInt(var9[2]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[0], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[0], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private static String[] pae9q48x3q1ntz(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static boolean id_2362(id_1786 var0) {
        return var0.id_2378.id_0228() == 0.0F && !var0.id_2357;
    }

    public static void id_2388(List var0) {
        id_2351.clear();
        id_2351.addAll(var0);
    }
}
