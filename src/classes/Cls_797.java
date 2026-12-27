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
        if (id_11328()) {
            throw null;
        }

        return id_11327(this.id_0233, this.id_0245, this.id_0246, this.id_0238, var1, var2);
    }

    protected abstract void Cls_332(Cls_128 var1);

    public void id_11329(float var1, float var2) {
        this.id_0233 = var1;
        this.id_0245 = var2;
    }

    public void id_11330() {
    }

    private static String[] h1hue84139(String var0) {
        return var0.split("\u0006\u0011", -1);
    }

    private static boolean id_11327(double var0, double var2, double var4, double var6, double var8, double var10) {
        return Cls_066.id_1351(var0, var2, var4, var6, var8, var10);
    }

    private static boolean id_11328() {
        return Cls_834.id_0025();
    }

    private static int id_11331() {
        return Cls_834.id_0661();
    }

    public boolean id_0262(char var1, int var2) {
        return false;
    }

    public float id_1352() {
        return this.id_0233;
    }

    private static boolean id_9862(double var0, double var2, double var4, double var6, double var8, double var10) {
        return Cls_066.id_1351(var0, var2, var4, var6, var8, var10);
    }

    public boolean id_0231(double var1, double var3) {
        boolean var11 = id_9862(this.id_0233, this.id_0245, this.id_0246, this.id_0238, var1, var3);
        if (id_11331() == 0) {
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
