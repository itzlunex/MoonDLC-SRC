package us.m0vy.moondlc.m0vyguard;

public enum ModuleCategory {
    id_2772,
    id_2773,
    Cls_213,
    id_2774,
    id_2775,
    OTHER;

    private static final ModuleCategory[] Cls_699 = $values();

    private static ModuleCategory[] $values() {
        return new ModuleCategory[]{id_2772, id_2773, Cls_213, id_2774, id_2775};
    }

    private static String[] p9d9w6elr5ax(String var0) {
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
