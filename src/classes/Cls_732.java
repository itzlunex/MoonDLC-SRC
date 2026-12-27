package us.m0vy.moondlc.m0vyguard;

public class Cls_732 {
    private boolean id_2262 = false;
    private final Cls_297 id_10710;

    public Cls_732(Cls_297 var1) {
        this.id_10710 = var1;
    }

    public Cls_297 id_3028() {
        return this.id_10710;
    }

    private static String[] bjjo1vapdv6(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public void id_3022(boolean var1) {
        this.id_2262 = (boolean)var1;
    }

    public boolean id_3020() {
        return this.id_2262;
    }
}
