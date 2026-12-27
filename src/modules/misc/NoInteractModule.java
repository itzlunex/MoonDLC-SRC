package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "NoInteract", category = ModuleCategory.id_2775, desc = "Blocks selected interactions with world objects")
public class NoInteractModule extends ModuleBase {
    public NoInteractModule() {
        this.id_1612(true);
    }

    public boolean id_1613(Object var1) {
        return false;
    }

    private static String[] l5p32urn(String var0) {
        return var0.split("\u0005\u0014", -1);
    }
}
