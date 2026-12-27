package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_1293;
import net.minecraft.class_1294;

@ModuleInfo(name = "Night Vision", category = ModuleCategory.Cls_213, desc = "Fullbright using Night Vision effect")
public class NightVisionModule extends ModuleBase {
    private final Cls_255<Cls_024> id_3166 = NightVisionModule::id_3167;

    @Override
    public void nc() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (mc.field_1724 != null) {
            mc.field_1724.method_6016(class_1294.field_5925);
        }
    }

    private static String[] rpa07hc8r4qz(String var0) {
        return var0.split("\u0004\u0015", -1);
    }

    private static void id_3167(Cls_024 var0) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (mc.field_1724 != null) {
            mc.field_1724.method_6092(new class_1293(class_1294.field_5925, -1, 0, false, false, false));
        }
    }
}
