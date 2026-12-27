package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_3532;

public final class Cls_770 {
    private float id_2810;
    private float id_4636;
    private float id_11152 = Float.intBitsToFloat(2143289344);

    private static float id_4137(float var0, float var1, float var2) {
        return class_3532.method_15363(var0, var1, var2);
    }

    private static void id_11153() {
        Cls_834.id_0022();
    }

    private void id_11154(float var1) {
        block1: {
            if (id_11155(this.id_11152)) {
                if (!(Math.abs(this.id_11152 - var1) > 1.0E-5F)) {
                    break block1;
                }
            }

            this.id_2810 = 0.0F;
            this.id_4636 = 0.0F;
            this.id_11152 = var1;
        }
    }

    public Cls_772 id_0400(Cls_772 var1, Cls_772 var2) {
        if (!Cls_834.id_0021()) {
            id_11153();
        }

        if (var1 != null && var2 != null) {
            float var3 = id_11156(var1.id_0036(), var2.id_0036());
            float var4 = var3 - id_5727(var1);
            float var5 = var2.id_0029() - var1.id_0029();
            float var6 = id_0406.id_2221();
            if (Float.isFinite(var6) && !(var6 <= 1.0E-5F)) {
                this.id_11154(var6);
                float var7 = this.id_5988(var4, var6);
                float var8 = this.id_11157(var5, var6);
                float var9 = id_11158(var1) + var8;
                float var10 = class_3532.method_15363(var9, -90.0F, 90.0F);
                if (var10 != var9) {
                    this.id_4636 = 0.0F;
                }

                return new Cls_772(var1.id_0036() + var7, var10);
            } else {
                this.id_0403();
                return new Cls_772(
                    var1.id_0036() + this.id_3657(var4),
                    id_4137(var1.id_0029() + id_2006(this, var5), -90.0F, 90.0F)
                );
            }
        } else {
            return var2 != null ? var2 : var1;
        }
    }

    private float id_5988(float var1, float var2) {
        float var3 = 0.0F;
        int var4 = 0;
        float var5 = 0.0F;
        float var6 = 0.0F;

        if (Cls_834.id_0025()) {
            throw null;
        }

        if (!Float.isFinite(var1)) {
            this.id_2810 = 0.0F;
            var6 = 0.0F;
        } else {
            var3 = var1 + this.id_2810;
            var4 = Math.round(var3 / var2);
            var5 = var4 * var2;
            this.id_2810 = var3 - var5;
            var6 = var5;
        }

        return var6;
    }

    private static float id_11158(Cls_772 var0) {
        return var0.id_0029();
    }

    private static float id_5727(Cls_772 var0) {
        return var0.id_0036();
    }

    private float id_11157(float var1, float var2) {
        if (!Float.isFinite(var1)) {
            this.id_4636 = 0.0F;
            return 0.0F;
        } else {
            float var3 = var1 + this.id_4636;
            int var4 = Math.round(var3 / var2);
            float var5 = var4 * var2;
            this.id_4636 = var3 - var5;
            return var5;
        }
    }

    private static float id_2006(Cls_770 var0, float var1) {
        return var0.id_3657(var1);
    }

    private static boolean id_11155(float var0) {
        return Float.isFinite(var0);
    }

    private static float id_11156(float var0, float var1) {
        return id_0406.id_0407(var0, var1);
    }

    private float id_3657(float var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        } else {
            return Float.isFinite(var1) ? var1 : 0.0F;
        }
    }

    public void id_0403() {
        this.id_2810 = 0.0F;
        this.id_4636 = 0.0F;
        this.id_11152 = Float.intBitsToFloat(2143289344);
    }
}
