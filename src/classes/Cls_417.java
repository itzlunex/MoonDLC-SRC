package us.m0vy.moondlc.m0vyguard;

public class Cls_417 {
    private final Cls_754 id_7062;
    private final String id_7063;
    private final Cls_447 id_7064 = new Cls_447();
    private final long id_7065;
    private final Cls_740 Cls_559 = new Cls_740(300L, Cls_546.id_7066);
    private final Cls_740 id_7067 = new Cls_740(300L, Cls_546.id_2327);

    public Cls_417(Cls_754 var1, String var2) {
        this.id_7062 = var1;
        this.id_7063 = var2;
        this.id_7065 = 1000L;
    }

    public boolean id_5701() {
        return this.Cls_559.id_0228() == 0.0F && this.id_7064.Cls_363(this.id_7065);
    }

    public void id_5695() {
        this.Cls_559.id_0255(this.id_7064.Cls_363(this.id_7065) ? 0.0F : 1.0F);
    }

    public String TotemAnimationModule() {
        return this.id_7063;
    }

    public Cls_447 id_7068() {
        return this.id_7064;
    }

    public Cls_740 id_7069() {
        return this.id_7067;
    }

    public long id_7070() {
        return this.id_7065;
    }

    private static String[] hnbnzkeuy(String var0) {
        return var0.split("\u0006\u0018", -1);
    }

    public Cls_754 id_7071() {
        return this.id_7062;
    }

    public Cls_740 id_7072() {
        return this.Cls_559;
    }
}
