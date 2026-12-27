package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import us.movy.moondlc.Moondlc;

public class Cls_035 {
    private static final int Cls_691 = -1278622601;
    private static final int id_0928 = -1661202197;

    private static void id_0933() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        MinecraftClient.getInstance().setScreen(new Cls_445());
    }

    private void id_0935(Cls_041 var1) {
        String var2 = var1.arguments().size() > 0 ? (String)var1.arguments().get(0) : null;
        String var3 = var1.arguments().size() > 1 ? (String)var1.arguments().get(1) : null;
        if (var2 == null || var2.equalsIgnoreCase("open")) {
            MinecraftClient.getInstance().execute(Cls_035::id_0933);
        } else if (var2.equalsIgnoreCase("bind")) {
            if (var3 == null) {
                id_0847.id_0850(
                    Text.of(
                        id_0953("Ꙟ這㶨콏飪櫔瑭Ƃ印㴞꺸塓\u05fc", 745665133, 292155862, Integer.rotateLeft(796566566, 7))
                            .concat("gui bind <key>")
                    )
                );
                return;
            }

            int var4 = Cls_119.id_0940(var3);
            if (var4 == -1) {
                id_0847.id_0850(Text.of("Key " + var3 + " not found."));
                return;
            }

            ClickGUIModule var5 = (ClickGUIModule)Moondlc.getInstance().getModuleManager().id_0006(ClickGUIModule.class);
            if (var5 != null) {
                var5.id_0942(var4);
                id_0847.id_0848(Text.of("Click GUI bound to " + Cls_119.id_0944(var4) + "."));
            } else {
                id_0847.id_0850(Text.of("Click GUI module not found."));
            }
        }
    }

    public Cls_046 id_0947() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        return Cls_104.id_0856("clickgui", this::id_0948).id_0839();
    }

    private void id_0948(Cls_104 var1) {
        if (!Cls_834.id_0025()) {
            var1.WaypointsModule("commands.clickgui.description").id_0854("action", Cls_035::id_0951).id_0854("key", Cls_035::id_0952).id_0855(this::id_0935);
            return;
        }

        throw null;
    }

    private static void id_0952(Cls_142 var0) {
        var0.id_0827().id_0828(Cls_714::Cls_521);
    }

    private static String id_0953(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 176568743 ^ var2 - var5) + id_0928, 20) ^ Cls_691 + var5 * -1818698337);
        }

        return new String(var4);
    }

    private static void id_0951(Cls_142 var0) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        var0.id_0827().id_0831("open", "bind");
    }
}
