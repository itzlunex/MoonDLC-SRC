package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.function.BooleanSupplier;
import net.minecraft.class_3532;

public class Cls_528 extends Cls_241 {
    private float id_8569;
    private float id_0692;
    private float id_2604;
    private float id_4638;
    private float id_1850;

    public Cls_528(Cls_570 var1, String var2, BooleanSupplier var3) {
        super(var1, var2, var3);
    }

    public Cls_528(Cls_570 var1, String var2) {
        super(var1, var2);
    }

    @Override
    public void id_0470(JsonElement var1) {
        if (var1.isJsonObject()) {
            JsonObject var2 = var1.getAsJsonObject();
            if (var2.has("first")) {
                this.id_2252(var2.get("first").getAsFloat());
            }

            if (var2.has("second")) {
                this.id_2256(var2.get("second").getAsFloat());
            }
        }
    }

    @Override
    public JsonElement Cls_455() {
        JsonObject var1 = new JsonObject();
        var1.addProperty("first", this.id_8569);
        var1.addProperty("second", this.id_0692);
        return var1;
    }

    public float id_2250() {
        return this.id_0692;
    }

    public void id_2252(float var1) {
        this.id_8569 = (float)class_3532.method_15350(Math.round(var1 * (1.0 / this.id_1850)) / (1.0 / this.id_1850), this.id_2604, this.id_4638);
    }

    public Cls_528 id_1019(float var1) {
        this.id_2604 = var1;
        return this;
    }

    public float id_3350() {
        return this.id_8569;
    }

    public Cls_528 id_4258(float var1) {
        this.id_4638 = var1;
        return this;
    }

    public void id_2256(float var1) {
        this.id_0692 = (float)class_3532.method_15350(Math.round(var1 * (1.0 / this.id_1850)) / (1.0 / this.id_1850), this.id_2604, this.id_4638);
    }

    public Cls_528 id_4261(float var1) {
        this.id_0692 = var1;
        return this;
    }

    public float id_2246() {
        return this.id_8569;
    }

    public float id_2248() {
        return this.id_2604;
    }

    public void id_8570(float var1) {
        this.id_1850 = var1;
    }

    public Cls_528 id_4259(float var1) {
        this.id_1850 = var1;
        return this;
    }

    public float id_7619() {
        return this.id_0692;
    }

    public void id_7586(float var1) {
        this.id_4638 = var1;
    }

    public float id_2254() {
        return this.id_4638;
    }

    public void id_7622(float var1) {
        this.id_2256(var1);
    }

    public Cls_528 id_4260(float var1) {
        this.id_8569 = var1;
        return this;
    }

    public void id_5504(float var1) {
        this.id_2252(var1);
    }

    public float id_2244() {
        return this.id_1850;
    }

    public void id_8273(float var1) {
        this.id_2604 = var1;
    }
}
