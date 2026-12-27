package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.math.MathHelper;

public final class Cls_179 {
    public float id_3522;
    public float id_3523;
    public float id_0057;
    public float id_2699;
    public final float id_3524;
    public final float id_3525;
    public final boolean id_3526;
    public float id_3527;

    public Cls_179(float var1, float var2, float var3, float var4, float var5, float var6, boolean var7) {
        this.id_3522 = var1;
        this.id_3523 = var2;
        this.id_0057 = var3;
        this.id_2699 = var4;
        this.id_3524 = var5;
        this.id_3525 = var6;
        this.id_3526 = var7;
    }

    private static String[] ez1i00tjqvh(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public boolean id_3528() {
        return this.id_3527 >= this.id_3525;
    }

    public float id_3529() {
        return MathHelper.clamp(this.id_3527 / this.id_3525, 0.0F, 1.0F);
    }

    public void id_3530(float var1) {
        this.id_3527 += var1;
        this.id_3522 = this.id_3522 + this.id_0057 * var1;
        this.id_3523 = this.id_3523 + this.id_2699 * var1;
        this.id_0057 = this.id_0057 * Math.max(0.0F, 1.0F - 3.2F * var1);
        this.id_2699 = this.id_2699 * Math.max(0.0F, 1.0F - 3.2F * var1);
        this.id_2699 += 8.0F * var1;
    }

    public void id_3531(float var1, float var2) {
        this.id_3522 += var1;
        this.id_3523 += var2;
    }
}
