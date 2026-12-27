package us.m0vy.moondlc.m0vyguard;

public class Cls_597 {
    private static Cls_597 id_9352 = new Cls_597();
    private final Cls_389 Cls_803 = new Cls_389();

    public Cls_389 id_3401() {
        return this.Cls_803;
    }

    public static Cls_597 id_9354() {
        return id_9352;
    }

    public float id_7764() {
        return this.Cls_803.id_4105() != null ? (Float)this.Cls_803.id_4105() : 1.0F;
    }

    public void id_6894(float var1, Cls_084 var2, Cls_005 var3, int var4) {
        this.Cls_803.id_6729(new Cls_007(var4, var2.getPriority(), var3, var1));
    }
}
