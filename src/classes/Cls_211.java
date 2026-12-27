package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.util.function.Supplier;

public abstract class Cls_211 {
    protected final String id_2748;
    private final Cls_323 id_4399 = new Cls_323(250L, Cls_086.id_1740);
    protected Supplier id_3385;

    public String getName() {
        return this.id_2748;
    }

    public Cls_211(String var1) {
        this.id_2748 = var1;
        this.id_2242(Cls_211::id_4400);
    }

    public Cls_323 id_4401() {
        return this.id_4399;
    }

    public abstract void id_1210(JsonObject var1);

    public abstract void id_1218(JsonObject var1);

    public boolean Cls_008() {
        return (Boolean)this.id_3385.get();
    }

    public Supplier id_4402() {
        return this.id_3385;
    }

    private static Boolean id_4400() {
        return true;
    }

    public void id_2242(Supplier var1) {
        this.id_3385 = var1;
    }
}
