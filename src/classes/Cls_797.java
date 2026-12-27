package us.m0vy.moondlc.m0vyguard;

public abstract class Cls_797 implements Cls_412 {
    protected float id_0233;
    protected float id_0245;
    protected float id_0246;
    protected float id_0238;

    protected Cls_797(float var1, float var2, float var3, float var4) {
        this.id_0233 = var1;
        this.id_0245 = var2;
        this.id_0246 = var3;
        this.id_0238 = var4;
    }

    protected Cls_797() {
        this(0.0F, 0.0F, 0.0F, 0.0F);
    }

    public void Cls_255(Cls_128 var1) {
    }

    public void id_0230(double var1, double var3, Cls_402 var5) {
    }

    public boolean id_11326(float var1, float var2) {
        if (Cls_834.id_0025()) {
            throw null;
        }

        return Cls_066.id_1351((double)this.id_0233, (double)this.id_0245, (double)this.id_0246, (double)this.id_0238, (double)var1, (double)var2);
    }

    protected abstract void Cls_332(Cls_128 var1);

    public void id_11329(float var1, float var2) {
        this.id_0233 = var1;
        this.id_0245 = var2;
    }

    public void id_11330() {
    }

    public boolean id_0262(char var1, int var2) {
        return false;
    }

    public float id_1352() {
        return this.id_0233;
    }

    public boolean id_0231(double var1, double var3) {
        boolean var11 = Cls_066.id_1351((double)this.id_0233, (double)this.id_0245, (double)this.id_0246, (double)this.id_0238, var1, var3);
        if (Cls_834.id_0661() == 0) {
            var11 = !var11;
        }

        return var11;
    }

    public void id_1005(float var1) {
        this.id_0233 = var1;
    }

    public void id_4707(Cls_128 var1) {
        this.Cls_255(var1);
        this.Cls_332(var1);
    }

    public boolean id_0241(Cls_128 var1) {
        return this.id_11326(var1.getMouseX(), var1.getMouseY());
    }

    public void id_7613(float var1, float var2, float var3, float var4) {
        this.id_0233 = var1;
        this.id_0245 = var2;
        this.id_0246 = var3;
        this.id_0238 = var4;
    }

    public void id_7612(float var1) {
        this.id_0238 = var1;
    }

    public void id_7610(float var1) {
        this.id_0245 = var1;
    }

    public void id_7611(float var1) {
        this.id_0246 = var1;
    }

    public float id_1353() {
        return this.id_0245;
    }

    public float id_1354() {
        return this.id_0246;
    }

    public float id_1355() {
        return this.id_0238;
    }

    public void id_7605(double var1, double var3, double var5, double var7) {
    }

    public void Cls_125(int var1, int var2, int var3) {
    }

    public void Cls_373(double var1, double var3, Cls_402 var5) {
    }
}
