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
        return id_9355(this.Cls_803) != null ? (Float)this.Cls_803.id_4105() : 1.0F;
    }

    public void id_6894(float var1, Cls_084 var2, Cls_005 var3, int var4) {
        this.Cls_803.id_6729(new Cls_007(var4, id_9357(var2), var3, var1));
    }

    private static int id_9357(Cls_084 var0) {
        return var0.getPriority();
    }

    private static Object id_9355(Cls_389 var0) {
        return var0.id_4105();
    }

    private static String[] ffyn4gjeuq00fv(String var0) {
        return var0.split("\u0003\u0010", -1);
    }

    private static String[] id_7359(String var0) {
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
