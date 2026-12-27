package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Hand;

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
        float var5 = (float)Math.sin(var4 * 3.141592653589793);
        float var6 = var1.id_0036() + this.id_0015 * var5;
        float var7 = Math.max(
            -90.0F, Math.min(Float.intBitsToFloat(Integer.rotateLeft(69943296, 4)), var1.id_0029() + this.id_0016 * var5)
        );
        return new Cls_772(var6, var7);
    }

    public void id_0030(int var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_0009 = Math.max(10, var1);
        if (this.id_0010 == (35) || this.id_0010 < (10)) {
            this.id_0023();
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
            if (mc.player != null && this.id_0014 == 0 && var3 >= 60L) {
                mc.player.swingHand(Hand.MAIN_HAND);
                this.id_0014++;
            }

            if (var3 >= this.id_0013) {
                this.id_0011 = false;
                this.id_0015 = 0.0F;
                this.id_0016 = 0.0F;
            }
        }
    }

    public void id_0041(long var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_0013 = Math.max(100L, var1);
    }

    private void id_0023() {
        int var1 = Math.max(2, this.id_0009 / 5);
        this.id_0010 = this.id_0009
            + (int)((Math.random() - 0.5) * 2.0 * var1);
    }
}
