package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.BooleanSupplier;

public class Cls_095 extends Cls_241 {
    private int id_1932 = -1;

    public Cls_095(Cls_570 var1, String var2, BooleanSupplier var3) {
        super(var1, var2, var3);
    }

    public Cls_095(Cls_570 var1, String var2) {
        super(var1, var2);
    }

    @Override
    public void id_0470(JsonElement var1) {
        if (var1 != null && var1.isJsonPrimitive()) {
            this.id_0887(-1);
            int var2 = var1.getAsInt();
            if (var2 != -1) {
                this.id_0887(var2);
            }
        }
    }

    @Override
    public JsonElement Cls_455() {
        return new JsonPrimitive(this.id_1932);
    }

    public int id_1933() {
        return this.id_1932;
    }

    public int id_1934() {
        return this.id_1932;
    }

    public boolean id_1935(int var1) {
        return this.id_1932 == var1 && this.id_1936();
    }

    public Cls_095 id_1937(int var1) {
        this.id_1932 = var1;
        return this;
    }

    public void id_1938(int var1) {
        this.id_1932 = var1;
    }

    public void id_0887(int var1) {
        this.id_1932 = var1;
    }
}
