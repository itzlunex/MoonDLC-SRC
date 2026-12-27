package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_3532;

public class Cls_454 extends Cls_093 {
    private final float id_7883;
    private final float id_7884;
    private final float id_7885;
    private final String id_7886;
    private float id_5556;

    public Cls_454(String var1, float var2, float var3, float var4, float var5, String var6) {
        super(var1, class_3532.method_15363(var5, var2, var3));
        this.id_7883 = var2;
        this.id_7884 = var3;
        this.id_7885 = Math.max(0.001F, var4);
        this.id_7886 = var6 != null ? var6 : "%.1f";
        this.id_5556 = this.id_7887();
    }

    public String Cls_581() {
        return this.id_7886;
    }

    @Override
    public String Cls_385() {
        return String.valueOf(this.id_1922);
    }

    public float id_2481(float var1) {
        float var2 = this.id_7887();
        this.id_5556 = this.id_5556 + (var2 - this.id_5556) * class_3532.method_15363(var1 * 16.0F, 0.05F, 1.0F);
        if (Math.abs(var2 - this.id_5556) < 0.001F) {
            this.id_5556 = var2;
        }

        return this.id_5556;
    }

    public String id_5707() {
        return String.format(this.id_7886, this.id_1922);
    }

    @Override
    public void id_1923(String var1) {
        if (var1 != null) {
            try {
                float var2 = Float.parseFloat(var1.trim());
                this.id_1924(class_3532.method_15363(var2, this.id_7883, this.id_7884));
                this.id_5556 = this.id_7887();
            } catch (NumberFormatException var3) {
            }
        }
    }

    public float id_7887() {
        return this.id_7884 <= this.id_7883 ? 0.0F : class_3532.method_15363(((Float)this.id_1922 - this.id_7883) / (this.id_7884 - this.id_7883), 0.0F, 1.0F);
    }

    public float id_7888() {
        return this.id_7885;
    }

    private static String[] d9i31xoweu(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public float id_7889() {
        return this.id_7883;
    }

    public float id_7890() {
        return this.id_7884;
    }

    public void id_6774(float var1) {
        float var2 = this.id_7883 + (this.id_7884 - this.id_7883) * class_3532.method_15363(var1, 0.0F, 1.0F);
        float var3 = Math.round((var2 - this.id_7883) / this.id_7885) * this.id_7885 + this.id_7883;
        this.id_1924(class_3532.method_15363(var3, this.id_7883, this.id_7884));
    }
}
