package us.m0vy.moondlc.m0vyguard;

public enum Cls_433 {
    Cls_457,
    id_7414,
    id_7415;

    private static final Cls_433[] id_5565 = $values();

    private static Cls_433[] $values() {
        return new Cls_433[]{Cls_457, id_7414, id_7415};
    }

    private static String[] sb78cd2hgfl(String var0) {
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
