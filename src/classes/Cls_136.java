package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.util.function.Supplier;

public class Cls_136 extends Cls_211 {
    private final String id_2742;
    private float id_1645;
    private final float id_2743;
    private final float id_2744;
    private final float id_2745;
    private Cls_334 Cls_169;

    public Cls_136(String var1, float var2, float var3, float var4, float var5, Supplier var6) {
        super(var1);
        this.id_2743 = var3;
        this.id_2744 = var4;
        this.id_1645 = var2;
        this.id_2745 = var5;
        this.id_2242(var6);
        this.id_2742 = "";
    }

    public Cls_136(String var1, float var2, float var3, float var4, float var5) {
        super(var1);
        this.id_2743 = var3;
        this.id_2744 = var4;
        this.id_1645 = var2;
        this.id_2745 = var5;
        this.id_2742 = "";
    }

    public Cls_136(String var1, float var2, float var3, float var4, float var5, String var6) {
        super(var1);
        this.id_2743 = var3;
        this.id_2744 = var4;
        this.id_1645 = var2;
        this.id_2745 = var5;
        this.id_2742 = var6;
    }

    public Cls_136(String var1, float var2, float var3, float var4, float var5, Cls_334 var6) {
        super(var1);
        this.id_2743 = var3;
        this.id_2744 = var4;
        this.id_1645 = var2;
        this.id_2745 = var5;
        this.Cls_169 = var6;
        this.id_2742 = "";
    }

    private static String[] pd01tz4gj4i(String var0) {
        return var0.split("\u0002\u0015", -1);
    }

    public float id_2746() {
        return this.id_2743;
    }

    public float id_2626() {
        return this.id_1645;
    }

    public void id_2627(float var1) {
        float var2 = this.id_1645;
        this.id_1645 = var1;
        if (this.Cls_169 != null) {
            this.Cls_169.id_2747(var2, var1);
        }
    }

    @Override
    public void id_1210(JsonObject var1) {
        var1.addProperty(String.valueOf(this.id_2748), this.id_2626());
    }

    public String id_2749() {
        return this.id_2742;
    }

    public Cls_334 id_2750() {
        return this.Cls_169;
    }

    public float Cls_508() {
        return this.id_2745;
    }

    @Override
    public void id_1218(JsonObject var1) {
        this.id_2627(var1.get(String.valueOf(this.id_2748)).getAsFloat());
    }

    public float id_2751() {
        return this.id_2744;
    }
}
