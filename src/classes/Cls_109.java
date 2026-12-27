package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.util.function.Supplier;

public class Cls_109 extends Cls_211 {
    private final Cls_528 Cls_504;

    public Cls_109(Cls_528 var1, Supplier var2) {
        super(var1.getName());
        this.Cls_504 = var1;
        this.id_2242(var2);
    }

    public float id_2243() {
        return this.Cls_504.id_2244();
    }

    public float id_2245() {
        return this.Cls_504.id_2246();
    }

    public float id_2247() {
        return this.Cls_504.id_2248();
    }

    public float id_2249() {
        return this.Cls_504.id_2250();
    }

    public void id_2251(float var1) {
        this.Cls_504.id_2252(var1);
    }

    @Override
    public void id_1210(JsonObject var1) {
    }

    @Override
    public void id_1218(JsonObject var1) {
    }

    public float id_2253() {
        return this.Cls_504.id_2254();
    }

    public void id_2255(float var1) {
        this.Cls_504.id_2256(var1);
    }

    private static String[] w5vqcfdgnbk4(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
