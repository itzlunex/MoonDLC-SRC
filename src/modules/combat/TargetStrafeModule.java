package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_304;
import net.minecraft.class_3532;

@ModuleInfo(name = "TargetStrafe", category = ModuleCategory.id_2772, desc = "Strafes around your Aura combat target")
public class TargetStrafeModule extends ModuleBase {
    private final Cls_575 Cls_824 = new Cls_575(this, "Mode");
    private final Cls_743 id_7833 = new Cls_743(this.Cls_824, "Matrix");
    private final Cls_743 id_7834 = new Cls_743(this.Cls_824, "Grim");
    private final Cls_575 id_7835 = new Cls_575(this, "Grim Point", this::id_7836);
    private final Cls_743 id_7837 = new Cls_743(this.id_7835, "Cube");
    private final Cls_743 id_7838 = new Cls_743(this.id_7835, "Center");
    private final Cls_743 id_4143 = new Cls_743(this.id_7835, "Circle");
    private final Cls_575 id_2981 = new Cls_575(this, "Matrix Point", this::Cls_218);
    private final Cls_743 id_3369 = new Cls_743(this.id_2981, "Circle");
    private final Cls_743 id_7839 = new Cls_743(this.id_2981, "Cube");
    private final Cls_575 id_7840 = new Cls_575(this, "Direction");
    private final Cls_743 id_7841 = new Cls_743(this.id_7840, "Clockwise");
    private final Cls_743 id_7842 = new Cls_743(this.id_7840, "Counterclockwise");
    private final Cls_743 id_7843 = new Cls_743(this.id_7840, "Random");
    private final Cls_214 id_7844 = new Cls_214(this, "Auto Jump").id_0305(true);
    private final Cls_214 id_3904 = new Cls_214(this, "Only Key Pressed").id_0305(false);
    private final Cls_214 id_7845 = new Cls_214(this, "In Front Of Target").id_0305(false);
    private final Cls_366 id_7846 = new Cls_366(this, "Grim Radius", this::id_4486)
        .id_0154(0.1F)
        .id_0155(1.5F)
        .id_0156(0.01F)
        .id_0157(0.87F);
    private final Cls_366 id_6050 = new Cls_366(this, "Matrix Radius", this::id_6474)
        .id_0154(0.1F)
        .id_0155(7.0F)
        .id_0156(0.01F)
        .id_0157(2.5F);
    private final Cls_366 Cls_452 = new Cls_366(this, "Matrix Speed", this::id_7847)
        .id_0154(0.1F)
        .id_0155(1.0F)
        .id_0156(0.01F)
        .id_0157(0.3F);
    private int id_0746 = 0;
    private final Cls_255<Cls_517> id_0744 = this::id_7303;
    private final Cls_255<Cls_024> id_7848 = this::id_0202;
    private static final int id_4660 = -134783599;
    private static final int id_7849 = -825708889;

    @Override
    public void nt() {
        this.id_0746 = 0;
    }

    private static boolean id_7851(class_304 var0) {
        return var0.method_1434();
    }

    private static int id_6992() {
        return Cls_834.id_0661();
    }

    private static String[] mfz5ayw2jw(String var0) {
        return var0.split("\u0004\u0019", -1);
    }

    private class_1309 id_7852() {
        return Cls_052.id_1118();
    }

    private class_243[] id_7853(class_243 var1, class_243 var2, double var3) {
        return new class_243[]{
            new class_243(var1.field_1352 - var3, var2.field_1351, var1.field_1350 - var3),
            new class_243(var1.field_1352 - var3, var2.field_1351, var1.field_1350 + var3),
            new class_243(var1.field_1352 + var3, var2.field_1351, var1.field_1350 + var3),
            new class_243(var1.field_1352 + var3, var2.field_1351, var1.field_1350 - var3)
        };
    }

    private static boolean id_7854(class_304 var0) {
        return var0.method_1434();
    }

    private static String id_7855(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1066724678) + var5 ^ id_4660, 18) ^ var2 + id_7849);
        }

        return new String(var4);
    }

    private int id_7856() {
        if (this.id_7842.id_0328()) {
            return -1;
        } else if (this.id_7843.id_0328()) {
            return System.currentTimeMillis() / 3000L % 2L == 0L ? 1 : -1;
        } else {
            return 1;
        }
    }

    private boolean id_7836() {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return !this.id_7834.id_0328();
        }
    }

    private boolean Cls_218() {
        return !this.id_7833.id_0328();
    }

    private void id_0202(Cls_024 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            if (this.id_7833.id_0328()) {
                class_1309 var2 = this.id_7852();
                if (var2 != null
                    && var2.method_5805()
                    && !(mc.field_1724.method_5739(var2) > 6.0)) {
                    if (!this.id_3904.id_0179() || this.id_3877()) {
                        if (this.id_7844.id_0179() && mc.field_1724.method_24828()) {
                            mc.field_1724.method_6043();
                        }

                        class_243 var3 = mc.field_1724.method_19538();
                        class_243 var4 = var2.method_19538();
                        double var5 = this.id_6050.id_0175();
                        int var7 = this.id_7856();
                        double var8 = this.Cls_452.id_0175();
                        if (this.id_7845.id_0179()) {
                            float var22 = var2.method_36454();
                            double var23 = var4.field_1352 - Math.sin(Math.toRadians(var22)) * var5 * var7;
                            double var25 = var4.field_1350 + Math.cos(Math.toRadians(var22)) * var5 * var7;
                            float var15 = (float)Math.toDegrees(Math.atan2(var25 - var3.field_1350, var23 - var3.field_1352))
                                - 90.0F;
                            mc.field_1724
                                .method_18800(
                                    -Math.sin(Math.toRadians(var15)) * var8, mc.field_1724.method_18798().field_1351, Math.cos(Math.toRadians(var15)) * var8
                                );
                        } else {
                            if (this.id_7839.id_0328()) {
                                class_243[] var10 = this.id_7853(var4, var3, var5);
                                if (var3.method_1022(var10[this.id_0746]) < 0.5) {
                                    this.id_0746 = (this.id_0746 + var7 + var10.length) % var10.length;
                                }

                                class_243 var11 = var10[this.id_0746];
                                class_243 var12 = var11.method_1020(var3).method_1029();
                                float var13 = (float)Math.toDegrees(Math.atan2(var12.field_1350, var12.field_1352))
                                    - 90.0F;
                                mc.field_1724
                                    .method_18800(
                                        -Math.sin(Math.toRadians(var13)) * var8,
                                        mc.field_1724.method_18798().field_1351,
                                        Math.cos(Math.toRadians(var13)) * var8
                                    );
                            } else {
                                double var20 = Math.atan2(var3.field_1350 - var4.field_1350, var3.field_1352 - var4.field_1352);
                                var20 += var7 * var8 / Math.max(var3.method_1022(var4), var5);
                                double var24 = var4.field_1352 + var5 * Math.cos(var20);
                                double var14 = var4.field_1350 + var5 * Math.sin(var20);
                                float var16 = (float)Math.toDegrees(Math.atan2(var14 - var3.field_1350, var24 - var3.field_1352))
                                    - 90.0F;
                                mc.field_1724
                                    .method_18800(
                                        -Math.sin(Math.toRadians(var16)) * var8,
                                        mc.field_1724.method_18798().field_1351,
                                        Math.cos(Math.toRadians(var16)) * var8
                                    );
                            }
                        }
                    }
                }
            }
        }
    }

    private boolean id_3877() {
        int var6 = !mc.field_1690.field_1894.method_1434()
                && !id_7851(mc.field_1690.field_1881)
                && !mc.field_1690.field_1913.method_1434()
                && !id_7854(mc.field_1690.field_1849)
            ? 0
            : 1;
        if (id_6992() == 0) {
            var6 ^= 25163;
        }

        return var6 != 0;
    }

    private boolean id_7847() {
        return !this.id_7833.id_0328();
    }

    private void id_7303(Cls_517 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (mc.field_1724 != null && mc.field_1687 != null) {
            if (this.id_7834.id_0328()) {
                class_1309 var2 = this.id_7852();
                if (var2 != null
                    && var2.method_5805()
                    && !(mc.field_1724.method_5739(var2) > 6.0)) {
                    if (!this.id_3904.id_0179() || this.id_3877()) {
                        class_243 var3 = mc.field_1724.method_19538();
                        class_243 var4 = var2.method_19538();
                        double var5 = this.id_7846.id_0175();
                        int var7 = this.id_7856();
                        class_243 var8;
                        if (this.id_7845.id_0179()) {
                            float var9 = var2.method_36454();
                            if (this.id_7838.id_0328()) {
                                var8 = var4.method_1031(-Math.sin(Math.toRadians(var9)) * var5 * var7, 0.0, Math.cos(Math.toRadians(var9)) * var5 * var7);
                            } else {
                                double var10 = Math.cos(System.currentTimeMillis() / 500.0)
                                    * var5
                                    * var7;
                                var8 = var4.method_1031(
                                    -Math.sin(Math.toRadians(var9)) * var5 + Math.cos(Math.toRadians(var9)) * var10,
                                    0.0,
                                    Math.cos(Math.toRadians(var9)) * var5 + Math.sin(Math.toRadians(var9)) * var10
                                );
                            }
                        } else if (this.id_7837.id_0328()) {
                            class_243[] var17 = this.id_7853(var4, var3, var5);
                            if (var3.method_1022(var17[this.id_0746]) < 0.5) {
                                this.id_0746 = (this.id_0746 + var7 + var17.length) % var17.length;
                            }

                            var8 = var17[this.id_0746];
                        } else if (this.id_4143.id_0328()) {
                            double var18 = System.currentTimeMillis() % (3600L)
                                / 3600.0
                                * 4.0
                                * 3.141592653589793;
                            double var11 = var7 > 0 ? var18 : 6.283185307179586 - var18;
                            var8 = new class_243(var4.field_1352 + Math.cos(var11) * var5, var3.field_1351, var4.field_1350 + Math.sin(var11) * var5);
                        } else {
                            var8 = new class_243(var4.field_1352, var3.field_1351, var4.field_1350);
                        }

                        class_243 var19 = var8.method_1020(var3).method_1029();
                        float var20 = (float)Math.toDegrees(Math.atan2(var19.field_1350, var19.field_1352)) - 90.0F;
                        float var21 = class_3532.method_15393(var20 - mc.field_1724.method_36454());
                        float var12 = 0.0F;
                        float var13 = 0.0F;
                        if (var21 >= -22.5F && var21 < 22.5F) {
                            var12 = 1.0F;
                        } else if (var21 >= 22.5F && var21 < 67.5F) {
                            var12 = 1.0F;
                            var13 = -1.0F;
                        } else if (var21 >= 67.5F
                            && var21 < 112.5F) {
                            var13 = -1.0F;
                        } else if (var21 >= 112.5F
                            && var21 < 157.5F) {
                            var12 = -1.0F;
                            var13 = -1.0F;
                        } else if (var21 >= -67.5F && var21 < -22.5F) {
                            var12 = 1.0F;
                            var13 = 1.0F;
                        } else if (var21 >= -112.5F && var21 < -67.5F) {
                            var13 = 1.0F;
                        } else if (var21 >= -157.5F
                            && var21 < -112.5F) {
                            var12 = -1.0F;
                            var13 = 1.0F;
                        } else {
                            var12 = -1.0F;
                        }

                        var1.id_0511(var12);
                        var1.id_0512(var13);
                        if (this.id_7844.id_0179() && mc.field_1724.method_24828()) {
                            var1.id_2188(true);
                        }
                    }
                }
            }
        }
    }

    private boolean id_6474() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return !this.id_7833.id_0328();
        }
    }

    private boolean id_4486() {
        int var4 = !this.id_7834.id_0328() ? 1 : 0;
        if (Cls_834.id_0661() == 0) {
            var4 ^= 9151;
        }

        return var4 != 0;
    }
}
