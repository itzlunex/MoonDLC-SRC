package us.m0vy.moondlc.m0vyguard;

public class Cls_687 extends Cls_627 {
    private static Cls_687 id_10285 = new Cls_687();

    public static Cls_687 id_8087() {
        return id_10285;
    }

    private static String[] c9ppld9vvowx8a(String var0) {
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
