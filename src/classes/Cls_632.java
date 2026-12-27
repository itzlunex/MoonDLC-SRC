package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;

public final class Cls_632 {
    public double id_2930;
    public double id_0517;
    public double id_0852;
    public double id_2929;
    public double id_2931;
    public double id_2932;
    public double id_7446;
    public double id_9608;
    public double id_9470;
    public float id_2935;
    public final float id_9609;
    public final int id_9610;
    public final long id_9611;
    public final HitParticlesModule id_6395;

    public Cls_632(HitParticlesModule var1, double var2, double var4, double var6, double var8, double var10, double var12, float var14, float var15, int var16) {
        this.id_6395 = var1;
        this.id_2930 = var2;
        this.id_0517 = var4;
        this.id_0852 = var6;
        this.id_2929 = var2;
        this.id_2931 = var4;
        this.id_2932 = var6;
        this.id_7446 = var8;
        this.id_9608 = var10;
        this.id_9470 = var12;
        this.id_2935 = var14;
        this.id_9609 = var15;
        this.id_9610 = var16;
        this.id_9611 = System.currentTimeMillis();
    }

    private static int id_6761(float var0) {
        return Math.round(var0);
    }

    public Color id_2933(float var1) {
        Color var2 = this.id_6395.id_2915.id_0179()
            ? id_9613(
                (float)(
                        (
                                System.currentTimeMillis() / (12L)
                                    + this.id_9610 * (14L)
                            )
                            % (360L)
                    )
                    / 360.0F,
                0.7F,
                1.0F
            )
            : new Color(this.id_6395.id_2908.id_0337().Cls_623(), true);
        return new Color(var2.getRed(), id_9614(var2), var2.getBlue(), Math.max(0, Math.min(255, id_6761(var2.getAlpha() * var1))));
    }

    public float Cls_789() {
        long var1 = System.currentTimeMillis() - this.id_9611;
        long var3 = Math.max(1L, Math.round(this.id_6395.id_2911.id_0175() * 1000.0F));
        float var5 = Math.min(1.0F, (float)var1 / (float)var3);
        return (float)Math.pow(Math.max(0.0F, 1.0F - var5), this.id_6395.id_2914.id_0175());
    }

    private static int id_9614(Color var0) {
        return var0.getGreen();
    }

    private static String[] t46erxefub5(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public boolean id_2925() {
        this.id_2929 = this.id_2930;
        this.id_2931 = this.id_0517;
        this.id_2932 = this.id_0852;
        this.id_2930 = this.id_2930 + this.id_7446;
        this.id_0517 = this.id_0517 + this.id_9608;
        this.id_0852 = this.id_0852 + this.id_9470;
        this.id_9608 = this.id_9608 - this.id_6395.id_2913.id_0175();
        this.id_7446 *= 0.98;
        this.id_9608 *= 0.98;
        this.id_9470 *= 0.98;
        this.id_2935 = this.id_2935 + this.id_9609 * 0.05F;
        return System.currentTimeMillis() - this.id_9611 >= Math.round(this.id_6395.id_2911.id_0175() * 1000.0F);
    }

    private static Color id_9613(float var0, float var1, float var2) {
        return Color.getHSBColor(var0, var1, var2);
    }
}
