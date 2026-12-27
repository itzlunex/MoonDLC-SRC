package us.m0vy.moondlc.m0vyguard;

public enum Cls_703 {
    id_5663,
    MultiTaskModule;

    private static final Cls_703[] id_9534 = $values();

    private static Cls_703[] $values() {
        return new Cls_703[]{id_5663, MultiTaskModule};
    }

    private static String[] q0ae9e2t90t(String var0) {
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
