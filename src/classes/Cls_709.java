package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;

public final class Cls_709 extends Cls_329 {
    private final Cls_019 id_10505;

    public Cls_709(Cls_019 var1, Cls_015 var2) {
        super(var1.getName());
        this.id_10505 = var1;
        this.id_2242(var2::visible);

        for (Cls_658 var4 : var1.id_0533()) {
            this.id_3175().add(new Cls_337(var1, var4));
        }

        this.id_10507();
    }

    @Override
    public void id_1210(JsonObject var1) {
    }

    public void id_10507() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        for (Cls_375 var2 : this.id_3175()) {
            if (var2 instanceof Cls_337 var3) {
                var3.id_6051();
            }
        }
    }

    @Override
    public void id_1218(JsonObject var1) {
    }
}
