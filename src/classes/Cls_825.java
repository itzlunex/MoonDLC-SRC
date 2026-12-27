package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;

public final class Cls_825 extends Cls_519 {
    private final Cls_095 id_11613;

    public Cls_825(Cls_095 var1, Cls_015 var2) {
        super(var1.getName(), Cls_730.id_10698(var1.id_1934()), var2::visible);
        this.id_11613 = var1;
    }

    public void id_10704() {
        if (Cls_834.id_0021()) {
            super.id_8524(Cls_730.id_10698(this.id_11613.id_1934()));
            return;
        }

        Cls_834.id_0022();
        throw null;
    }

    private static String[] id_11615(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static int id_5534(Integer var0) {
        return Cls_730.id_10698(var0);
    }

    @Override
    public String id_6886() {
        return id_4971(this.id_6958());
    }

    @Override
    public void id_1210(JsonObject var1) {
    }

    @Override
    public void id_1218(JsonObject var1) {
    }

    @Override
    public void id_8524(int var1) {
        id_5132(this.id_11613, Cls_730.id_2341(var1));
        super.id_8524(var1);
    }

    @Override
    public int id_6958() {
        return id_5534(this.id_11613.id_1934());
    }

    private static String id_4971(int var0) {
        return Cls_322.getKeyName(var0);
    }

    private static void id_5132(Cls_095 var0, int var1) {
        var0.id_0887(var1);
    }
}
