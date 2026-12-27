package us.m0vy.moondlc.m0vyguard;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.component.type.CustomModelDataComponent;
import net.minecraft.component.DataComponentTypes;

@ModuleInfo(name = "Sword Replace", category = ModuleCategory.id_2772, desc = "Replaces custom 3D sword models via resourcepack model data")
public class SwordReplaceModule extends ModuleBase {
    public static String[] id_10722 = new String[]{"Katana"};
    private static SwordReplaceModule id_8243 = new SwordReplaceModule();
    private final Cls_575 id_9913 = new Cls_575(this, "Model").id_6387(true);
    private final Map id_10723 = new HashMap();
    private static final int id_1476 = -1565204944;
    private static final int id_10724 = -1204735954;

    public SwordReplaceModule() {
        if (id_10722 != null) {
            for (String var4 : id_10722) {
                Cls_743 var5 = new Cls_743(this.id_9913, var4);
                if ("Katana".equalsIgnoreCase(var4)) {
                    var5.id_1416();
                }

                this.id_10723.put(var4, new CustomModelDataComponent(List.of(), List.of(), List.of(var4), List.of()));
            }
        }
    }

    public static SwordReplaceModule id_5073() {
        return id_8243;
    }

    public CustomModelDataComponent id_10725() {
        if (!this.id_0007()) {
            return null;
        }

        Cls_743 var1 = this.id_9913.id_0343();
        if (var1 == null) {
            return null;
        }

        String var2 = var1.getName();
        CustomModelDataComponent var3 = (CustomModelDataComponent)this.id_10723.get(var2);
        if (var3 == null) {
            var3 = new CustomModelDataComponent(List.of(), List.of(), Cls_348(var2), List.of());
            this.id_10723.put(var2, var3);
        }

        return var3;
    }

    private static String[] e3vlh34fva8s(String var0) {
        return var0.split("\u0002\u001e", -1);
    }

    private static List Cls_348(Object var0) {
        return List.of(var0);
    }

    public ItemStack id_7457(ItemStack var1) {
        if (this.id_0007() && var1 != null && !var1.isEmpty() && var1.getItem() instanceof SwordItem) {
            CustomModelDataComponent var2 = this.id_10725();
            if (var2 == null) {
                return var1;
            }

            ItemStack var3 = var1.copy();
            var3.set(DataComponentTypes.CUSTOM_MODEL_DATA, var2);
            return var3;
        } else {
            return var1;
        }
    }

    private static String id_8704(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -1477729833) + var5 ^ id_1476, 16) ^ var2 + id_10724);
        }

        return new String(var4);
    }
}
