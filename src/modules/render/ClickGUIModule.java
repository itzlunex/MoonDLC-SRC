package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Click GUI", category = ModuleCategory.RENDER, key = 344, desc = "Opens the modern client settings interface")
public class ClickGUIModule extends ModuleBase {
    private static ClickGUIModule instance;

    {
        instance = this;
    }


    @Override
    public void onEnable() {
        if (mc.currentScreen == null) {
            mc.setScreen(new ClickGuiScreen());
            this.setEnabledSilently(false);
        }
    }

    public static ClickGUIModule getInstance() {
        return instance;
    }
}
