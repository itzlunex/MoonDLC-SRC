package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import net.minecraft.registry.Registries;

public class SavedSlot {
    public final int index;
    public final String id;
    public final int count;
    public final boolean empty;
    public final ItemStack stack;
    private static final int id_8623 = 1813414934;
    private static final int Cls_599 = 1714902037;

    public SavedSlot(int index, String id, int count, boolean empty, ItemStack stack) {
        this.index = index;
        this.id = id;
        this.count = count;
        this.empty = empty;
        this.stack = stack;
    }

    public boolean matches(ItemStack otherStack, boolean exactItemData) {
        if (!this.empty) {
            if (otherStack == null || otherStack.isEmpty()) {
                return false;
            } else {
                return exactItemData && this.stack != null && !this.stack.isEmpty()
                    ? ItemStack.areItemsAndComponentsEqual(this.stack, otherStack)
                    : this.id.equals(Registries.ITEM.getId(otherStack.getItem()).toString());
            }
        } else {
            return otherStack == null || otherStack.isEmpty();
        }
    }

    public boolean isEmptySlot() {
        return this.empty;
    }

    public JsonObject getJson() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        JsonObject json = new JsonObject();
        json.addProperty("screenSlot", (Number)this.index);
        json.addProperty("empty", this.empty);
        if (!this.empty) {
            json.addProperty("itemId", this.id);
            json.addProperty("count", (Integer)this.count);
        }

        return json;
    }

    public static SavedSlot create(int index, ItemStack stack) {
        SavedSlot savedSlot = null;

        block1: {
            if (stack != null) {
                if (!stack.isEmpty()) {
                    String id = Registries.ITEM.getId(stack.getItem()).toString();
                    savedSlot = new SavedSlot(index, id, stack.getCount(), false, stack.copy());
                    break block1;
                }
            }

            savedSlot = new SavedSlot(index, "", 0, true, ItemStack.EMPTY);
        }

        return savedSlot;
    }

    public static SavedSlot create(JsonObject json) {
        int index = json.get("screenSlot").getAsInt();
        boolean var2 = json.get("empty").getAsBoolean();
        if (var2) {
            return new SavedSlot(index, "", 0, true, ItemStack.EMPTY);
        }

        String id = json.get("itemId").getAsString();
        int count = json.has("count") ? json.get("count").getAsInt() : 1;
        Item item = (Item)Registries.ITEM.get(Identifier.of(id));
        ItemStack stack = new ItemStack(item, count);
        return new SavedSlot(index, id, count, false, stack);
    }
}
