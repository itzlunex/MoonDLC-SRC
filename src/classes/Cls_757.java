package us.m0vy.moondlc.m0vyguard;

public class Cls_757 extends Cls_395 {
    private final int id_5757;
    private final int id_9897;

    public Cls_757(int var1, int var2) {
        this.id_5757 = var1;
        this.id_9897 = var2;
    }

    public int id_2836() {
        return this.id_9897;
    }

    public int id_2835() {
        return this.id_5757;
    }

    private static String[] z52kahhge(String var0) {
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
