package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.BooleanSupplier;

public class Cls_742 extends Cls_241 {
    private Runnable id_6173 = System.out::println;

    public Cls_742(Cls_570 var1, String var2) {
        super(var1, var2);
    }

    public Cls_742(Cls_570 var1, String var2, String var3) {
        super(var1, var2);
    }

    public Cls_742(Cls_570 var1, String var2, BooleanSupplier var3) {
        super(var1, var2, var3);
    }

    public Cls_742(Cls_570 var1, String var2, String var3, BooleanSupplier var4) {
        super(var1, var2, var4);
    }

    @Override
    public void id_0470(JsonElement var1) {
    }

    @Override
    public JsonElement Cls_455() {
        return new JsonPrimitive("button");
    }

    public void id_8095(Runnable var1) {
        this.id_6173 = var1;
    }

    private static String[] tto3s57tzcra(String var0) {
        return var0.split("\u0002\u0015", -1);
    }

    public Runnable id_7624() {
        return this.id_6173;
    }

    public Cls_742 id_10185(Runnable var1) {
        this.id_6173 = var1;
        return this;
    }
}
