package us.m0vy.moondlc.m0vyguard;

public enum Cls_025 {
    id_0863,
    id_0864,
    id_0865;

    private static final Cls_025[] id_0866 = $values();

    private static Cls_025[] $values() {
        return new Cls_025[]{id_0863, id_0864, id_0865};
    }

    private static String[] hahtctdswrojk(String var0) {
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
