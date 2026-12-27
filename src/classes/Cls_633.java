package us.m0vy.moondlc.m0vyguard;

public class Cls_633 extends Cls_627 {
    private static Cls_633 INSTANCE = new Cls_633();

    public static Cls_633 id_9620() {
        return INSTANCE;
    }

    private static String[] hvopwtf6pbgne(String var0) {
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
