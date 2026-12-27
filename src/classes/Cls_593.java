package us.m0vy.moondlc.m0vyguard;

public class Cls_593 implements Cls_255<Cls_729> {
    public final BacktrackModule id_8702;

    public Cls_593(BacktrackModule var1) {
        this.id_8702 = var1;
    }

    @Override
    public int getPriority() {
        return 100;
    }

    public void onEvent(Cls_729 var1) {
        this.id_8702.id_2586();
        if (this.id_8702.id_4254.id_0172(this.id_8702.id_4255)) {
            this.id_8702.id_4352(var1);
        } else {
            this.id_8702.id_4318(var1);
        }
    }
}
