package us.m0vy.moondlc.m0vyguard;

public class Cls_627 extends Cls_110 {
    private boolean id_9029 = false;

    private static String[] k6ujflektwqmg0(String var0) {
        return var0.split("\u0001\u0016", -1);
    }

    protected Object id_9121() {
        return this;
    }

    private static void id_9593(Cls_627 var0, Object var1) {
        var0.id_2262(var1);
    }

    public void id_9594(boolean var1) {
        this.id_9029 = var1;
    }

    public boolean id_9595() {
        return this.id_9029;
    }

    public boolean id_3018(Object var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_9029 = false;
        id_9593(this, var1);
        return this.id_9029;
    }

    public boolean id_9596() {
        this.id_9029 = false;
        this.id_2262(this.id_9121());
        boolean var4 = this.id_9029;
        if (Cls_834.id_0661() == 0) {
            var4 = !var4;
        }

        return var4;
    }
}
