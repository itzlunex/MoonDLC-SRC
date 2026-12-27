package us.m0vy.moondlc.m0vyguard;

public enum Cls_750 {
    id_4796("Combat", "0"),
    id_8500("Movement", "1"),
    id_8501("Player", "2"),
    id_2421("Render", "3"),
    id_8499("Misc", "4"),
    id_10831("Themes", "G"),
    id_10207("Configs", "5"),
    id_7914("Friends", "2");

    private final String id_10832;
    private final String id_2138;
    private static final Cls_750[] id_10833 = $values$();

    public String getName() {
        return this.id_10832;
    }

    Cls_750(String var3, String var4) {
        this.id_10832 = var3;
        this.id_2138 = var4;
    }

    private static Cls_750[] $values() {
        Cls_750[] var2 = new Cls_750[8];
        var2[0] = id_4796;
        var2[1] = id_8500;
        var2[2] = id_8501;
        var2[3] = id_2421;
        var2[4] = id_8499;
        var2[5] = id_10831;
        var2[6] = id_10207;
        var2[7] = id_7914;
        return var2;
    }

    private static String[] gpbqwmmu8ledoz(String var0) {
        return var0.split("\u0005\u0013", -1);
    }

    private static String[] hgw0gt9q(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static Cls_750[] $values$() {
        Cls_750[] var3 = new Cls_750[8];
        var3[0] = id_4796;
        var3[1] = id_8500;
        var3[2] = id_8501;
        var3[3] = id_2421;
        var3[4] = id_8499;
        var3[5] = id_10831;
        var3[6] = id_10207;
        var3[7] = id_7914;
        return var3;
    }

    public String getIcon() {
        return this.id_2138;
    }
}
