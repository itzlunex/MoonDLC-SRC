package us.m0vy.moondlc.m0vyguard;

public enum Cls_801 {
    id_11375,
    Cls_434,
    id_3628,
    id_3625;

    private static final Cls_801[] id_11376 = $values();

    private static Cls_801[] $values() {
        return new Cls_801[]{id_11375, Cls_434, id_3628, id_3625};
    }

    private static String[] b8spto5nlzn(String var0) {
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
