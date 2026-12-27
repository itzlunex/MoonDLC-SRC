package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.util.function.Supplier;

public class Cls_207 extends Cls_211 {
    private Cls_259 id_4141;
    private final Cls_652 Cls_716;

    public Cls_207(String var1, Cls_259 var2, Supplier var3) {
        this(var1, var2, var3, () -> var2);
    }

    public Cls_207(String var1, Cls_652 var2) {
        this(var1, var2.getDefaultColor(), var2);
    }

    public Cls_207(String var1, Cls_259 var2) {
        this(var1, var2, (Cls_652)(() -> var2));
    }

    public Cls_207(String var1, Cls_259 var2, Cls_652 var3) {
        super(var1);
        if (var2 == null) {
            throw new RuntimeException(var1 + " color is null");
        }

        this.id_4141 = var2;
        this.id_2339(var2);
        this.Cls_716 = var3;
    }

    public Cls_207(String var1, Cls_259 var2, Supplier var3, Cls_652 var4) {
        this(var1, var2, var4);
        this.id_2242(var3);
    }

    public void id_4143() {
        this.id_4141 = this.Cls_716.getDefaultColor();
    }

    public void id_4144(int var1) {
        this.id_4141 = new Cls_259(var1);
    }

    @Override
    public void id_1210(JsonObject var1) {
        var1.addProperty(String.valueOf(this.id_2748), this.id_4145());
    }

    public void id_2339(Cls_259 var1) {
        this.id_4141 = var1;
    }

    private static Cls_259 id_4142(Cls_259 var0) {
        return var0;
    }

    public Cls_259 id_4146(float var1) {
        return this.id_4141.id_0724(var1);
    }

    @Override
    public void id_1218(JsonObject var1) {
        this.id_4144(var1.get(String.valueOf(this.id_2748)).getAsInt());
    }

    private static Cls_259 Cls_110(Cls_259 var0) {
        return var0;
    }

    public void id_0558() {
    }

    public int id_4145() {
        return this.id_4141.id_2231();
    }

    public Cls_259 id_4147() {
        return this.id_4141;
    }
}
