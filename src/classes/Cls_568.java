package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_3532;
import net.minecraft.class_742;

public final class Cls_568 {
    private final float[] id_9127 = new float[17];
    private final float[] id_6578 = new float[17];
    private final float[] id_9128 = new float[17];
    private final float[] id_9129 = new float[17];
    private final float[] id_9130 = new float[17];
    private final float[] id_9131 = new float[17];
    private int id_9132;
    private boolean id_7931;
    private float id_8551;
    public long id_9133;

    public Cls_568(int var1, long var2) {
        this.id_5850(var1);
        this.id_9133 = var2;
    }

    public float id_1939(int var1) {
        float var2 = 0.0F;
        float var3 = 0.0F;
        float var4 = 0.0F;

        if (!Cls_834.id_0021()) {
            id_9135();
        }

        var2 = Cls_483(this.id_8551, this.id_9130[0], this.id_9127[0]);
        var3 = class_3532.method_16439(this.id_8551, this.id_9130[var1], this.id_9127[var1]);
        var4 = Math.min(0.0F, var3 - var2) / 16.0F;
        return var4;
    }

    private static float id_9136(float var0) {
        return class_3532.method_15374(var0);
    }

    private void id_1815() {
        float var1 = 0.0F;
        int var2 = 0;

        var1 = this.id_9127[0];
        var2 = 1;
        while (var2 < 17) {
            if (this.id_9127[var2] > var1) {
                this.id_9127[var2] = var1;
            }

            var2++;
        }
    }

    private boolean id_9139(class_742 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        double var2 = Cls_560(var1) - var1.field_6014;
        double var4 = var1.method_23318() - var1.field_6036;
        double var6 = var1.method_23321() - var1.field_5969;
        return var2 * var2 + var4 * var4 + var6 * var6 > 25.0;
    }

    public void id_9140(float var1, long var2) {
        this.id_8551 = class_3532.method_15363(var1, 0.0F, 1.0F);
        this.id_9133 = var2;
    }

    public void id_9141(class_742 var1, float var2, float var3, float var4) {
        int var5 = var1.field_6012;
        if (var5 != this.id_9132) {
            int var6 = var5 - this.id_9132;
            if (var6 > 0 && var6 <= 5 && !this.id_9139(var1)) {
                System.arraycopy(this.id_9127, 0, this.id_9130, 0, 17);
                System.arraycopy(this.id_6578, 0, this.id_9131, 0, 17);
                double var7 = var1.field_7500 - var1.method_23317();
                double var9 = var1.field_7499 - var1.method_23321();
                float var11 = var1.field_6283 * 0.017453292F;
                double var12 = class_3532.method_15374(var11);
                double var14 = -class_3532.method_15362(var11);
                float var16 = (float)class_3532.method_15350((var1.field_6036 - var1.method_23318()) * 4.0, 0.0, 0.35);
                boolean var17 = var1.method_5715();
                float var18 = var17 && !this.id_7931 ? 0.75F : 0.0F;
                float var19 = var17 && !this.id_7931 ? 0.25F : 0.0F;
                this.id_7931 = var17;
                float var20 = class_3532.method_15363((float)(var7 * var12 + var9 * var14) * 0.55F + var16 + var18, -1.75F, 1.75F);
                double var21 = var1.method_23318() - var1.field_6036;
                double var23 = var21 > 0.0 ? 1.15 : 2.25;
                float var25 = class_3532.method_15363((float)(var21 * var23) + var19, -1.0F, 0.55F);
                this.id_9127[0] = this.id_9127[0] + var20;
                this.id_6578[0] = this.id_6578[0] + var25;
                this.id_9128[0] = this.id_9127[0];
                this.id_9129[0] = this.id_6578[0];
                float var26 = class_3532.method_15363(0.72F - var4 * 0.01F, 0.52F, 0.68F);
                float var27 = Math.max(0.0F, var2) * 0.0035F;
                float var28 = var1.method_5869() ? 0.045F : 0.14F;
                float var29 = var5 * Math.max(0.05F, var3) * 0.16F;
                float var30 = class_3532.method_15363(0.008F + var4 * 5.0E-4F, 0.0095F, 0.018F);

                for (int var31 = 1; var31 < 17; var31++) {
                    float var32 = this.id_9127[var31];
                    float var33 = this.id_6578[var31];
                    float var34 = (var32 - this.id_9128[var31]) * var26;
                    float var35 = (var33 - this.id_9129[var31]) * var26;
                    float var36 = var31 / 16.0F;
                    float var37 = class_3532.method_15374(var29 - var31 * 0.47F) * var27 * (0.25F + var36 * 0.75F);
                    float var38 = this.id_9127[0];
                    float var39 = this.id_6578[0] - var31 * 1.0F;
                    this.id_9128[var31] = var32;
                    this.id_9129[var31] = var33;
                    this.id_9127[var31] = var32 + var34 + (var38 - var32) * var30 - var37;
                    this.id_6578[var31] = var33 + var35 + (var39 - var33) * var30 * 0.5F - var28;
                }

                int var40 = class_3532.method_15340(Math.round(5.0F + var4 * 0.35F), 6, 12);
                float var41 = (float)Math.toRadians(class_3532.method_15363(9.0F - var4 * 0.25F, 4.0F, 8.0F));

                for (int var42 = 0; var42 < var40; var42++) {
                    this.id_9142();
                    this.id_9143(var41);
                    this.id_1815();
                }

                this.id_9144();
                this.id_1815();
                if (!this.id_9145()) {
                    this.id_5850(var5);
                } else {
                    this.id_9132 = var5;
                }
            } else {
                this.id_5850(var5);
            }
        }
    }

    private void id_9142() {
        int var1 = 0;
        int var2 = 0;
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;
        float var6 = 0.0F;
        float var7 = 0.0F;
        float var8 = 0.0F;

        var1 = 1;
        while (!(var1 >= 17)) {
            var2 = var1 - 1;
            var3 = this.id_9127[var1] - this.id_9127[var2];
            var4 = this.id_6578[var1] - this.id_6578[var2];
            var5 = var3 * var3 + var4 * var4;
            if (!(var5 < 1.0E-8F)) {
                var6 = class_3532.method_15355(var5);
                var7 = (var6 - 1.0F) / var6;
                if (var2 != 0) {
                    var8 = var7 * 0.5F;
                    this.id_9127[var2] = this.id_9127[var2] + var3 * var8;
                    this.id_6578[var2] = this.id_6578[var2] + var4 * var8;
                    this.id_9127[var1] = this.id_9127[var1] - var3 * var8;
                    this.id_6578[var1] = this.id_6578[var1] - var4 * var8;
                } else {
                    this.id_9127[var1] = this.id_9127[var1] - var3 * var7;
                    this.id_6578[var1] = this.id_6578[var1] - var4 * var7;
                }
            } else {
                this.id_6578[var1] = this.id_6578[var2] - 1.0F;
            }

            var1++;
        }
    }

    private void id_9143(float var1) {
        int var2 = 0;
        float var3 = 0.0F;
        float var4 = 0.0F;
        float var5 = 0.0F;
        float var6 = 0.0F;

        block1: {
            var2 = 1;
            if (var2 < 16) {
                while (true) {
                    var3 = (float)Math.atan2(this.id_6578[var2] - this.id_6578[var2 - 1], this.id_9127[var2] - this.id_9127[var2 - 1]);
                    var4 = (float)Math.atan2(this.id_6578[var2 + 1] - this.id_6578[var2], this.id_9127[var2 + 1] - this.id_9127[var2]);
                    var5 = class_3532.method_15393((var4 - var3) * 57.295776F)
                        * 0.017453292F;
                    if (!(id_9146(var5) <= var1)) {
                        var6 = var3 + Math.copySign(var1, var5);
                        this.id_9127[var2 + 1] = this.id_9127[var2] + class_3532.method_15362(var6) * 1.0F;
                        this.id_6578[var2 + 1] = this.id_6578[var2] + id_9136(var6) * 1.0F;
                    }

                    var2++;
                    if (!(var2 < 16)) {
                        break block1;
                    }
                }
            }
        }
    }

    private void id_9144() {
        for (int var1 = 1; var1 < 17; var1++) {
            int var2 = var1 - 1;
            float var3 = this.id_9127[var1] - this.id_9127[var2];
            float var4 = this.id_6578[var1] - this.id_6578[var2];
            float var5 = class_3532.method_15355(var3 * var3 + var4 * var4);
            if (var5 < 1.0E-4F) {
                this.id_9127[var1] = this.id_9127[var2];
                this.id_6578[var1] = this.id_6578[var2] - 1.0F;
            } else {
                this.id_9127[var1] = this.id_9127[var2] + var3 / var5 * 1.0F;
                this.id_6578[var1] = this.id_6578[var2] + var4 / var5 * 1.0F;
            }
        }
    }

    private boolean id_9145() {
        int var1 = 0;
        boolean var2 = false;

        var1 = 0;
        loop1:
        while (true) {
            if (var1 >= 17) {
                var2 = true;
            } else if (!Float.isFinite(this.id_9127[var1])) {
                var2 = false;
            } else {
                if (Float.isFinite(this.id_6578[var1])) {
                    var1++;
                    continue loop1;
                }

                var2 = false;
            }

            return var2;
        }
    }

    private void id_5850(int var1) {
        int var2 = 0;
        float var3 = 0.0F;

        var2 = 0;
        while (var2 < (17)) {
            var3 = -var2;
            this.id_9127[var2] = 0.0F;
            this.id_9128[var2] = 0.0F;
            this.id_9130[var2] = 0.0F;
            this.id_6578[var2] = var3;
            this.id_9129[var2] = var3;
            this.id_9131[var2] = var3;
            var2++;
        }
        this.id_9132 = var1;
        this.id_7931 = false;
    }

    private static double Cls_560(class_742 var0) {
        return var0.method_23317();
    }

    private static float id_9146(float var0) {
        return Math.abs(var0);
    }

    public float id_2904(int var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            float var2 = class_3532.method_16439(this.id_8551, this.id_9131[0], this.id_6578[0]);
            float var3 = class_3532.method_16439(this.id_8551, this.id_9131[var1], this.id_6578[var1]);
            return (var2 - var3) / 16.0F;
        }
    }

    private static void id_9135() {
        Cls_834.id_0022();
    }

    private static String[] id_9138(String var0) {
        return var0.split("\u0005\u0010", -1);
    }

    private static float Cls_483(float var0, float var1, float var2) {
        return class_3532.method_16439(var0, var1, var2);
    }
}
