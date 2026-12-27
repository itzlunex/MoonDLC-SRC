package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;
import net.minecraft.block.Block;
import net.minecraft.util.Identifier;
import net.minecraft.registry.Registries;

public class Cls_350 extends Cls_241 {
    private final List<String> id_6216 = new ArrayList<>();
    private final List id_4472 = new ArrayList();

    public Cls_350(Cls_570 var1, String var2) {
        super(var1, var2);
    }

    public Cls_350(Cls_570 var1, String var2, BooleanSupplier var3) {
        super(var1, var2, var3);
    }

    @Override
    public void id_0470(JsonElement var1) {
        this.id_6216.clear();
        this.id_4472.clear();
        if (var1.isJsonArray()) {
            for (JsonElement var3 : var1.getAsJsonArray()) {
                String var4 = var3.getAsString();
                this.id_6216.add(var4);
                Block var5 = (Block)Registries.BLOCK.get(Identifier.of(var4));
                if (var5 != null) {
                    this.id_4472.add(var5);
                }
            }
        }
    }

    @Override
    public JsonElement Cls_455() {
        JsonArray var1 = new JsonArray();

        for (String var3 : this.id_6216) {
            var1.add(new JsonPrimitive(var3));
        }

        return var1;
    }

    public Cls_350 id_3436(Block... var1) {
        for (Block var5 : var1) {
            this.id_6217(var5);
        }

        return this;
    }

    private static String[] qnflv0384(String var0) {
        return var0.split("\u0001\u0019", -1);
    }

    public void id_6218(Block var1) {
        String var2 = Registries.BLOCK.getId(var1).toString();
        this.id_6216.remove(var2);
        this.id_4472.remove(var1);
    }

    public List id_3488() {
        if (this.id_4472.isEmpty() && !this.id_6216.isEmpty()) {
            for (String var2 : this.id_6216) {
                Block var3 = (Block)Registries.BLOCK.get(Identifier.of(var2));
                if (var3 != null && !this.id_4472.contains(var3)) {
                    this.id_4472.add(var3);
                }
            }
        }

        return this.id_4472;
    }

    public void id_6217(Block var1) {
        String var2 = Registries.BLOCK.getId(var1).toString();
        if (!this.id_6216.contains(var2)) {
            this.id_6216.add(var2);
            this.id_4472.add(var1);
        }
    }

    public boolean id_5811(Block var1) {
        String var2 = Registries.BLOCK.getId(var1).toString();
        return this.id_6216.contains(var2);
    }
}
