package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1713;
import net.minecraft.class_1799;
import net.minecraft.class_332;
import net.minecraft.class_4587;

public class Cls_390 extends Cls_248 {
    private static final int id_6733 = 9;
    private static final int id_1487 = 36;
    private static final float id_6675 = 125.0F;
    private static final float id_6734 = 16.0F;
    private static final float id_5907 = 11.0F;
    private static final float id_6735 = 13.0F;
    private static final float id_6736 = 0.5F;
    private static final float id_6737 = 4.0F;
    private final List id_6738 = new ArrayList();
    private final List id_6739 = new ArrayList();
    private float id_0499 = 1.0F;
    private float Cls_033 = 1.0F;
    private boolean id_6740 = false;
    private int Cls_836 = -1;
    private class_1799 id_1638 = class_1799.field_8037;
    private final Cls_619 id_6741 = new Cls_619("Show Header", List.of("Enabled", "Disabled"), "Enabled");
    private final Cls_619 id_4690 = new Cls_619("Emotka", List.of("Right", "Left"), "Right");
    private final Cls_619 id_6742 = new Cls_619("Interactive", List.of("Enabled", "Disabled"), "Enabled");
    private final Cls_454 id_1312 = new Cls_454("Widget Size", 0.6F, 1.5F, 0.05F, this.id_1768().getScale(), "%.1f");
    private static final int xg62hm5j6w = 1476588967;
    private static final int gtopqlzp = 1222038398;

    @Override
    public String getName() {
        return "Moondlc Inventory";
    }

    public Cls_390() {
        super(35.0F, 175.0F);
        this.id_1312.id_1769(v -> this.id_6743((Float)v));
        this.id_1771(this.id_6741);
        this.id_1771(this.id_4690);
        this.id_1771(this.id_6742);
        this.id_1771(this.id_1312);
        Cls_092.id_1921().id_2266(new Cls_775(v -> this.id_6744((Cls_190)v)));
    }



    private void id_3448(int var1) {
        if (this.id_6742.id_1782("Enabled") && this.Cls_412() && mc.field_1724 != null && mc.field_1761 != null) {
            double var2 = mc.field_1729.method_1603() * mc.method_22683().method_4486() / mc.method_22683().method_4480();
            double var4 = mc.field_1729.method_1604() * mc.method_22683().method_4502() / mc.method_22683().method_4507();
            float var6 = this.id_1768().getScale();
            double var7 = var2;
            double var9 = var4;
            if (var6 != 0.0F) {
                var7 = this.id_1768().getX() + (var2 - this.id_1768().getX()) / var6;
                var9 = this.id_1768().getY() + (var4 - this.id_1768().getY()) / var6;
            }

            float var11 = this.id_1778(this.id_1768().getX());
            float var12 = this.id_1778(this.id_1768().getY());
            float var13 = (var12 + 4.0F) * (1.0F - this.id_0499) + (var12 + 18.5F) * this.id_0499;

            for (int var14 = 0; var14 < 27; var14++) {
                int var15 = var14 % 9;
                int var16 = var14 / 9;
                float var17 = var11 + 4.0F + var15 * 13.0F;
                float var18 = var13 + var16 * 13.0F;
                if (Cls_009.id_0290((float)var7, (float)var9, var17, var18, 13.0F, 13.0F)) {
                    class_1799 var19 = mc.field_1724.method_31548().method_5438(9 + var14);
                    if (var1 == 0 && !var19.method_7960()) {
                        this.id_6740 = true;
                        this.Cls_836 = var14;
                        this.id_1638 = var19.method_7972();
                    } else if (var1 == 1) {
                        int var20 = 9 + var14;
                        mc.field_1761.method_2906(mc.field_1724.field_7498.field_7763, var20, 1, class_1713.field_7790, mc.field_1724);
                    }

                    return;
                }
            }
        }
    }

    private void id_6744(Cls_190 var1) {
        if (var1.mouse() && (var1.key() == 0 || var1.key() == 1)) {
            if (var1.action() == 1) {
                this.id_3448(var1.key());
            } else if (var1.action() == 0) {
                this.id_6745(var1.key());
            }
        }
    }

    private void id_2013() {
        this.id_6738.clear();
        if (mc.field_1724 != null) {
            for (int var1 = 9; var1 < 36; var1++) {
                this.id_6738.add(mc.field_1724.method_31548().method_5438(var1));
            }
        }
    }

    @Override
    public void id_1772(Cls_822 var1) {
        this.id_5473(var1.matrixStack(), () -> this.Cls_682(var1));
    }

    @Override
    public void id_1772(class_4587 var1) {
    }

    private boolean id_2227(List<class_1799> var1) {
        if (this.Cls_412()) {
            return true;
        }

        for (class_1799 var3 : var1) {
            if (!var3.method_7960()) {
                return true;
            }
        }

        return false;
    }

    private void id_6746(Cls_822 var1) {
        this.id_2013();
        float var2 = this.id_1773();
        boolean var3 = this.id_2227(this.id_6738);
        float var4 = this.id_1775(var3, var2);
        if (var3) {
            this.id_6747(this.id_6738, this.id_6739);
        } else if (!this.id_0232()) {
            this.id_6739.clear();
            return;
        }

        List var5 = var3 ? this.id_6738 : this.id_6739;
        if (!var5.isEmpty() || this.Cls_412()) {
            this.id_0499 = this.id_1776(this.id_0499, this.id_6741.id_1782("Enabled") ? 1.0F : 0.0F, var2, 12.0F);
            this.Cls_033 = this.id_1776(this.Cls_033, this.id_4690.id_1782("Right") ? 1.0F : 0.0F, var2, 12.0F);
            class_4587 var6 = var1.matrixStack();
            class_332 var7 = var1.context();
            float var8 = this.id_1778(this.id_1768().getX());
            float var9 = this.id_1778(this.id_1768().getY());
            float var10 = 39.0F;
            float var11 = (4.0F + var10 + 4.0F) * (1.0F - this.id_0499) + 60.0F * this.id_0499;
            float var12 = (var9 + 4.0F) * (1.0F - this.id_0499) + (var9 + 18.5F) * this.id_0499;
            double var13 = mc.field_1729.method_1603() * mc.method_22683().method_4486() / mc.method_22683().method_4480();
            double var15 = mc.field_1729.method_1604() * mc.method_22683().method_4502() / mc.method_22683().method_4507();
            float var17 = this.id_1768().getScale();
            double var18 = var13;
            double var20 = var15;
            if (var17 != 0.0F) {
                var18 = this.id_1768().getX() + (var13 - this.id_1768().getX()) / var17;
                var20 = this.id_1768().getY() + (var15 - this.id_1768().getY()) / var17;
            }

            boolean var22 = this.id_6742.id_1782("Enabled") && this.Cls_412();
            boolean var23 = var22 && Cls_009.id_0290((float)var18, (float)var20, var8 + 4.0F, var12, 117.0F, var10);
            Cls_369.dragBlocked = var23 || this.id_6740;
            var6.method_22903();
            float var24 = 0.92F + 0.08F * var4;
            var6.method_46416(var8 + 62.5F, var9 + var11 / 2.0F, 0.0F);
            var6.method_22905(var24, var24, 1.0F);
            var6.method_46416(-(var8 + 62.5F), -(var9 + var11 / 2.0F), 0.0F);
            Cls_373.id_4282(var6, var8, var9, 125.0F, var11, var4, 6.0F);
            if (this.id_0499 > 0.02F) {
                float var25 = var4 * this.id_0499;
                Cls_373.id_0044(var6, var8, var9, 125.0F, 16.0F, Cls_373.id_1780, 0.36F, var25);
                Cls_373.id_1781(var6, var8 + 1.0F, var9 + 16.0F, 123.0F, var25);
                Cls_373.id_1783(var6, var8, var9, 125.0F, "Inventory", "g", Cls_121.id_2593, var25, this.Cls_033);
            }

            float var34 = 117.0F;
            Cls_058.id_1192.id_1790(var6, var8 + 4.0F, var12, var34, var10, 2.5F, new Color(0, 0, 0, Math.round(75.0F * var4)));
            Color var26 = new Color(0, 0, 0, Math.round(45.0F * var4));

            for (int var27 = 1; var27 < 9; var27++) {
                float var28 = var8 + 4.0F + var27 * 13.0F;
                Cls_058.id_1192.id_1790(var6, var28, var12, 0.75F, var10, 0.0F, var26);
            }

            for (int var35 = 1; var35 < 3; var35++) {
                float var37 = var12 + var35 * 13.0F;
                Cls_058.id_1192.id_1790(var6, var8 + 4.0F, var37, var34, 0.75F, 0.0F, var26);
            }

            for (int var36 = 0; var36 < 27; var36++) {
                class_1799 var38 = var36 < var5.size() ? (class_1799)var5.get(var36) : class_1799.field_8037;
                int var29 = var36 % 9;
                int var30 = var36 / 9;
                float var31 = var8 + 4.0F + var29 * 13.0F;
                float var32 = var12 + var30 * 13.0F;
                boolean var33 = var22 && Cls_009.id_0290((float)var18, (float)var20, var31, var32, 13.0F, 13.0F);
                if (var33) {
                    Cls_058.id_1192.id_1790(var6, var31, var32, 13.0F, 13.0F, 1.5F, Cls_217.id_1787(Math.round(55.0F * var4)));
                }

                if (this.id_6740 && this.Cls_836 == var36) {
                    Cls_058.id_1192.id_1790(var6, var31, var32, 13.0F, 13.0F, 1.5F, new Color(0, 0, 0, Math.round(110.0F * var4)));
                    this.id_6748(var7, var38, var31 + 2.5F, var32 + 2.5F, var4 * 0.35F);
                } else {
                    this.id_6748(var7, var38, var31 + 2.5F, var32 + 2.5F, var4);
                }
            }

            if (this.id_6740 && !this.id_1638.method_7960()) {
                this.id_6749(var7, this.id_1638, (float)var18 - 4.0F, (float)var20 - 4.0F);
            }

            var6.method_22909();
            this.id_1768().setWidth(125.0F);
            this.id_1768().setHeight(var11);
        }
    }

    private void Cls_682(Cls_822 var1) {
        this.id_6746(var1);
    }

    private void id_6743(Float var1) {
        this.id_1768().setScale(var1);
        Cls_133.id_1797().id_1798();
    }

    private void id_6748(class_332 var1, class_1799 var2, float var3, float var4, float var5) {
        if (!var2.method_7960()) {
            class_4587 var6 = var1.method_51448();
            var6.method_22903();
            var6.method_46416(var3, var4, 0.0F);
            var6.method_22905(0.5F, 0.5F, 1.0F);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, var5);
            var1.method_51427(var2, 0, 0);
            var1.method_51431(mc.field_1772, var2, 0, 0);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            var6.method_22909();
        }
    }

    private static String[] e1s5afufnx(String var0) {
        return var0.split("\b\u0015", -1);
    }

    private void id_6745(int var1) {
        if (var1 != 0 || !this.id_6740) {
            this.id_6740 = false;
            this.Cls_836 = -1;
            this.id_1638 = class_1799.field_8037;
        } else if (mc.field_1724 != null && mc.field_1761 != null) {
            double var2 = mc.field_1729.method_1603() * mc.method_22683().method_4486() / mc.method_22683().method_4480();
            double var4 = mc.field_1729.method_1604() * mc.method_22683().method_4502() / mc.method_22683().method_4507();
            float var6 = this.id_1768().getScale();
            double var7 = var2;
            double var9 = var4;
            if (var6 != 0.0F) {
                var7 = this.id_1768().getX() + (var2 - this.id_1768().getX()) / var6;
                var9 = this.id_1768().getY() + (var4 - this.id_1768().getY()) / var6;
            }

            float var11 = this.id_1778(this.id_1768().getX());
            float var12 = this.id_1778(this.id_1768().getY());
            float var13 = (var12 + 4.0F) * (1.0F - this.id_0499) + (var12 + 18.5F) * this.id_0499;
            int var14 = -1;

            for (int var15 = 0; var15 < 27; var15++) {
                int var16 = var15 % 9;
                int var17 = var15 / 9;
                float var18 = var11 + 4.0F + var16 * 13.0F;
                float var19 = var13 + var17 * 13.0F;
                if (Cls_009.id_0290((float)var7, (float)var9, var18, var19, 13.0F, 13.0F)) {
                    var14 = var15;
                    break;
                }
            }

            if (var14 != -1 && var14 != this.Cls_836) {
                int var20 = 9 + this.Cls_836;
                int var21 = 9 + var14;
                mc.field_1761.method_2906(mc.field_1724.field_7498.field_7763, var20, 0, class_1713.field_7790, mc.field_1724);
                mc.field_1761.method_2906(mc.field_1724.field_7498.field_7763, var21, 0, class_1713.field_7790, mc.field_1724);
                if (!mc.field_1724.field_7498.method_34255().method_7960()) {
                    mc.field_1761.method_2906(mc.field_1724.field_7498.field_7763, var20, 0, class_1713.field_7790, mc.field_1724);
                }
            }

            this.id_6740 = false;
            this.Cls_836 = -1;
            this.id_1638 = class_1799.field_8037;
        } else {
            this.id_6740 = false;
            this.Cls_836 = -1;
            this.id_1638 = class_1799.field_8037;
        }
    }

    private void id_6747(List<class_1799> var1, List<class_1799> var2) {
        var2.clear();

        for (class_1799 var4 : var1) {
            var2.add(var4.method_7972());
        }
    }

    private void id_6749(class_332 var1, class_1799 var2, float var3, float var4) {
        if (!var2.method_7960()) {
            class_4587 var5 = var1.method_51448();
            var5.method_22903();
            var5.method_46416(var3, var4, 500.0F);
            var5.method_22905(0.575F, 0.575F, 1.0F);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            var1.method_51427(var2, 0, 0);
            var1.method_51431(mc.field_1772, var2, 0, 0);
            var5.method_22909();
        }
    }

    private static CallSite tbpaeicudml(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateLeft(var4 ^ xg62hm5j6w ^ var1.hashCode() ^ var5 + gtopqlzp ^ var8 * -516499627 ^ xg62hm5j6w, 26) ^ gtopqlzp
                );
            }

            String[] var9 = e1s5afufnx(new String(var7));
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
