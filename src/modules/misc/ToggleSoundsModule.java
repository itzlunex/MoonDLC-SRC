package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Toggle Sounds", category = ModuleCategory.MISC, desc = "Plays a sound when toggling modules")
public class ToggleSoundsModule extends ModuleBase {
    private static ToggleSoundsModule instance;
    public final ModeSetting sound = new ModeSetting(this, "Sound");
    public final ModeOption smooth = new ModeOption(this.sound, "Smooth");
    public final ModeOption celestial = new ModeOption(this.sound, "Celestial");
    public final ModeOption nursultan = new ModeOption(this.sound, "Nursultan");
    public final ModeOption akrien = new ModeOption(this.sound, "Akrien");
    public final ModeOption tech = new ModeOption(this.sound, "Tech");
    public final ModeOption blop = new ModeOption(this.sound, "Blop");
    public final ModeOption moonDLC = new ModeOption(this.sound, "MoonDLC");
    public final SliderSetting volume = new SliderSetting(this, "Volume")
        .min(1.0F)
        .max(500.0F)
        .step(1.0F)
        .defaultValue(60.0F);
    private static final int id_9232 = -270551089;
    private static final int id_4318 = -197070904;

    public ToggleSoundsModule() {
        instance = this;
    }

    public static ToggleSoundsModule getInstance() {
        return instance;
    }

    public static void playToggleSound(boolean enabled) {
        if (instance != null && instance.isEnabled()) {
            String name = instance.sound.getSelected().getName();
            int var2 = -1;
            switch (name.hashCode()) {
                case -1814666802:
                    if (name.equals("Smooth")) {
                        var2 = 5;
                    }
                    break;
                case -1392969222:
                    if (name.equals("MoonDLC")) {
                        var2 = 6;
                    }
                    break;
                case -842721352:
                    if (name.equals("Celestial")) {
                        var2 = 1;
                    }
                    break;
                case 2073547:
                    if (name.equals("Blop")) {
                        var2 = 4;
                    }
                    break;
                case 2602678:
                    if (name.equals("Tech")) {
                        var2 = 3;
                    }
                    break;
                case 2792514:
                    if (name.equals("Nursultan")) {
                        var2 = 0;
                    }
                    break;
                case 1963211882:
                    if (name.equals("Akrien")) {
                        var2 = 2;
                    }
            }
            Sounds.id_3035(switch (var2) {
                case 0 -> enabled ? Sounds.event5 : Sounds.event6;
                case 1 -> enabled ? Sounds.event3 : Sounds.event4;
                case 2 -> enabled ? Sounds.event7 : Sounds.event8;
                case 3 -> enabled ? Sounds.event9 : Sounds.event10;
                case 4 -> enabled ? Sounds.event11 : Sounds.event12;
                case 5 -> enabled ? Sounds.event : Sounds.event2;
                case 6 -> enabled ? Sounds.event13 : Sounds.event14;
                default -> Sounds.sound3;
            });
        }
    }
}
