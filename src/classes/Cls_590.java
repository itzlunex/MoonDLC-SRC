package us.m0vy.moondlc.m0vyguard;

public class Cls_590 implements Cls_255<Cls_261> {
    public final BacktrackModule Cls_727;

    public Cls_590(BacktrackModule var1) {
        this.Cls_727 = var1;
    }

    @Override
    public int getPriority() {
        return -100;
    }

    public void onEvent(Cls_261 var1) {
        this.Cls_727.id_2586();
        if (this.Cls_727.id_4254.id_0172(this.Cls_727.id_4255)) {
            this.Cls_727.Cls_172(var1);
        } else {
            this.Cls_727.id_4336(var1);
        }
    }

    private static String[] bw4jyb0los5lp(String var0) {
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
