package us.m0vy.moondlc.m0vyguard;

public class Cls_627 extends Cls_110 {
    private boolean id_9029 = false;

    protected Object id_9121() {
        return this;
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
        this.id_2262(var1);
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
