package us.m0vy.moondlc.m0vyguard;

import java.io.InputStream;
import net.minecraft.class_1657;
import net.minecraft.class_3966;
import net.minecraft.class_239.class_240;
import us.movy.moondlc.Moondlc;

@ModuleInfo(name = "Click Friend", category = ModuleCategory.id_2774, desc = "Middle click on a player to add/remove them as a friend")
public class ClickFriendModule extends ModuleBase {
    private final Cls_255<Cls_548> id_10262 = ClickFriendModule::id_10263;



    private static void id_10263(Cls_548 var0) {
        int var5 = 488049371;
        var5 = Integer.rotateLeft(var5 * 539688375, 27) ^ 1877794768;
        var5 = Integer.rotateRight((var0 != null ? System.identityHashCode(var0) : 0) ^ var5, 18);
        int var6 = var5 ^ -41885738;
        if ((var6 ^ var5) != -41885738) {
            int var10000 = (-526920435 ^ var5) - -769772365;
        }

        if (var0.id_5077() == 1 && var0.id_5076() == 2 && mc.field_1765 != null && mc.field_1765.method_17783() == class_240.field_1331) {
            class_3966 var1 = (class_3966)mc.field_1765;
            if (var1.method_17782() instanceof class_1657 var2) {
                Cls_769 var7 = Moondlc.getInstance().getFriendManager();
                String var4 = var2.method_5477().getString();
                if (var7.id_0177(var4)) {
                    var7.id_7625(var4);
                } else {
                    var7.id_7603(var4);
                }
            }
        }
    }
}
