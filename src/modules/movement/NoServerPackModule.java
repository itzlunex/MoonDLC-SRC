package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import net.minecraft.class_2720;
import net.minecraft.class_2856;
import net.minecraft.class_2856.class_2857;

@ModuleInfo(name = "SpeedModule Server Pack", category = ModuleCategory.id_2773, desc = "Blocks server resource pack requests")
public class NoServerPackModule extends ModuleBase {
    private final Cls_255<Cls_261> id_5075 = NoServerPackModule::id_5576;



    private static void id_5576(Cls_261 var0) {
        int var3 = 737988499;
        var3 = Integer.rotateLeft(var3 * -727025257, 27) ^ -854346089;
        int var4 = var3 ^ 334581456;
        if ((var4 ^ var3) != 334581456) {
            int var10000 = (940409155 ^ var3) + 363962401;
        }

        if (var0.id_1704() instanceof class_2720 var1 && mc.method_1562() != null) {
            mc.method_1562().method_52787(new class_2856(var1.comp_2158(), class_2857.field_13016));
            mc.method_1562().method_52787(new class_2856(var1.comp_2158(), class_2857.field_13017));
            var0.id_4322();
        }
    }
}
