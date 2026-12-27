package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.BooleanSupplier;

public class Cls_682 extends Cls_241 {
    private String id_10264;

    public Cls_682(Cls_570 var1, String var2) {
        super(var1, var2);
    }

    public Cls_682(Cls_570 var1, String var2, String var3) {
        super(var1, var2);
    }

    public Cls_682(Cls_570 var1, String var2, BooleanSupplier var3) {
        super(var1, var2, var3);
    }

    public Cls_682(Cls_570 var1, String var2, String var3, BooleanSupplier var4) {
        super(var1, var2, var4);
    }

    public String id_1111() {
        return this.id_10264;
    }

    @Override
    public void id_0470(JsonElement var1) {
        this.id_1085(var1.getAsString());
    }

    @Override
    public JsonElement Cls_455() {
        return new JsonPrimitive(this.id_10264);
    }

    public void id_7601(String var1) {
        this.id_10264 = var1;
    }

    private static String[] khcy3n81zjsa9s(String var0) {
        return var0.split("\u0004\u000e", -1);
    }

    public Cls_682 id_1085(String var1) {
        this.id_10264 = var1;
        return this;
    }
}
