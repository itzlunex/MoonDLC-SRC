package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.function.BooleanSupplier;
import net.minecraft.util.math.MathHelper;

public class Cls_208 extends Cls_241 {
    private Cls_349 id_4148 = new Cls_349(255.0F, 255.0F, 255.0F, 255.0F);
    private boolean id_4149 = true;

    public Cls_208(Cls_570 var1, String var2, BooleanSupplier var3) {
        super(var1, var2, var3);
    }

    public Cls_208(Cls_570 var1, String var2) {
        super(var1, var2);
    }

    @Override
    public void id_0470(JsonElement var1) {
        if (var1.isJsonObject()) {
            JsonObject var2 = var1.getAsJsonObject();
            int var3 = var2.get("r").getAsInt();
            int var4 = var2.get("g").getAsInt();
            int var5 = var2.get("b").getAsInt();
            int var6 = var2.get("a").getAsInt();
            this.id_4148 = new Cls_349(this.id_4150(var3), this.id_4150(var4), this.id_4150(var5), this.id_4149 ? this.id_4150(var6) : 255.0F);
        }
    }

    @Override
    public JsonElement Cls_455() {
        JsonObject var1 = new JsonObject();
        Cls_349 c = this.id_4148 != null ? this.id_4148 : new Cls_349(255.0F, 255.0F, 255.0F, 255.0F);
        var1.addProperty("r", c.id_0349());
        var1.addProperty("g", c.id_0325());
        var1.addProperty("b", c.id_0352());
        var1.addProperty("a", c.id_0326());
        return var1;
    }

    public Cls_349 id_0337() {
        return this.id_4148;
    }

    private int id_4150(int var1) {
        return MathHelper.clamp(var1, 0, 255);
    }

    public boolean id_4151() {
        return this.id_4149;
    }

    public void id_4152(Cls_349 var1) {
        this.id_4148 = var1;
    }

    public Cls_208 id_1014(boolean var1) {
        this.id_4149 = var1;
        if (!var1 && this.id_4148 != null) {
            this.id_4148 = this.id_4148.id_0249(255.0F);
        }

        return this;
    }

    public void id_4153(boolean var1) {
        this.id_4149 = var1;
    }

    public Cls_208 id_0303(Cls_349 var1) {
        this.id_4148 = this.id_4149 ? var1 : var1.id_0249(255.0F);
        return this;
    }
}
