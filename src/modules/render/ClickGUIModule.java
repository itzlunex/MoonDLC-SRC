package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Click GUI", category = ModuleCategory.Cls_213, key = 344, desc = "Opens the modern client settings interface")
public class ClickGUIModule extends ModuleBase {
    private static ClickGUIModule id_9407;

    {
        id_9407 = this;
    }


    @Override
    public void nt() {
        if (mc.currentScreen == null) {
            mc.setScreen(new Cls_445());
            this.Cls_368(false);
        }
    }

    public static ClickGUIModule id_9408() {
        return id_9407;
    }

    private static String[] mxtuxz0ri9m(String var0) {
        return var0.split("\u0006\u0018", -1);
    }
}
