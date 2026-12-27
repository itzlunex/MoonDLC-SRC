package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Nitro Firework", category = ModuleCategory.MISC, desc = "Extends firework boost strength while gliding")
public class NitroFireworkModule extends ModuleBase {
    private static NitroFireworkModule instance;

    {
        instance = this;
    }

    public final FireworkBoostCalculator fireworkBoostCalculator = new FireworkBoostCalculator();

    public static NitroFireworkModule getInstance() {
        return instance;
    }
}
