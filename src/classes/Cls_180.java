package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_7833;

public class Cls_180 extends Cls_797 {
    private static final float id_3532 = 168.0F;
    private static final float id_2715 = 94.0F;
    private static final float id_3533 = 25.0F;
    private static final float id_3534 = 6.0F;
    private static Cls_349 id_3535 = new Cls_349(255.0F, 255.0F, 255.0F, 255.0F);
    private static Cls_349 id_3536 = new Cls_349(255.0F, 255.0F, 255.0F, 255.0F);
    private static Cls_349 id_3537 = new Cls_349(255.0F, 255.0F, 255.0F, 255.0F);
    private static Cls_349 id_3538 = new Cls_349(255.0F, 255.0F, 255.0F, 255.0F);
    private static Cls_349 id_3539 = new Cls_349(255.0F, 255.0F, 255.0F, 255.0F);
    private static Cls_349 id_1162 = new Cls_349(255.0F, 255.0F, 255.0F, 255.0F);
    private static Cls_349 id_3540 = new Cls_349(255.0F, 255.0F, 255.0F, 255.0F);
    private static Cls_349 id_3541 = new Cls_349(255.0F, 255.0F, 255.0F, 255.0F);
    private static Cls_349 id_3542 = new Cls_349(255.0F, 255.0F, 255.0F, 255.0F);
    private static Cls_349 id_3543 = new Cls_349(255.0F, 255.0F, 255.0F, 255.0F);
    private static Cls_349 id_3544 = new Cls_349(255.0F, 255.0F, 255.0F, 255.0F);
    private final Cls_160 id_3545;
    private final Cls_740 id_1184;
    private final Cls_740 id_3546;
    private final Cls_740 id_2987;
    private boolean id_3547 = true;
    private boolean id_3548 = false;
    private boolean id_3549 = false;
    private boolean id_3550 = false;
    private boolean id_3551;
    private float id_2365;
    private float id_3552;
    private static final int vxutw27cga = -929358670;
    private static final int uj7rqo8fx = 17074711;

    public Cls_180(Cls_160 var1, float var2, float var3) {
        this.id_3545 = var1;
        this.id_0233 = var2;
        this.id_0245 = var3;
        this.id_0246 = 168.0F;
        this.id_0238 = 94.0F;
        this.id_1184 = new Cls_740(260L, 0.0F, Cls_546.Cls_367);
        this.id_3546 = new Cls_740(280L, 0.0F, Cls_546.Cls_367);
        this.id_2987 = new Cls_740(220L, var1.id_3015().id_0007() ? 1.0F : 0.0F, Cls_546.Cls_367);
    }



    @Override
    public void id_0230(double var1, double var3, Cls_402 var5) {
        float var6 = this.id_0245 + 9.0F;
        if (Cls_066.id_1351(this.id_0233 + 168.0F - 19.0, var6, 7.0, 7.0, var1, var3)) {
            this.id_3548 = !this.id_3548;
        } else if (Cls_066.id_1351(this.id_0233 + 168.0F - 9.5, var6, 7.0, 7.0, var1, var3)) {
            this.id_3547 = false;
        } else {
            float var7 = this.id_0233 + 168.0F - 44.0F;
            float var8 = this.id_0245 + 7.0F;
            if (Cls_066.id_1351(var7, var8, 20.0, 11.0, var1, var3) && var5 == Cls_402.id_0232) {
                this.id_3545.id_3015().id_3000();
            } else {
                if (!this.id_3548) {
                    float var9 = this.id_0245 + 25.0F + 4.0F;
                    if (Cls_066.id_1351(this.id_0233 + 168.0F - 46.0, var9 + 1.0, 36.0, 13.0, var1, var3)) {
                        this.id_3549 = true;
                        return;
                    }

                    float var10 = var9 + 18.0F;
                    if (Cls_066.id_1351(this.id_0233 + 168.0F - 84.0, var10 + 3.0, 36.0, 13.0, var1, var3)) {
                        this.id_3550 = true;
                        return;
                    }

                    if (Cls_066.id_1351(this.id_0233 + 168.0F - 45.0, var10 + 3.0, 36.0, 13.0, var1, var3)) {
                        this.id_3550 = false;
                        return;
                    }
                }

                if (Cls_066.id_1351(this.id_0233, this.id_0245, 168.0, 25.0, var1, var3)) {
                    this.id_3551 = true;
                    this.id_2365 = (float)(var1 - this.id_0233);
                    this.id_3552 = (float)(var3 - this.id_0245);
                }

                super.id_0230(var1, var3, var5);
            }
        }
    }

    @Override
    protected void Cls_332(Cls_128 var1) {
        boolean var2 = Cls_445.getCurrentScreen() != null;
        Cls_305 var3 = Cls_305.id_3012();
        this.id_1184.id_0252((long)var3.id_3553());
        this.id_1184.id_0240(this.id_3547 && var2);
        this.id_3546.id_0255(this.id_3548 ? 1.0F : 0.0F);
        this.id_2987.id_0240(this.id_3545.id_3015().id_0007());
        if (this.id_3551) {
            this.id_0233 = var1.getMouseX() - this.id_2365;
            this.id_0245 = var1.getMouseY() - this.id_3552;
        }

        float var4 = Math.min(1.0F, this.id_1184.id_0228());
        if (!(var4 <= 0.01F)) {
            float var5 = Cls_478.id_3554(94.0, 25.0, this.id_3546.id_0228());
            this.id_0238 = var5;
            float var6 = this.id_0233;
            float var7 = this.id_0245;
            var1.pushMatrix();
            float var8 = 0.85F + 0.15F * var4;
            if (var3.id_3555() == Cls_703.MultiTaskModule) {
                float var9 = (1.0F - var4) * -18.0F;
                float var10 = (1.0F - var4) * 10.0F;
                var1.method_51448().method_46416(var6 + 84.0F, var7 + var5 / 2.0F, 0.0F);
                var1.method_51448().method_22907(class_7833.field_40716.rotationDegrees(var9));
                var1.method_51448().method_22907(class_7833.field_40714.rotationDegrees(var10));
                var1.method_51448().method_22905(var8, var8, 1.0F);
                var1.method_51448().method_46416(-(var6 + 84.0F), -(var7 + var5 / 2.0F), 0.0F);
            } else {
                Cls_653.id_2367(var1.method_51448(), var6 + 84.0F, var7 + var5 / 2.0F, var8);
            }

            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, var4);
            boolean var33 = Cls_305.id_3012().id_3013();
            Cls_349 var34 = var33 ? new Cls_349(20.0F, 20.0F, 24.0F, 245.0F) : id_3535;
            Cls_349 var11 = var33 ? Cls_312.id_1988 : id_3537;
            Cls_349 var12 = var33 ? new Cls_349(175.0F, 175.0F, 185.0F, 255.0F) : id_3538;
            Cls_349 var13 = var33 ? new Cls_349(38.0F, 38.0F, 44.0F, 255.0F) : id_3536;
            Cls_349 var14 = var33 ? new Cls_349(28.0F, 28.0F, 34.0F, 255.0F) : id_3544;
            Cls_349 var15 = var33 ? new Cls_349(32.0F, 32.0F, 32.0F, 255.0F) : new Cls_349(228.0F, 228.0F, 231.0F, 255.0F);
            var1.drawShadow(var6, var7, 168.0F, var5, 16.0F, Cls_691.all(6.0F), Cls_312.Cls_099.id_0251((var33 ? 0.35F : 0.16F) * var4));
            var1.drawRoundedRect(var6, var7, 168.0F, var5, Cls_691.all(6.0F), var34.id_0251(var4));
            if (!var33) {
                var1.drawRoundedBorder(var6, var7, 168.0F, var5, 0.18F, Cls_691.all(6.0F), var13.id_0251(var4));
            }

            var1.drawText(Cls_295.id_2372.id_1295(8.0F), this.id_3545.id_3015().getName(), var6 + 10.0F, var7 + 8.5F + 1.0F, var11.id_0251(var4));
            float var16 = this.id_2987.id_0228();
            float var17 = var6 + 168.0F - 44.0F;
            float var18 = var7 + 7.0F;
            Cls_349 var19 = Cls_305.id_3012().id_3014(var6);
            Cls_349 var20 = var33 ? new Cls_349(28.0F, 28.0F, 32.0F, 255.0F) : id_3539;
            var1.drawRoundedRect(var17, var18, 20.0F, 11.0F, Cls_691.all(5.5F), var20.id_0248(var19, var16).id_0251(var4));
            float var21 = var17 + 1.0F + 9.0F * var16;
            Cls_349 var22 = var33 ? (var16 > 0.5F ? Cls_312.id_1988 : new Cls_349(12.0F, 12.0F, 12.0F, 255.0F)) : Cls_312.id_1988;
            var1.drawRoundedRect(var21, var18 + 1.0F, 9.0F, 9.0F, Cls_691.all(4.5F), var22.id_0251(var4));
            float var23 = var6 + 168.0F - 19.0F;
            float var24 = var6 + 168.0F - 9.5F;
            float var25 = var7 + 9.0F;
            var1.drawRoundedRect(var23, var25, 7.0F, 7.0F, Cls_691.all(3.5F), id_3540.id_0251(var4));
            var1.drawRoundedRect(var24, var25, 7.0F, 7.0F, Cls_691.all(3.5F), id_3541.id_0251(var4));
            if (Cls_066.id_1361(var23, var25, 7.0, 7.0, var1) || Cls_066.id_1361(var24, var25, 7.0, 7.0, var1)) {
                Cls_636.id_0015(Cls_224.id_1101);
            }

            if (var5 > 27.0F) {
                Cls_074.id_0244(var1.method_51448(), var6, var7 + 25.0F, 168.0F, var5 - 25.0F);
                var1.drawRect(var6, var7 + 25.0F, 168.0F, 0.5F, var13.id_0251(var4));
                int var26 = this.id_3545.id_3015().id_2791();
                String var27 = this.id_3549 ? "Press key..." : (var26 == -1 ? "n/a" : id_3556.id_3557(var26));
                float var28 = var7 + 25.0F + 4.0F;
                var1.drawText(Cls_295.id_1294.id_1295(7.0F), "Keybind", var6 + 10.0F, var28 + 3.0F, var12.id_0251(var4));
                var1.drawRoundedRect(var6 + 168.0F - 46.0F, var28 + 1.0F, 36.0F, 13.0F, Cls_691.all(4.0F), id_3542.id_0251(var4));
                var1.drawCenteredText(Cls_295.id_2372.id_1295(6.5F), var27, var6 + 168.0F - 28.0F, var28 + 3.5F, Cls_312.id_1988.id_0251(var4));
                float var29 = var28 + 18.0F;
                var1.drawRect(var6, var29, 168.0F, 0.5F, var13.id_0251(var4));
                var1.drawText(Cls_295.id_1294.id_1295(7.0F), "Mode", var6 + 10.0F, var29 + 6.0F, var12.id_0251(var4));
                boolean var30 = Cls_066.id_1361(var6 + 168.0F - 84.0, var29 + 3.0, 36.0, 13.0, var1);
                var1.drawRoundedRect(var6 + 168.0F - 84.0F, var29 + 3.0F, 36.0F, 13.0F, Cls_691.all(4.0F), (this.id_3550 ? id_3543 : (var30 ? var15 : var14)).id_0251(var4));
                var1.drawCenteredText(Cls_295.id_2372.id_1295(6.5F), "Hold", var6 + 168.0F - 66.0F, var29 + 5.5F, (this.id_3550 ? Cls_312.id_1988 : var11).id_0251(var4));
                boolean var31 = Cls_066.id_1361(var6 + 168.0F - 45.0, var29 + 3.0, 36.0, 13.0, var1);
                var1.drawRoundedRect(var6 + 168.0F - 45.0F, var29 + 3.0F, 36.0F, 13.0F, Cls_691.all(4.0F), (!this.id_3550 ? id_3543 : (var31 ? var15 : var14)).id_0251(var4));
                var1.drawCenteredText(Cls_295.id_2372.id_1295(6.5F), "Toggle", var6 + 168.0F - 27.0F, var29 + 5.5F, (!this.id_3550 ? Cls_312.id_1988 : var11).id_0251(var4));
                float var32 = var29 + 20.0F;
                var1.drawRect(var6, var32, 168.0F, 0.5F, var13.id_0251(var4));
                var1.drawText(Cls_295.id_1294.id_1295(5.5F), "Middle-click → toggle floatie", var6 + 10.0F, var32 + 5.0F, var12.id_0251(var4));
                Cls_074.id_0258();
            }

            var1.popMatrix();
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        }
    }

    public Cls_740 id_3558() {
        return this.id_1184;
    }

    public boolean id_2205() {
        return this.id_3547;
    }

    public void id_3559(boolean var1) {
        this.id_3547 = var1;
    }

    @Override
    public void Cls_125(int var1, int var2, int var3) {
        if (this.id_3549) {
            this.id_3545.id_3015().id_0942(var1 != 256 && var1 != 261 ? var1 : -1);
            this.id_3549 = false;
        }

        super.Cls_125(var1, var2, var3);
    }

    @Override
    public void Cls_373(double var1, double var3, Cls_402 var5) {
        this.id_3551 = false;
        super.Cls_373(var1, var3, var5);
    }

    public Cls_160 id_3560() {
        return this.id_3545;
    }

    private static CallSite k2clnr14om67v2(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ vxutw27cga ^ var1.hashCode() ^ var5 + uj7rqo8fx + var8 * -1315232417) + vxutw27cga) ^ uj7rqo8fx
                );
            }

            String[] var9 = vb9m5ixlr(new String(var7));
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

    private static String[] vb9m5ixlr(String var0) {
        return var0.split("\u0007\u0012", -1);
    }
}
