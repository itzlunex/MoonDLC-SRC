package us.m0vy.moondlc.m0vyguard;

import net.minecraft.class_2708;
import net.minecraft.class_2735;
import us.movy.moondlc.mixin.accessors.PlayerPositionAccessor;

@ModuleInfo(name = "SpeedModule Desync", category = ModuleCategory.id_2773, desc = "Prevents client-server desynchronization")
public class NoDesyncModule extends ModuleBase {
    private final Cls_214 id_8109 = new Cls_214(this, "SpeedModule Rotate").id_0305(true);
    private final Cls_255<Cls_261> id_2570 = this::id_8966;
    private static final int id_6813 = -29511760;
    private static final int id_6744 = 295350290;

    private void id_8966(Cls_261 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        if (mc.field_1724 != null) {
            if (var1.id_1704() instanceof class_2735) {
                var1.id_4322();
                id_3873.id_7150(mc.field_1724.method_31548().field_7545);
            }

            if (this.id_8109.id_0179() && var1.id_1704() instanceof class_2708) {
                class_2708 var2 = (class_2708)var1.id_1704();
                if (var2.comp_3228() != null) {
                    PlayerPositionAccessor var3 = (PlayerPositionAccessor)(Object)var2.comp_3228();
                    var3.setYaw(mc.field_1724.method_36454());
                    var3.setPitch(mc.field_1724.method_36455());
                }
            }
        }
    }

    private static String id_0205(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 1317684805 ^ var2 - var5) + id_6744, 13) ^ id_6813 + var5 * -125108621);
        }

        return new String(var4);
    }

    private static String[] uvudvdh4eun(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
