package us.m0vy.moondlc.m0vyguard;

public enum Cls_663 {
    id_0656,
    id_0655,
    id_9985;

    private static final Cls_663[] id_9986 = $values();

    private static Cls_663[] $values() {
        return new Cls_663[]{id_0656, id_0655, id_9985};
    }

    private static String[] zokhqig0z0r53(String var0) {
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
