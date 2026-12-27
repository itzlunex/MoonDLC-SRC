package us.m0vy.moondlc.m0vyguard;

public enum Cls_754 {
    id_0119("success", Cls_349.id_2768),
    id_0120("error", Cls_349.id_6164),
    id_3476("info", new Cls_349(234.0F, 179.0F, 8.0F));

    private final String id_6243;
    private final Cls_349 id_10880;
    private static final Cls_754[] id_8301 = $values();

    public String getName() {
        return this.id_6243;
    }

    Cls_754(String var3, Cls_349 var4) {
        this.id_6243 = var3;
        this.id_10880 = var4;
    }

    public static Cls_754 get(String var0) {
        for (Cls_754 var4 : values()) {
            if (var4.getName().equalsIgnoreCase(var0)) {
                return var4;
            }
        }

        return id_3476;
    }

    private static Cls_754[] $values() {
        return new Cls_754[]{id_0119, id_0120, id_3476};
    }

    private static String[] dly15649fpugj7(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public Cls_349 getColor() {
        return this.id_10880;
    }
}
