package us.m0vy.moondlc.m0vyguard;

public final class Cls_251 extends Cls_207 {
    private final Cls_208 id_0530;

    public Cls_251(Cls_208 var1, Cls_015 var2) {
        super(var1.getName(), id_5113(var1));
        this.id_0530 = var1;
        this.id_2242(var2::visible);
    }

    private static String[] eil66k3nm1sc(String var0) {
        return var0.split("\b\u0011", -1);
    }

    @Override
    public void id_4144(int var1) {
        if (this.id_0530 != null) {
            id_5114(
                this.id_0530,
                new Cls_349(
                    var1 >> (16) & 255,
                    var1 >> 8 & 255,
                    var1 & (255),
                    var1 >> 24 & 255
                )
            );
        }

        super.id_4144(var1);
    }

    public void id_5115() {
        super.id_2339(id_5116(this.id_0530));
    }

    @Override
    public void id_2339(Cls_259 var1) {
        if (this.id_0530 != null) {
            if (var1 != null) {
                this.id_0530.id_4152(new Cls_349(id_1415(var1), var1.id_4102(), var1.id_5117(), id_5118(var1)));
            }
        }

        super.id_2339(var1);
    }

    private static Cls_259 id_5116(Cls_208 var0) {
        return id_5113(var0);
    }

    private static Cls_259 id_5113(Cls_208 var0) {
        Cls_349 var1 = id_3649(var0);
        return new Cls_259(var1 == null ? -1 : id_3894(var1));
    }

    private static int id_5118(Cls_259 var0) {
        return var0.id_5121();
    }

    private static String[] id_3542(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static Cls_349 id_3649(Cls_208 var0) {
        return var0.id_0337();
    }

    private static int id_1415(Cls_259 var0) {
        return var0.id_4873();
    }

    private static int id_3894(Cls_349 var0) {
        return var0.Cls_623();
    }

    private static void id_5114(Cls_208 var0, Cls_349 var1) {
        var0.id_4152(var1);
    }
}
