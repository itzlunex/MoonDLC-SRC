package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.BooleanSupplier;

public class Cls_214 extends Cls_241 implements Cls_527 {
    private boolean id_4414;

    public Cls_214(Cls_570 var1, String var2) {
        super(var1, var2);
    }

    public Cls_214(Cls_570 var1, String var2, String var3) {
        super(var1, var2);
    }

    public Cls_214(Cls_570 var1, String var2, BooleanSupplier var3) {
        super(var1, var2, var3);
    }

    public Cls_214(Cls_570 var1, String var2, String var3, BooleanSupplier var4) {
        super(var1, var2, var4);
    }

    @Override
    public void nt() {
    }

    @Override
    public void nc() {
    }

    @Override
    public void id_0470(JsonElement var1) {
        this.id_4415(var1.getAsBoolean());
    }

    @Override
    public JsonElement Cls_455() {
        return new JsonPrimitive(this.id_4414);
    }

    @Override
    public void id_3000() {
        this.id_4414 = !this.id_4414;
    }

    public Cls_214 id_4416() {
        this.id_4414 = true;
        return this;
    }

    public Cls_214 id_0305(boolean var1) {
        this.id_4414 = var1;
        return this;
    }

    private static String[] i83ztqb5hp(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public void ESPModule(boolean var1) {
        this.id_4415(var1);
    }

    public boolean id_0195() {
        return this.id_4414;
    }

    public void id_4415(boolean var1) {
        this.id_4414 = var1;
    }

    public boolean id_0179() {
        return this.id_4414;
    }
}
