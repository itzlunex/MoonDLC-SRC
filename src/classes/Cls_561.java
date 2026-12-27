package us.m0vy.moondlc.m0vyguard;

public enum Cls_561 {
    id_8672,
    id_0662;

    private static final Cls_561[] id_9049 = $values();

    private static Cls_561[] $values() {
        return new Cls_561[]{id_8672, id_0662};
    }

    private static String[] u83pm0ny(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String[] b7r88z4toqlp6k(String var0) {
        return var0.split("\b\u001c", -1);
    }
}
