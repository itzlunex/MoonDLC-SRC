package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;
import net.minecraft.class_1937;
import net.minecraft.class_4587;

public class Cls_543 extends Cls_248 {
    private static final float id_6805 = 20.0F;
    private static final float id_7854 = 7.0F;
    private static final float id_0873 = 11.0F;
    private static final float id_8777 = 7.8F;
    private static final float id_8778 = 3.0F;
    private static final float id_8779 = 4.0F;
    private final Cls_619 id_7618 = new Cls_619("Nether Coords", List.of("Enabled", "Disabled"), "Disabled");
    private final Cls_454 id_6975 = new Cls_454("Widget Size", 0.6F, 1.5F, 0.05F, this.id_1768().getScale(), "%.1f");
    private static final int w87epxs48tj2 = 87910309;
    private static final int p9aexf8u0haqu = 1938226046;

    @Override
    public String getName() {
        return "Moondlc XYZ";
    }

    public Cls_543() {
        super(30.0F, 120.0F);
        this.id_6975.id_1769(v -> this.id_8780((Float)v));
        this.id_1771(this.id_7618);
        this.id_1771(this.id_6975);
    }



    @Override
    public void id_1772(class_4587 var1) {
        if (mc.field_1724 != null && mc.field_1687 != null) {
            float var2 = this.id_1773();
            float var3 = this.id_1775(true, var2);
            if (this.id_0232()) {
                String var4 = String.valueOf((int)Math.floor(mc.field_1724.method_23317()));
                String var5 = String.valueOf((int)Math.floor(mc.field_1724.method_23318()));
                String var6 = String.valueOf((int)Math.floor(mc.field_1724.method_23321()));
                boolean var7 = this.id_7618.id_1782("Enabled");
                boolean var8 = mc.field_1687.method_27983() == class_1937.field_25180;
                int var9 = var8 ? (int)Math.floor(mc.field_1724.method_23317() * 8.0) : (int)Math.floor(mc.field_1724.method_23317() / 8.0);
                int var10 = var8 ? (int)Math.floor(mc.field_1724.method_23321() * 8.0) : (int)Math.floor(mc.field_1724.method_23321() / 8.0);
                String var11 = var7 ? String.format(" [%s %d, %d]", var8 ? "OW:" : "N:", var9, var10) : "";
                float var12 = var7 ? this.Cls_574().id_1795(var11, 7.0F) : 0.0F;
                float var13 = 31.0F + this.id_8781("x", var4) + 4.0F + this.id_8781("y", var5) + 4.0F + this.id_8781("z", var6) + (var7 ? var12 + 3.0F : 0.0F);
                float var14 = this.id_1778(this.id_1768().getX());
                float var15 = this.id_1778(this.id_1768().getY());
                var1.method_22903();
                float var16 = 0.92F + 0.08F * var3;
                var1.method_46416(var14 + var13 / 2.0F, var15 + 10.0F, 0.0F);
                var1.method_22905(var16, var16, 1.0F);
                var1.method_46416(-(var14 + var13 / 2.0F), -(var15 + 10.0F), 0.0F);
                Cls_373.id_4282(var1, var14, var15, var13, 20.0F, var3, 8.0F);
                Cls_373.Cls_550(var1, var14, var15, var13, 20.0F, 8.0F, 0.22F, var3);
                Cls_148 var17 = Cls_121.id_2593;
                float var18 = var17.id_1795("q", 11.0F);
                var17.id_1789(var1, "q", var14 + 7.0F + 5.5F - var18 / 2.0F, var15 + 10.0F - 5.5F + 0.9F, 11.0F, Cls_217.id_1787(Math.round(255.0F * var3)), 0.0F);
                float var19 = var14 + 7.0F + 11.0F + 6.0F;
                var19 = this.id_8782(var1, var19, var15, "x", var4, var3) + 4.0F;
                var19 = this.id_8782(var1, var19, var15, "y", var5, var3) + 4.0F;
                var19 = this.id_8782(var1, var19, var15, "z", var6, var3);
                if (var7) {
                    float var20 = var15 + 10.0F - 4.2000003F;
                    this.Cls_574().id_1789(var1, var11, var19 + 2.0F, var20, 7.0F, Cls_217.id_1787(Math.round(220.0F * var3)), 0.0F);
                }

                var1.method_22909();
                this.id_1768().setWidth(var13);
                this.id_1768().setHeight(20.0F);
            }
        }
    }

    private void id_8780(Float var1) {
        this.id_1768().setScale(var1);
        Cls_133.id_1797().id_1798();
    }

    private float id_8781(String var1, String var2) {
        Cls_148 var3 = this.Cls_574();
        return var3.id_1795(var1, 7.8F) + 3.0F + var3.id_1795(var2, 7.8F);
    }

    private static String[] ihl7o53xs(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private float id_8782(class_4587 var1, float var2, float var3, String var4, String var5, float var6) {
        Cls_148 var7 = this.Cls_574();
        float var8 = var3 + 10.0F - 4.6800003F;
        var7.id_1789(var1, var4, var2, var8, 7.8F, Cls_217.id_1787(Math.round(255.0F * var6)), 0.0F);
        float var9 = var7.id_1795(var4, 7.8F);
        var7.id_1789(var1, var5, var2 + var9 + 3.0F, var8, 7.8F, Cls_373.id_1788(var6), 0.0F);
        return var2 + var9 + 3.0F + var7.id_1795(var5, 7.8F);
    }

    private static CallSite m65n1z8c2(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8]
                        ^ Integer.reverse((var4 ^ w87epxs48tj2 ^ var1.hashCode() ^ var5 + p9aexf8u0haqu + var8 * 260668869) + w87epxs48tj2)
                        ^ p9aexf8u0haqu
                );
            }

            String[] var9 = ihl7o53xs(new String(var7));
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
}
