package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;

@ModuleInfo(name = "Modern ClickGUI", category = ModuleCategory.RENDER, desc = "Modern clean user interface for managing modules and configs")
public class ModernClickGUIModule extends ModuleBase {
    public static ModernClickGUIModule instance;

    public ModernClickGUIModule() {
        instance = this;
    }

    @Override
    public void onEnable() {
        mc.setScreen(new ClickGuiScreen());
    }
}
