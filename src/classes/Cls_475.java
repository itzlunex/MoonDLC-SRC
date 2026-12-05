package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1657;
import net.minecraft.class_4587;

public class Cls_475 extends Cls_248 {
    private static final float id_8217 = 42.0F;
    private static final float id_0129 = 5.0F;
    private static final float id_3626 = 32.0F;
    private final Cls_619 id_1973 = new Cls_619("Show Mobs", List.of("Enabled", "Disabled"), "Disabled");
    private final Cls_454 id_2771 = new Cls_454("Range", 20.0F, 80.0F, 5.0F, 47.0F, "%.0f m");
    private final Cls_454 id_5906 = new Cls_454("Widget Size", 0.6F, 1.5F, 0.05F, this.id_1768().getScale(), "%.1f");
    private static final int njcq8v1 = -1010562301;
    private static final int gkow4cx89zpw = -836555039;

    @Override
    public String getName() {
        return "Moondlc Radar";
    }

    public Cls_475() {
        super(200.0F, 200.0F);
        this.id_5906.id_1769(v -> this.Cls_320((Float)v));
        this.id_1771(this.id_1973);
        this.id_1771(this.id_2771);
        this.id_1771(this.id_5906);
    }



    @Override
    public void id_1772(class_4587 var1) {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            float var2 = this.id_1773();
            float var3 = this.id_1775(true, var2);
            if (this.id_0232()) {
                float var4 = this.id_1778(this.id_1768().getX());
                float var5 = this.id_1778(this.id_1768().getY());
                float var6 = (Float)this.id_2771.id_1926();
                var1.method_22903();
                float var7 = 0.92F + 0.08F * var3;
                var1.method_46416(var4 + 21.0F, var5 + 21.0F, 0.0F);
                var1.method_22905(var7, var7, 1.0F);
                var1.method_46416(-(var4 + 21.0F), -(var5 + 21.0F), 0.0F);
                Cls_373.id_4282(var1, var4, var5, 42.0F, 42.0F, var3, 7.0F);
                Cls_373.Cls_550(var1, var4, var5, 42.0F, 42.0F, 7.0F, 0.18F, var3);
                float var8 = var4 + 5.0F;
                float var9 = var5 + 5.0F;
                float var10 = var8 + 16.0F;
                float var11 = var9 + 16.0F;
                Color var12 = Cls_217.id_1905();
                Color var13 = new Color(var12.getRed(), var12.getGreen(), var12.getBlue(), Math.round(58.0F * var3));
                Cls_058.id_1192.id_1790(var1, var10 - 0.2F, var9 + 2.0F, 0.4F, 28.0F, 0.0F, var13);
                Cls_058.id_1192.id_1790(var1, var8 + 2.0F, var11 - 0.2F, 28.0F, 0.4F, 0.0F, var13);
                Cls_058.id_1192.id_1790(var1, var10 - 1.0F, var11 - 1.0F, 2.0F, 2.0F, 1.0F, Cls_217.id_1787(Math.round(210.0F * var3)));
                float var14 = mc.field_1724.method_36454();

                for (class_1657 var16 : mc.field_1687.method_18456()) {
                    if (var16 != mc.field_1724) {
                        double var17 = var16.method_23317() - mc.field_1724.method_23317();
                        double var19 = var16.method_23321() - mc.field_1724.method_23321();
                        double var21 = Math.sqrt(var17 * var17 + var19 * var19);
                        if (!(var21 > var6)) {
                            double var23 = Math.atan2(var19, var17) - Math.toRadians(var14 + 180.0F);
                            double var25 = var21 / var6 * 12.0;
                            float var27 = (float)(var10 + var25 * Math.cos(var23));
                            float var28 = (float)(var11 + var25 * Math.sin(var23));
                            Color var29 = this.id_8218(var16, var3);
                            Cls_058.id_1192.id_1790(var1, var27 - 1.0F, var28 - 1.0F, 2.0F, 2.0F, 1.0F, var29);
                        }
                    }
                }

                if (this.id_1973.id_1782("Enabled")) {
                    for (class_1297 var32 : mc.field_1687.method_18112()) {
                        if (var32 instanceof class_1308 var33 && var33.method_5805()) {
                            double var18 = var33.method_23317() - mc.field_1724.method_23317();
                            double var20 = var33.method_23321() - mc.field_1724.method_23321();
                            double var22 = Math.sqrt(var18 * var18 + var20 * var20);
                            if (!(var22 > var6)) {
                                double var24 = Math.atan2(var20, var18) - Math.toRadians(var14 + 180.0F);
                                double var26 = var22 / var6 * 12.0;
                                float var34 = (float)(var10 + var26 * Math.cos(var24));
                                float var35 = (float)(var11 + var26 * Math.sin(var24));
                                Color var30 = new Color(255, 170, 0, Math.round(200.0F * var3));
                                Cls_058.id_1192.id_1790(var1, var34 - 0.75F, var35 - 0.75F, 1.5F, 1.5F, 0.75F, var30);
                            }
                        }
                    }
                }

                var1.method_22909();
                this.id_1768().setWidth(42.0F);
                this.id_1768().setHeight(42.0F);
            }
        }
    }

    private Color id_8218(class_1657 var1, float var2) {
        if (Cls_052.id_1118() == var1) {
            return new Color(255, 82, 82, Math.round(255.0F * var2));
        } else {
            return Cls_277.id_0149().id_0150(var1.method_5477().getString())
                ? new Color(94, 255, 69, Math.round(255.0F * var2))
                : new Color(255, 255, 255, Math.round(235.0F * var2));
        }
    }

    private void Cls_320(Float var1) {
        this.id_1768().setScale(var1);
        Cls_133.id_1797().id_1798();
    }

    private static String[] gwr4kwlv(String var0) {
        return var0.split("\u0006\u000e", -1);
    }

    private static CallSite k3zuldb2lgo(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.rotateRight((var4 ^ njcq8v1 ^ var1.hashCode()) + var5 + gkow4cx89zpw + var8 ^ njcq8v1, 10) + gkow4cx89zpw
                );
            }

            String[] var9 = gwr4kwlv(new String(var7));
            int var10 = Integer.parseInt(var9[0]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[3], var11);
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
