package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.util.function.Supplier;

public class Cls_519 extends Cls_211 {
    private String id_8522;
    private int id_8523;

    public Cls_519(String var1, int var2) {
        super(var1);
        this.id_8523 = var2;
        this.id_8522 = Cls_322.getKeyName(var2);
    }

    public Cls_519(String var1, int var2, Supplier var3) {
        super(var1);
        this.id_2242(var3);
        this.id_8523 = var2;
        this.id_8522 = Cls_322.getKeyName(var2);
    }

    public Cls_519(String var1, Supplier var2) {
        super(var1);
        this.id_2242(var2);
        this.id_8523 = -1;
        this.id_8522 = Cls_322.getKeyName(this.id_8523);
    }

    public Cls_519(String var1) {
        super(var1);
        this.id_8523 = -1;
        this.id_8522 = "";
    }

    public String id_6886() {
        return this.id_8522;
    }

    @Override
    public void id_1210(JsonObject var1) {
        var1.addProperty(String.valueOf(this.id_2748), this.id_6958());
    }

    @Override
    public void id_1218(JsonObject var1) {
        this.id_8524(var1.get(String.valueOf(this.id_2748)).getAsInt());
    }

    public void id_8524(int var1) {
        this.id_8523 = var1;
        this.id_8522 = Cls_322.getKeyName(var1);
    }

    public int id_6958() {
        return this.id_8523;
    }
}
