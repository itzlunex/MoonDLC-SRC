package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;

@ModuleInfo(name = "Modern ClickGUI", category = ModuleCategory.Cls_213, desc = "Modern clean user interface for managing modules and configs")
public class ModernClickGUIModule extends ModuleBase {
    public static ModernClickGUIModule id_9347;

    public ModernClickGUIModule() {
        id_9347 = this;
    }

    @Override
    public void nt() {
        id_9348(mc, new Cls_445());
    }

    private static String[] utmjic1rix(String var0) {
        return var0.split("\u0001\u001a", -1);
    }

    private static void id_9348(MinecraftClient var0, Screen var1) {
        var0.setScreen(var1);
    }
}
