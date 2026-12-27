package us.m0vy.moondlc.m0vyguard;

public enum Cls_662 {
    id_9983,
    id_9984,
    id_1386;

    private static final Cls_662[] id_1167 = $values();

    private static Cls_662[] $values() {
        return new Cls_662[]{id_9983, id_9984, id_1386};
    }

    private static String[] jqbzqifay(String var0) {
        return var0.split("\u0006\u001a", -1);
    }

    private static String[] vy7tflmpkm(String var0) {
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
