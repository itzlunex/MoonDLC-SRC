package us.m0vy.moondlc.m0vyguard;

public enum Cls_221 {
    id_4533,
    id_4534;

    private static final Cls_221[] id_4535 = $values();

    private static Cls_221[] $values() {
        return new Cls_221[]{id_4533, id_4534};
    }

    private static String[] xjhw4yg399n6r7(String var0) {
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
