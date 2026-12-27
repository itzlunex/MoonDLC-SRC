package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "NoHurtCam", category = ModuleCategory.RENDER, desc = "Disables hurt camera shake effect")
public class NoHurtCamModule extends ModuleBase {
    private static NoHurtCamModule instance;

    public NoHurtCamModule() {
        instance = this;
    }

    public static NoHurtCamModule getInstance() {
        return instance;
    }
}
