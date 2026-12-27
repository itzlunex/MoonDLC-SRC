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
}
