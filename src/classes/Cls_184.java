package us.m0vy.moondlc.m0vyguard;

public enum Cls_184 {
    id_3562,
    id_2661;

    private static final Cls_184[] id_3563 = $values();

    private static Cls_184[] $values() {
        return new Cls_184[]{id_3562, id_2661};
    }

    private static String[] gxxv180nqc(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String[] lua85wei5(String var0) {
        return var0.split("\u0001\u0016", -1);
    }
}
