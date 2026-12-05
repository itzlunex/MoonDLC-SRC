package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.class_4587;

public class Cls_347 extends Cls_248 {
    private static final float id_3748 = 17.0F;
    private static final float id_6138 = 6.0F;
    private static final float id_4369 = 4.0F;
    private static final float id_6139 = 7.1F;
    private static final float id_1410 = 9.0F;
    private static final float id_6140 = 8.1F;
    private static final float id_2267 = -0.3F;
    private static final float id_6141 = 7.0F;
    private static final float id_6142 = 8.0F;
    private static final float id_6143 = 5.0F;
    private static final String id_0962 = "{";
    private static final float id_6144 = 8.6F;
    private static final float id_6145 = 5.6F;
    private static final float Cls_431 = -0.2F;
    private static final float id_6146 = 3.0F;
    private final Cls_454 id_6147;
    private static final int qqkzsh9 = -131468559;
    private static final int yqp1ofb0r4bp = -2123411096;

    @Override
    public String getName() {
        return "Moondlc Notifications";
    }

    public Cls_347() {
        super(78.0F, 158.0F);
        this.id_1768().setWidth(130.0F);
        this.id_1768().setHeight(95.0F);
        this.id_6147 = new Cls_454("Widget Size", 0.6F, 1.5F, 0.05F, this.id_1768().getScale(), "%.1f");
        this.id_6147.id_1769(v -> this.id_6148((Float)v));
        this.id_1771(this.id_6147);
    }



    private void id_6148(Float var1) {
        this.id_1768().setScale(var1);
        Cls_133.id_1797().id_1798();
    }

    @Override
    public void id_1772(class_4587 var1) {
        if (Cls_321.id_5767.isEmpty()) {
            if (this.Cls_412()) {
                this.id_6149(var1);
            }
        } else {
            float var2 = this.id_1778(this.id_1768().getX());
            float var3 = this.id_1778(this.id_1768().getY());
            float var4 = this.id_6150();
            float var5 = mc.method_22683().method_4486();
            float var6 = var2 + var4 / 2.0F;
            byte var7 = 0;
            if (var6 < var5 * 0.35F) {
                var7 = 0;
            } else if (var6 > var5 * 0.65F) {
                var7 = 2;
            } else {
                var7 = 1;
            }

            float var8 = 0.0F;

            for (Cls_473 var10 : Cls_321.id_5767) {
                if (!var10.id_5770()) {
                    var8 = Math.max(var8, this.id_6151(var10));
                }
            }

            float var22 = Math.max(105.0F, var8);
            this.id_1768().setWidth(var22);
            float var23 = 0.0F;

            for (Cls_473 var12 : Cls_321.id_5767) {
                var12.id_5775.id_1125(1.0, 330L, Cls_381.Cls_368, true);
                var12.id_5775.id_1128();
                if (var12.id_5769()) {
                    var12.id_5776.id_1125(1.0, 280L, Cls_381.id_4355, true);
                    var12.id_5776.id_1128();
                }

                if (var12.id_5770()) {
                    Cls_321.id_5767.remove(var12);
                } else {
                    float var13 = 1.0F - (float)var12.id_5776.id_1127();
                    float var14 = (float)var12.id_5775.id_1127();
                    float var15 = Math.max(0.0F, Math.min(1.0F, var13));
                    if (!(var15 <= 0.01F)) {
                        float var16 = this.id_6151(var12);
                        float var17;
                        if (var7 == 1) {
                            var17 = var2 + (var4 - var16) / 2.0F;
                        } else if (var7 == 2) {
                            var17 = var2 + var4 - var16;
                        } else {
                            var17 = var2;
                        }

                        float var18 = 4.0F;
                        var17 = Math.max(var18, Math.min(var17, var5 - var16 - var18));
                        float var19 = var3 + var23;
                        if (var12.Cls_560.id_1127() == -1.0) {
                            var12.Cls_560.id_0317(var19 - 8.0F);
                        }

                        var12.Cls_560.id_1125(var19, 240L, Cls_381.id_3933, true);
                        var12.Cls_560.id_1128();
                        float var20 = (float)var12.Cls_560.id_1127() - (1.0F - var14) * 5.0F;
                        this.id_6152(var1, var12, var17, var20, var16, var15);
                        var23 += 21.0F;
                    }
                }
            }

            this.id_1768().setHeight(Math.max(17.0F, Math.max(0.0F, var23 - 4.0F)));
        }
    }

    private float id_6153(float var1) {
        return var1 + this.id_6154();
    }

    private void id_6155(class_4587 var1, float var2, float var3, float var4, float var5) {
        Cls_373.id_4282(var1, var2, var3, var4, 17.0F, var5, 6.0F);
        Cls_373.Cls_550(var1, var2, var3, var4, 17.0F, 6.0F, 0.32F, var5);
    }

    private void id_6156(class_4587 var1, float var2, float var3, String var4, String var5, float var6) {
        Cls_148 var7 = this.Cls_574();
        float var8 = var3 + 8.5F - 3.55F - 0.8F;
        Color var9 = Cls_373.id_1788(var6);
        Color var10 = Cls_217.id_1787(Math.round(255.0F * var6));
        if (var4 == null || var4.isEmpty()) {
            var7.id_1789(var1, var5, var2, var8, 7.1F, var9, 0.0F);
        } else if (var5 != null && !var5.isEmpty()) {
            var7.id_1789(var1, var4, var2, var8, 7.1F, var9, 0.0F);
            float var11 = var7.id_1795(var4, 7.1F);
            var7.id_1789(var1, var5, var2 + var11 + 3.0F, var8, 7.1F, var10, 0.0F);
        } else {
            var7.id_1789(var1, var4, var2, var8, 7.1F, var9, 0.0F);
        }
    }

    private float id_6154() {
        return 31.6F;
    }

    private void id_6152(class_4587 var1, Cls_473 var2, float var3, float var4, float var5, float var6) {
        this.id_6155(var1, var3, var4, var5, var6);
        this.id_6157(var1, var3, var4, var6, var2.id_6158, var2.id_4111);
        this.id_6159(var1, var3, var4, var6);
        this.id_6156(var1, this.id_6153(var3), var4, Cls_321.id_5772(var2.id_5777), var2.id_3610, var6);
    }

    private void id_6149(class_4587 var1) {
        float var2 = this.id_1778(this.id_1768().getX());
        float var3 = this.id_1778(this.id_1768().getY());
        float var4 = this.id_6150();
        this.id_6155(var1, var2, var3, var4, 1.0F);
        this.id_6157(var1, var2, var3, 1.0F, Cls_023.id_0861, true);
        this.id_6159(var1, var2, var3, 1.0F);
        float var5 = this.id_6153(var2);
        this.id_6156(var1, var5, var3, "Default", "notify", 1.0F);
        this.id_1768().setWidth(var4);
        this.id_1768().setHeight(17.0F);
    }

    private float id_6151(Cls_473 var1) {
        String var2 = Cls_321.id_5772(var1.id_5777);
        String var3 = var1.id_3610;
        float var4 = 0.0F;
        if (var2 != null && !var2.isEmpty()) {
            var4 += this.Cls_574().id_1795(var2, 7.1F);
            if (var3 != null && !var3.isEmpty()) {
                var4 += 3.0F + this.Cls_574().id_1795(var3, 7.1F);
            }
        } else if (var3 != null && !var3.isEmpty()) {
            var4 += this.Cls_574().id_1795(var3, 7.1F);
        }

        return this.id_6154() + var4 + 8.0F;
    }

    private void id_6157(class_4587 var1, float var2, float var3, float var4, Cls_023 var5, boolean var6) {
        String var7 = var5 == Cls_023.id_0861 ? "i" : "q";
        Cls_148 var8 = this.id_4983();
        float var9 = var8.id_1795(var7, 8.1F);
        float var10 = var2 + 7.0F + 4.5F - var9 / 2.0F;
        float var11 = var3 + 8.5F - 4.05F + -0.3F;
        Color var12 = !var6 && var5 != Cls_023.id_0861 ? new Color(150, 150, 150, Math.round(255.0F * var4)) : Cls_217.id_1787(Math.round(255.0F * var4));
        var8.id_1789(var1, var7, var10, var11, 8.1F, var12, 0.0F);
    }

    private void id_6159(class_4587 var1, float var2, float var3, float var4) {
        Cls_148 var5 = this.id_4983();
        float var6 = var2 + 7.0F + 9.0F + 5.0F - 1.2F;
        float var7 = var3 + 8.5F - 4.3F + -0.2F;
        var5.id_1789(var1, "{", var6, var7, 8.6F, Cls_373.id_5657(0.58F * var4), 0.0F);
    }

    private float id_6150() {
        return this.id_6154() + this.Cls_574().id_1795("Default", 7.1F) + 3.0F + this.Cls_574().id_1795("notify", 7.1F) + 8.0F;
    }

    private static CallSite ixx90utjk9(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(
                    var7[var8] ^ Integer.reverse((var4 ^ qqkzsh9 ^ var1.hashCode() ^ var5 + yqp1ofb0r4bp + var8 * 146436769) + qqkzsh9) ^ yqp1ofb0r4bp
                );
            }

            String[] var9 = qirqif6sf(new String(var7));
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

    private static String[] qirqif6sf(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
