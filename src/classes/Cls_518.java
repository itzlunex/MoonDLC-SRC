package us.m0vy.moondlc.m0vyguard;

public class Cls_518 extends Cls_627 {
    private static Cls_518 id_6340 = new Cls_518();

    private static String[] mxz4lavi(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public static Cls_518 id_8521() {
        return id_6340;
    }
}
