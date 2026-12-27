package us.m0vy.moondlc.m0vyguard;

public class Cls_076 {
    public final boolean id_0273;
    public int id_0274;
    public int id_0275;

    public Cls_076(boolean var1, int var2, int var3) {
        this.id_0273 = var1;
        this.id_0274 = var2;
        this.id_0275 = var3;
    }

    public int id_0222() {
        return Math.max(this.id_0275, this.id_0274);
    }

    public int id_0221() {
        return Math.min(this.id_0275, this.id_0274);
    }

    private static String[] ncfml4aw1y(String var0) {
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
