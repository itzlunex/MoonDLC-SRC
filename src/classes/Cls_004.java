package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1268;

public class Cls_004 implements Cls_412 {
    private int id_0008;
    private int id_0009 = 40;
    private int id_0010 = 35;
    private boolean id_0011;
    private long id_0012;
    private long id_0013 = 350L;
    private int id_0014;
    private float id_0015;
    private float id_0016;

    public void id_0020() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_0008 = 0;
        this.id_0011 = false;
        this.id_0014 = 0;
        this.id_0015 = 0.0F;
        this.id_0016 = 0.0F;
        this.id_0023();
    }

    public Cls_772 id_0024(Cls_772 var1) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        if (!this.id_0011) {
            return var1;
        }

        long var2 = System.currentTimeMillis() - this.id_0012;
        float var4 = Math.min(1.0F, (float)var2 / (float)this.id_0013);
        float var5 = (float)id_0026(var4 * 3.141592653589793);
        float var6 = id_0027(var1) + this.id_0015 * var5;
        float var7 = Math.max(
            -90.0F, Math.min(Float.intBitsToFloat(id_0028(69943296, 4)), var1.id_0029() + this.id_0016 * var5)
        );
        return new Cls_772(var6, var7);
    }

    public void id_0030(int var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_0009 = id_0031(10, var1);
        if (this.id_0010 == (35) || this.id_0010 < (10)) {
            id_0032(this);
        }
    }

    public void id_0033() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        this.id_0008++;
    }

    public boolean id_0034() {
        return this.id_0011;
    }

    public void Cls_263() {
        if (!this.id_0011 && this.id_0008 >= this.id_0010) {
            this.id_0011 = true;
            this.id_0012 = System.currentTimeMillis();
            this.id_0008 = 0;
            this.id_0014 = 0;
            this.id_0023();
            float var1 = Math.random() < 0.5 ? -1.0F : 1.0F;
            float var2 = Math.random() < 0.5 ? -1.0F : 1.0F;
            this.id_0015 = var1 * (2.2F + (float)(Math.random() * 2.3));
            this.id_0016 = var2 * (1.2F + (float)(Math.random() * 1.8));
        }

        if (this.id_0011) {
            long var3 = System.currentTimeMillis() - this.id_0012;
            if (mc.field_1724 != null && this.id_0014 == 0 && var3 >= 60L) {
                mc.field_1724.method_6104(class_1268.field_5808);
                this.id_0014++;
            }

            if (var3 >= this.id_0013) {
                this.id_0011 = false;
                this.id_0015 = 0.0F;
                this.id_0016 = 0.0F;
            }
        }
    }

    private static float id_0027(Cls_772 var0) {
        return var0.id_0036();
    }

    private static void id_0038() {
        Cls_834.id_0022();
    }

    public void id_0041(long var1) {
        if (!Cls_834.id_0021()) {
            id_0038();
        }

        this.id_0013 = Math.max(100L, var1);
    }

    private void id_0023() {
        int var1 = id_0042(2, this.id_0009 / 5);
        this.id_0010 = this.id_0009
            + (int)((id_0043() - 0.5) * 2.0 * var1);
    }

    private static int id_0042(int var0, int var1) {
        return Math.max(var0, var1);
    }

    private static double id_0026(double var0) {
        return Math.sin(var0);
    }

    private static int id_0028(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static void id_0032(Cls_004 var0) {
        var0.id_0023();
    }

    private static int id_0031(int var0, int var1) {
        return Math.max(var0, var1);
    }

    private static String[] ptohplye(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static double id_0043() {
        return Math.random();
    }
}
