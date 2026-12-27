package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;

public final class Cls_443 extends Cls_414 {
    private final Cls_214 id_6521;

    public Cls_443(Cls_214 var1, Cls_015 var2) {
        super(var1.getName(), var1.id_0179(), var2::visible);
        this.id_6521 = var1;
    }

    @Override
    public boolean id_6175() {
        return this.id_6521.id_0179();
    }

    @Override
    public void id_7058(boolean var1) {
        id_7476(this.id_6521, (boolean)var1);
        super.id_7058((boolean)var1);
    }

    private static void id_7476(Cls_214 var0, boolean var1) {
        var0.id_4415((boolean)var1);
    }

    @Override
    public void id_1210(JsonObject var1) {
    }

    @Override
    public void id_1218(JsonObject var1) {
    }

    @Override
    public void id_1574() {
        this.id_7058(!this.id_6175());
    }

    private static String[] id_1276(String var0) {
        return var0.split("\b\u001f", -1);
    }

    public void id_7477() {
        super.id_7058(this.id_6521.id_0179());
    }
}
