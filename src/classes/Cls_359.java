package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1309;

public final class Cls_359 {
    private long id_6308 = System.currentTimeMillis();
    private long id_6309;
    private class_1309 id_6310;
    private boolean Cls_171;
    private final Runnable id_6311;

    public Cls_359(FragEffectsModule var1, class_1309 var2, long var3, Runnable var5) {
        this.id_6310 = var2;
        this.id_6309 = var3;
        this.id_6311 = var5;
    }

    private static String[] id_6314(String var0) {
        return var0.split("\u0007\u000f", -1);
    }

    public boolean id_6315() {
        return this.id_6310 != null && this.id_6309 != 0L && System.currentTimeMillis() - this.id_6308 < this.id_6309;
    }

    public boolean id_6318(class_1309 var1) {
        return this.id_6310 != null && var1 != null && this.id_6310.method_5628() == var1.method_5628();
    }

    private static boolean id_3734(Cls_359 var0) {
        return var0.id_6315();
    }

    public void id_6319() {
        if (this.id_6315() && !this.Cls_171 && (this.id_6310.method_6032() <= 0.0F || !this.id_6310.method_5805())) {
            this.id_6311.run();
            this.Cls_171 = true;
            this.id_6309 = 300L;
            this.id_6308 = System.currentTimeMillis();
        }
    }

    public void id_6320(class_1309 var1, long var2) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (this.id_6310 == null || this.id_6310.method_6032() > 0.0F) {
            this.id_6310 = var1;
            this.id_6309 = var2;
            this.id_6308 = System.currentTimeMillis();
            this.Cls_171 = false;
        }
    }

    private static String[] fvdun7ev(String var0) {
        return var0.split("\u0001\u0012", -1);
    }

    public boolean id_6321() {
        return !id_3734(this);
    }
}
