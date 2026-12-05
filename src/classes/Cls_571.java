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
import net.minecraft.class_1799;
import net.minecraft.class_2371;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_408;
import net.minecraft.class_4587;

public class Cls_571 extends Cls_248 {
    private static final float id_2244 = 4.0F;
    private static final float id_9181 = 4.0F;
    private static final float id_5532 = 16.0F;
    private static final float id_6052 = 4.0F;
    private static final float id_9182 = 13.0F;
    private final List Cls_315 = new ArrayList();
    private final Cls_619 id_9183 = new Cls_619("Orientation", List.of("Horizontal", "Vertical"), "Horizontal");
    private final Cls_619 id_9184 = new Cls_619("Durability", List.of("Percent", "Bar", "None"), "Percent");
    private final Cls_619 id_9185 = new Cls_619("Show Offhand", List.of("Enabled", "Disabled"), "Disabled");
    private final Cls_454 id_9186 = new Cls_454("Widget Size", 0.6F, 1.5F, 0.05F, this.id_1768().getScale(), "%.1f");
    private static final int idz3at0 = -488045991;
    private static final int kivscwoai2f7h = 1360326689;

    @Override
    public String getName() {
        return "Moondlc Armor";
    }

    public Cls_571() {
        super(260.0F, 210.0F);
        this.id_9186.id_1769(v -> this.id_2858((Float)v));
        this.id_1771(this.id_9183);
        this.id_1771(this.id_9184);
        this.id_1771(this.id_9185);
        this.id_1771(this.id_9186);
    }



    private float id_9187(class_1799 var1) {
        if (!var1.method_7960() && var1.method_7963() && var1.method_7936() > 0) {
            return Math.max(0.0F, Math.min(1.0F, (float)(var1.method_7936() - var1.method_7919()) / var1.method_7936()));
        } else {
            return var1.method_7960() ? 0.0F : 1.0F;
        }
    }

    private void id_8450(Cls_822 var1) {
        if (mc.field_1724 != null) {
            float var2 = this.id_1773();
            boolean var3 = mc.field_1755 instanceof class_408;
            List var4 = this.id_2028(var3);
            boolean var5 = !var4.isEmpty();
            float var6 = this.id_1775(var5, var2);
            if (var5) {
                this.id_1326(var4, this.Cls_315);
            } else if (!this.id_0232()) {
                this.Cls_315.clear();
                return;
            }

            List var7 = var5 ? var4 : this.Cls_315;
            int var8 = Math.max(1, var7.size());
            class_4587 var9 = var1.matrixStack();
            class_332 var10 = var1.context();
            float var11 = this.id_1778(this.id_1768().getX());
            float var12 = this.id_1778(this.id_1768().getY());
            boolean var13 = this.id_9183.id_1782("Vertical");
            float var14 = var13 ? 24.0F : 8.0F + var8 * 16.0F + (var8 - 1.0F) * 4.0F;
            float var15 = var13 ? 8.0F + var8 * 16.0F + (var8 - 1.0F) * 4.0F : 24.0F;
            var9.method_22903();
            float var16 = 0.88F + 0.12F * var6;
            var9.method_46416(var11 + var14 / 2.0F, var12 + var15 / 2.0F, 0.0F);
            var9.method_22905(var16, var16, 1.0F);
            var9.method_46416(-(var11 + var14 / 2.0F), -(var12 + var15 / 2.0F), 0.0F);
            Cls_373.id_4282(var9, var11, var12, var14, var15, var6, 7.0F);
            Cls_373.Cls_550(var9, var11, var12, var14, var15, 7.0F, 0.3F, var6);

            for (int var17 = 0; var17 < var8; var17++) {
                class_1799 var18 = var17 < var7.size() ? (class_1799)var7.get(var17) : class_1799.field_8037;
                float var19 = var13 ? var11 + 4.0F : var11 + 4.0F + var17 * 20.0F;
                float var20 = var13 ? var12 + 4.0F + var17 * 20.0F : var12 + 4.0F;
                float var21 = var19 + 8.0F;
                float var22 = var20 + 8.0F - 0.55F;
                this.id_9128(var9, var19, var20, var6);
                this.id_9188(var10, var18, var21 - 6.5F, var22 - 6.5F, 13.0F, var6);
                if (!var18.method_7960() && var18.method_7963() && var18.method_7936() > 0) {
                    float var23 = this.id_9187(var18);
                    if (this.id_9184.id_1782("Percent")) {
                        int var24 = Math.round(var23 * 100.0F);
                        String var25 = var24 + "%";
                        float var26 = 5.0F;
                        float var27 = var22 - var26 / 2.0F;
                        Cls_121.Cls_028.id_2495(var9, var25, var21 + 0.5F, var27 + 0.5F, var26, new Color(0, 0, 0, Math.round(200.0F * var6)));
                        Cls_121.Cls_028.id_2495(var9, var25, var21, var27, var26, Cls_373.id_1788(var6));
                    } else if (this.id_9184.id_1782("Bar")) {
                        float var29 = 14.0F;
                        float var30 = 1.5F;
                        float var31 = var19 + 1.0F;
                        float var32 = var20 + 16.0F - 2.5F;
                        Cls_058.id_1192.id_1790(var9, var31, var32, var29, var30, 0.5F, new Color(15, 15, 15, Math.round(180.0F * var6)));
                        int var28 = class_3532.method_15369(var23 / 3.0F, 1.0F, 1.0F);
                        Cls_058.id_1192
                            .id_1790(
                                var9,
                                var31,
                                var32,
                                var29 * var23,
                                var30,
                                0.5F,
                                new Color(var28 >> 16 & 0xFF, var28 >> 8 & 0xFF, var28 & 0xFF, Math.round(255.0F * var6))
                            );
                    }
                }
            }

            var9.method_22909();
            this.id_1768().setWidth(var14);
            this.id_1768().setHeight(var15);
        }
    }

    private static CallSite y8wdza9a(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ idz3at0 ^ var1.hashCode() ^ var5 + kivscwoai2f7h + var8 * 1551599545) + idz3at0) ^ kivscwoai2f7h
                );
            }

            String[] var9 = cune8pc3(new String(var7));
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

    private static String[] cune8pc3(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private void id_9188(class_332 var1, class_1799 var2, float var3, float var4, float var5, float var6) {
        if (!var2.method_7960()) {
            class_4587 var7 = var1.method_51448();
            var7.method_22903();
            var7.method_46416(var3, var4, 0.0F);
            var7.method_22905(var5 / 16.0F, var5 / 16.0F, 1.0F);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, var6);
            var1.method_51427(var2, 0, 0);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            var7.method_22909();
        }
    }

    @Override
    public void id_1772(class_4587 var1) {
    }

    @Override
    public void id_1772(Cls_822 var1) {
        this.id_5473(var1.matrixStack(), () -> this.id_5474(var1));
    }

    private void id_2858(Float var1) {
        this.id_1768().setScale(var1);
        Cls_133.id_1797().id_1798();
    }

    private List id_2028(boolean var1) {
        ArrayList var2 = new ArrayList();
        class_2371 var3 = mc.field_1724.method_31548().field_7548;
        boolean var4 = false;

        for (int var5 = var3.size() - 1; var5 >= 0; var5--) {
            class_1799 var6 = (class_1799)var3.get(var5);
            var2.add(var6);
            if (!var6.method_7960()) {
                var4 = true;
            }
        }

        if (this.id_9185.id_1782("Enabled")) {
            class_1799 var7 = mc.field_1724.method_6079();
            var2.add(var7);
            if (!var7.method_7960()) {
                var4 = true;
            }
        }

        int var8 = this.id_9185.id_1782("Enabled") ? 5 : 4;

        while (var1 && var2.size() < var8) {
            var2.add(class_1799.field_8037);
        }

        return !var4 && !var1 ? List.of() : var2;
    }

    private void id_5474(Cls_822 var1) {
        this.id_8450(var1);
    }

    private void id_9128(class_4587 var1, float var2, float var3, float var4) {
        Color var5 = Cls_217.id_1905();
        Cls_058.id_1192.id_1790(var1, var2, var3, 16.0F, 16.0F, 5.0F, new Color(var5.getRed(), var5.getGreen(), var5.getBlue(), Math.round(34.0F * var4)));
        Cls_058.id_1192.id_1790(var1, var2, var3, 16.0F, 16.0F, 4.5F, new Color(0, 0, 0, Math.round(32.0F * var4)));
    }

    private void id_1326(List<class_1799> var1, List<class_1799> var2) {
        var2.clear();

        for (class_1799 var4 : var1) {
            var2.add(var4.method_7972());
        }
    }
}
