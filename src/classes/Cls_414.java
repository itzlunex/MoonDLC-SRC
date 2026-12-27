package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.util.function.Supplier;

public class Cls_414 extends Cls_211 {
    private boolean id_7055;
    private final String id_7056;
    private final Cls_323 Cls_688 = new Cls_323(250L, Cls_086.id_1740);

    public Cls_414(String var1, boolean var2, Supplier var3) {
        super(var1);
        this.id_7055 = var2;
        this.id_2242(var3);
        this.id_7056 = "";
    }

    public Cls_414(String var1, String var2, boolean var3, Supplier var4) {
        super(var1);
        this.id_7055 = var3;
        this.id_2242(var4);
        this.id_7056 = var2;
    }

    public Cls_414(String var1, String var2, boolean var3) {
        super(var1);
        this.id_7055 = var3;
        this.id_7056 = var2;
    }

    public Cls_414(String var1, boolean var2) {
        super(var1);
        this.id_7055 = var2;
        this.id_7056 = "";
    }

    public boolean id_6175() {
        return this.id_7055;
    }

    public Cls_323 id_7057() {
        return this.Cls_688;
    }

    private static String[] snehx50wzzp9as(String var0) {
        return var0.split("\u0002\u001e", -1);
    }

    public void id_7058(boolean var1) {
        this.id_7055 = var1;
    }

    @Override
    public void id_1210(JsonObject var1) {
        var1.addProperty(String.valueOf(this.id_2748), this.id_6175());
    }

    public static Cls_414 id_7059(String var0) {
        return new Cls_414(var0, true);
    }

    public String id_7060() {
        return this.id_7056;
    }

    @Override
    public void id_1218(JsonObject var1) {
        this.id_7058(var1.get(String.valueOf(this.id_2748)).getAsBoolean());
    }

    public void id_1574() {
        this.id_7055 = !this.id_7055;
    }

    public static Cls_414 Cls_763(String var0, boolean var1) {
        return new Cls_414(var0, var1);
    }
}
