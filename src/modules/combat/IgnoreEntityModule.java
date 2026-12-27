package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1297;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_1802;

@ModuleInfo(name = "Ignore Entity", category = ModuleCategory.id_2772, desc = "Ignore player hitboxes when placing or tracing through them")
public class IgnoreEntityModule extends ModuleBase {
    private static IgnoreEntityModule id_10003;

    {
        id_10003 = this;
    }


    public boolean id_1440(class_1297 var1) {
        return this.id_0007() && var1 != null && this.id_10004();
    }

    public boolean id_10005(class_1297 var1) {
        return id_10006(this, var1);
    }

    private boolean id_10004() {
        return mc.field_1724 != null && mc.field_1687 != null && mc.field_1690 != null && mc.field_1690.field_1904.method_1434()
            ? this.id_10007(mc.field_1724.method_6047()) || this.id_10007(mc.field_1724.method_6079())
            : false;
    }

    private boolean id_10007(class_1799 var1) {
        return var1 != null
            && !var1.method_7960()
            && (
                var1.method_7909() instanceof class_1747
                    || var1.method_31574(class_1802.field_8301)
                    || var1.method_31574(class_1802.field_8705)
                    || var1.method_31574(class_1802.field_8187)
            );
    }

    private static String[] z8mz4skz(String var0) {
        return var0.split("\u0007\u0010", -1);
    }

    private static boolean id_10006(IgnoreEntityModule var0, class_1297 var1) {
        return var0.id_1440(var1);
    }

    public static IgnoreEntityModule id_10008() {
        return id_10003;
    }
}
