package us.m0vy.moondlc.m0vyguard;

import java.util.concurrent.ConcurrentSkipListSet;
import java.util.function.Consumer;

public abstract class Cls_110 implements Cls_100, Cls_227, Cls_413 {
    private final ConcurrentSkipListSet id_2257 = new ConcurrentSkipListSet();
    private volatile Cls_775[] id_2258 = new Cls_775[0];
    private volatile boolean id_2259 = true;

    private static String[] zkyt0v8i1qlfp(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    @Override
    public void id_2262(Object var1) {
        for (Cls_775 var5 : id_2263(this)) {
            id_2264(var5).accept(var1);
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

    private static Cls_775[] id_2265(int var0) {
        return new Cls_775[var0];
    }

    public Cls_377 id_2266(Cls_775 var1) {
        if (!Cls_834.id_0021()) {
            id_2267();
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

    private static void id_2267() {
        Cls_834.id_0022();
    }

    private static Cls_775[] id_2263(Cls_110 var0) {
        return var0.id_1309();
    }

    private static Consumer id_2264(Cls_775 var0) {
        return var0.getHandler();
    }

    private static String[] id_2271(String var0) {
        return var0.split("\u0003\u0012", -1);
    }
}
