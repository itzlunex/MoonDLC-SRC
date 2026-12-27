package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;

public class Cls_482 extends Cls_211 {
    private Runnable id_6006;

    public Cls_482(String var1, Runnable var2) {
        super(var1);
        this.id_6006 = var2;
    }

    @Override
    public void id_1210(JsonObject var1) {
    }

    @Override
    public void id_1218(JsonObject var1) {
    }

    public Runnable id_8290() {
        return this.id_6006;
    }

    public void id_8291(Runnable var1) {
        this.id_6006 = var1;
    }

    public void id_4106() {
        this.id_6006.run();
    }
}
