package us.m0vy.moondlc.m0vyguard;

public final class Cls_346 {
    public final float id_6133;
    public final float id_3944;
    public final float id_6134;
    public final float Cls_743;
    public final long id_6135;

    public Cls_346(float var1, float var2, float var3, float var4, long var5) {
        this.id_6133 = var1;
        this.id_3944 = var2;
        this.id_6134 = var3;
        this.Cls_743 = var4;
        this.id_6135 = var5;
    }

    public float id_6136(long var1) {
        return (float)(var1 - this.id_6135) / this.Cls_743;
    }

    private static String[] pyr1nica(String var0) {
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
