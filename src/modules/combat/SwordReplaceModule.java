package us.m0vy.moondlc.m0vyguard;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1799;
import net.minecraft.class_1829;
import net.minecraft.class_9280;
import net.minecraft.class_9334;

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

                this.id_10723.put(var4, new class_9280(List.of(), List.of(), List.of(var4), List.of()));
            }
        }
    }

    public static SwordReplaceModule id_5073() {
        return id_8243;
    }

    public class_9280 id_10725() {
        if (!this.id_0007()) {
            return null;
        }

        Cls_743 var1 = this.id_9913.id_0343();
        if (var1 == null) {
            return null;
        }

        String var2 = var1.getName();
        class_9280 var3 = (class_9280)this.id_10723.get(var2);
        if (var3 == null) {
            var3 = new class_9280(List.of(), List.of(), Cls_348(var2), List.of());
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

    public class_1799 id_7457(class_1799 var1) {
        if (this.id_0007() && var1 != null && !var1.method_7960() && var1.method_7909() instanceof class_1829) {
            class_9280 var2 = this.id_10725();
            if (var2 == null) {
                return var1;
            }

            class_1799 var3 = var1.method_7972();
            var3.method_57379(class_9334.field_49637, var2);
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
