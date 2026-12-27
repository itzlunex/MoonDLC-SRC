package us.m0vy.moondlc.m0vyguard;

public class Cls_447 {
    private long id_2144;

    public Cls_447() {
        this.id_0237();
    }

    public boolean Cls_363(long var1) {
        if (id_7794()) {
            throw null;
        } else {
            return System.currentTimeMillis() - var1 >= this.id_2144;
        }
    }

    private static String[] ybp7fcrelll0h(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public void id_0237() {
        this.id_2144 = id_7795();
    }

    private static String[] id_1413(String var0) {
        return var0.split("\u0006\u0011", -1);
    }

    private static long id_7795() {
        return System.currentTimeMillis();
    }

    private static boolean id_7794() {
        return Cls_834.id_0025();
    }

    public long id_7796() {
        return System.currentTimeMillis() - this.id_2144;
    }

    public void id_3862(long var1) {
        this.id_2144 = var1;
    }

    public long id_3041() {
        return this.id_2144;
    }
}
