package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;

public final class Cls_124 extends Cls_136 {
    private final Cls_366 id_2621;

    public Cls_124(Cls_366 var1, Cls_015 var2) {
        super(var1.getName(), var1.id_0175(), var1.id_2624(), var1.id_2625(), var1.Cls_204(), var2::visible);
        this.id_2621 = var1;
    }

    @Override
    public float id_2626() {
        return this.id_2621.id_0175();
    }

    @Override
    public void id_2627(float var1) {
        if (!Cls_834.id_0025()) {
            this.id_2621.id_2628(var1);
            super.id_2627(this.id_2621.id_0175());
            return;
        }

        throw null;
    }

    @Override
    public void id_1210(JsonObject var1) {
    }

    public void id_2631() {
        super.id_2627(id_2632(this.id_2621));
    }

    private static String[] id_2630(String var0) {
        return var0.split("\u0001\u001f", -1);
    }

    private static float id_2632(Cls_366 var0) {
        return var0.id_0175();
    }

    @Override
    public void id_1218(JsonObject var1) {
    }
}
