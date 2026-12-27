package us.m0vy.moondlc.m0vyguard;

public class Cls_473 {
    public String id_5777;
    public String id_3610;
    public boolean id_4111;
    public Cls_023 id_6158;
    public long Cls_131;
    public long Cls_314 = 2000L;
    public Cls_054 id_5775 = new Cls_054();
    public Cls_054 id_5776 = new Cls_054();
    public Cls_054 Cls_560 = new Cls_054();

    public Cls_473(String var1, String var2, boolean var3) {
        this(var1, var2, var3, Cls_023.id_0860);
    }

    public Cls_473(String var1, String var2, boolean var3, Cls_023 var4) {
        this.id_5777 = var1;
        this.id_3610 = var2;
        this.id_4111 = var3;
        this.id_6158 = var4;
        this.Cls_131 = System.currentTimeMillis();
        this.id_5775.id_1135(350L);
        this.id_5776.id_1135(300L);
        this.Cls_560.id_1135(250L);
        this.id_5775.id_0317(0.0);
        this.id_5776.id_0317(0.0);
        this.Cls_560.id_0317(-1.0);
    }

    public boolean id_5769() {
        return System.currentTimeMillis() - this.Cls_131 > this.Cls_314;
    }

    public boolean id_5770() {
        return this.id_5769() && this.id_5776.id_1127() >= 0.95;
    }
}
