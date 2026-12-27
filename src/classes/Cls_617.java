package us.m0vy.moondlc.m0vyguard;

public class Cls_617 extends Cls_627 {
    private static final Cls_617 FireworkESPModule = new Cls_617();

    public static Cls_617 id_6410() {
        return FireworkESPModule;
    }

    private static String[] tj9w4hhm(String var0) {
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
