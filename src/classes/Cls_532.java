package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import net.minecraft.registry.Registries;

public class Cls_532 {
    public final int id_8620;
    public final String id_0179;
    public final int id_8621;
    public final boolean id_8622;
    public final ItemStack id_7464;
    private static final int id_8623 = 1813414934;
    private static final int Cls_599 = 1714902037;

    public Cls_532(int var1, String var2, int var3, boolean var4, ItemStack var5) {
        this.id_8620 = var1;
        this.id_0179 = var2;
        this.id_8621 = var3;
        this.id_8622 = var4;
        this.id_7464 = var5;
    }

    public boolean id_8624(ItemStack var1, boolean var2) {
        if (!this.id_8622) {
            if (var1 == null || var1.isEmpty()) {
                return false;
            } else {
                return var2 && this.id_7464 != null && !this.id_7464.isEmpty()
                    ? ItemStack.areItemsAndComponentsEqual(this.id_7464, var1)
                    : this.id_0179.equals(Registries.ITEM.getId(var1.getItem()).toString());
            }
        } else {
            return var1 == null || var1.isEmpty();
        }
    }

    public boolean id_8628() {
        return this.id_8622;
    }

    public JsonObject id_8629() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        JsonObject var1 = new JsonObject();
        var1.addProperty("screenSlot", (Number)this.id_8620);
        var1.addProperty("empty", this.id_8622);
        if (!this.id_8622) {
            var1.addProperty("itemId", this.id_0179);
            var1.addProperty("count", (Integer)this.id_8621);
        }

        return var1;
    }

    public static Cls_532 id_8632(int var0, ItemStack var1) {
        Cls_532 var3 = null;

        block1: {
            if (var1 != null) {
                if (!var1.isEmpty()) {
                    String var2 = Registries.ITEM.getId(var1.getItem()).toString();
                    var3 = new Cls_532(var0, var2, var1.getCount(), false, var1.copy());
                    break block1;
                }
            }

            var3 = new Cls_532(var0, "", 0, true, ItemStack.EMPTY);
        }

        return var3;
    }

    public static Cls_532 id_8636(JsonObject var0) {
        int var1 = var0.get("screenSlot").getAsInt();
        boolean var2 = var0.get("empty").getAsBoolean();
        if (var2) {
            return new Cls_532(var1, "", 0, true, ItemStack.EMPTY);
        }

        String var3 = var0.get("itemId").getAsString();
        int var4 = var0.has("count") ? var0.get("count").getAsInt() : 1;
        Item var5 = (Item)Registries.ITEM.get(Identifier.of(var3));
        ItemStack var6 = new ItemStack(var5, var4);
        return new Cls_532(var1, var3, var4, false, var6);
    }
}
