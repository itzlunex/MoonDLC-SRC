package us.m0vy.moondlc.m0vyguard;

public class Cls_384 extends Cls_395 {
    private boolean id_2095;

    public boolean id_4319() {
        return this.id_2095;
    }

    public void id_4322() {
        this.id_2095 = true;
    }

    private static String[] nuz36x36(String var0) {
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
