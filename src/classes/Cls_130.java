package us.m0vy.moondlc.m0vyguard;

public enum Cls_130 {
    id_2671,
    id_0244,
    id_2672,
    id_2673;

    private static final Cls_130[] Cls_144 = $values();

    private static Cls_130[] $values() {
        return new Cls_130[]{id_2671, id_0244, id_2672, id_2673};
    }

    private static String[] cx1as17vs(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String[] g7kmvfnqxgn6(String var0) {
        return var0.split("\u0003\u0018", -1);
    }
}
