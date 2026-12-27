package us.m0vy.moondlc.m0vyguard;

import java.util.concurrent.ConcurrentSkipListSet;
import java.util.function.Consumer;

public abstract class Cls_110 implements Cls_100, Cls_227, Cls_413 {
    private final ConcurrentSkipListSet id_2257 = new ConcurrentSkipListSet();
    private volatile Cls_775[] id_2258 = new Cls_775[0];
    private volatile boolean id_2259 = true;

    @Override
    public void id_2262(Object var1) {
        for (Cls_775 var5 : id_2263(this)) {
            var5.getHandler().accept(var1);
        }
    }

    @Override
    public Cls_775[] id_1309() {
        Cls_775[] var1 = null;

        if (this.id_2259) {
            this.id_2258 = (Cls_775[])this.id_2257.toArray(new Cls_775[0]);
            this.id_2259 = false;
        }

        var1 = this.id_2258;
        return var1;
    }

    public Cls_377 id_2266(Cls_775 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        this.id_2257.add(var1);
        this.id_2259 = true;
        return new Cls_377(() -> this.id_2268(var1));
    }

    public void id_2269(Cls_775 var1) {
        if (this.id_2257.remove(var1)) {
            this.id_2259 = true;
        }
    }

    private void id_2268(Cls_775 var1) {
        this.id_2269(var1);
    }

    private static Cls_775[] id_2263(Cls_110 var0) {
        return var0.id_1309();
    }
}
