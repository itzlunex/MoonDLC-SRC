package us.m0vy.moondlc.m0vyguard;

public enum Cls_489 {
    id_8334,
    id_8335,
    id_8177,
    id_0106;

    private static final Cls_489[] id_3280 = $values();

    private static Cls_489[] $values() {
        return new Cls_489[]{id_8334, id_8335, id_8177, id_0106};
    }

    private static String[] sapmhj9otroeq(String var0) {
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
