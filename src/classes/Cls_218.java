package us.m0vy.moondlc.m0vyguard;

public class Cls_218 implements Cls_715 {
    public final Cls_513 id_4528;

    public Cls_218(Cls_513 var1) {
        this.id_4528 = var1;
    }

    @Override
    public String name() {
        return this.id_4528.id_4529;
    }

    @Override
    public Class annotationType() {
        return Cls_715.class;
    }

    @Override
    public String description() {
        return this.id_4528.id_3836;
    }

    @Override
    public Cls_750 category() {
        return this.id_4528.id_4532;
    }

    private static String[] ydrl7nrdo194v(String var0) {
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
