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
        mc.setScreen(new Cls_445());
    }
}
