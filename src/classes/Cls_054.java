package us.m0vy.moondlc.m0vyguard;

public class Cls_054 {
    private long FastBreakModule = 0L;
    private long id_1120 = 0L;
    private double id_1121 = 0.0;
    private double id_1122 = 0.0;
    private double id_1123 = 0.0;
    private Cls_381 id_1124 = Cls_381.Cls_036;

    public Cls_054 id_1125(double var1, long var3, Cls_381 var5, boolean var6) {
        if (!this.id_1126(var6, var1)) {
            this.id_1124 = var5;
            this.id_1120 = var3;
            this.FastBreakModule = System.currentTimeMillis();
            this.id_1121 = this.id_1123;
            this.id_1122 = var1;
        }

        return this;
    }

    public void id_0317(double var1) {
        this.id_1123 = var1;
    }

    public Cls_054 Cls_652(double var1, long var3, Cls_381 var5) {
        return this.id_1125(var1, var3, var5, false);
    }

    public double id_1127() {
        return this.id_1123;
    }

    public boolean id_1128() {
        boolean var1 = this.id_1129();
        if (var1) {
            this.id_1123 = Cls_798.id_1130(this.id_1121, this.id_1122, this.id_1124.apply(this.id_1131()));
        } else {
            this.FastBreakModule = 0L;
            this.id_1123 = this.id_1122;
        }

        return var1;
    }

    public double id_1132() {
        return this.id_1122;
    }

    private double id_1131() {
        return (double)(System.currentTimeMillis() - this.FastBreakModule) / this.id_1120;
    }

    public boolean id_1129() {
        return !this.id_1133();
    }

    public boolean id_1133() {
        return this.id_1131() >= 1.0;
    }

    private boolean id_1126(boolean var1, double var2) {
        return var1 && this.id_1129() && (var2 == this.id_1121 || var2 == this.id_1122 || var2 == this.id_1123);
    }

    public Cls_054 JesusModule(float var1, long var2, Cls_381 var4) {
        return this.id_1125(var1, var2, var4, false);
    }

    public double id_1134() {
        return this.id_1121;
    }

    public void id_1135(long var1) {
        this.id_1120 = var1;
    }

    public void id_1136(Cls_381 var1) {
        this.id_1124 = var1;
    }
}
