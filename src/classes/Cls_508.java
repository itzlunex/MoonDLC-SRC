package us.m0vy.moondlc.m0vyguard;

public class Cls_508 extends Cls_627 {
    private static final Cls_508 id_8484 = new Cls_508();

    public static Cls_508 id_8485() {
        return id_8484;
    }

    private static String[] v25od83s20(String var0) {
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
