package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.function.BooleanSupplier;
import net.minecraft.class_3532;

public class Cls_208 extends Cls_241 {
    private Cls_349 id_4148 = new Cls_349(255.0F, 255.0F, 255.0F, 255.0F);
    private boolean id_4149 = true;
    private static final int fpl6fzjq = -305838809;
    private static final int kqvrrgly6x = -1053320813;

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

    private static String[] dzx15h6ovkwz7(String var0) {
        String[] var1 = new String[4];
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static CallSite fiytbbbn7129h(Lookup var0, String var1, MethodType var2, String var3, int var4, int var5, Class var6) throws Throwable {
        try {
            char[] var7 = var3.toCharArray();

            for (int var8 = 0; var8 < var7.length; var8++) {
                var7[var8] = (char)(var7[var8] ^ Integer.rotateRight((var4 ^ fpl6fzjq ^ var1.hashCode()) + var5 + kqvrrgly6x + var8 ^ fpl6fzjq, 6) + kqvrrgly6x);
            }

            String[] var9 = dzx15h6ovkwz7(new String(var7));
            int var10 = Integer.parseInt(var9[3]);
            ClassLoader var11 = var0.lookupClass().getClassLoader();
            MethodType var12 = MethodType.fromMethodDescriptorString(var9[2], var11);
            MethodHandle var13;
            if (var10 == 0) {
                var13 = var0.findStatic(var6, var9[1], var12);
            } else {
                var13 = var0.findVirtual(var6, var9[1], var12);
            }

            return new MutableCallSite(var13.asType(var2));
        } catch (Throwable var15) {
            throw new BootstrapMethodError(var15);
        }
    }

    private int id_4150(int var1) {
        return class_3532.method_15340(var1, 0, 255);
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
