package us.m0vy.moondlc.m0vyguard;

public enum Cls_423 {
    id_7171,
    id_7172,
    Cls_405,
    id_0806,
    id_5877;

    private static final Cls_423[] id_7173 = $values();

    private static Cls_423[] $values() {
        return new Cls_423[]{id_7171, id_7172, Cls_405, id_0806, id_5877};
    }

    private static String[] haotnlohli4q8(String var0) {
        return var0.split("\u0006\u0010", -1);
    }

    private static String[] o60wp1mclc9(String var0) {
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
