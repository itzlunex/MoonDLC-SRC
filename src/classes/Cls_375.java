package us.m0vy.moondlc.m0vyguard;

public class Cls_375 {
    private boolean id_6427;
    private final String id_6428;
    private final Cls_323 id_6429 = new Cls_323(250L, Cls_086.id_1740);

    public String getName() {
        return this.id_6428;
    }

    public Cls_375(String var1, boolean var2) {
        this.id_6427 = var2;
        this.id_6428 = var1;
    }

    public Cls_375(Cls_329 var1, String var2, boolean var3) {
        this.id_6427 = var3;
        this.id_6428 = var2;
        var1.id_5880.add(this);
    }

    private static String[] d2whduubeyxy(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public void id_5896(boolean var1) {
        this.id_6427 = var1;
    }

    public Cls_323 id_6430() {
        return this.id_6429;
    }

    public static Cls_375 id_6431(String var0, boolean var1) {
        return new Cls_375(var0, var1);
    }

    public boolean Cls_128() {
        return this.id_6427;
    }

    public void id_6053() {
        this.id_6427 = !this.id_6427;
    }

    public static Cls_375 id_6365(String var0) {
        return new Cls_375(var0, true);
    }
}
