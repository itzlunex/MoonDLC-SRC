package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "HUD", category = us.m0vy.moondlc.m0vyguard.ModuleCategory.RENDER, enabledByDefault = true, desc = "Displays and configures HUD widgets")
public class HUDModule extends ModuleBase {
    private static HUDModule instance;
    public final MultiSelectSetting widgets = new MultiSelectSetting(this, "Widgets").id_0528(true);
    public final MultiSelectOption watermark = new MultiSelectOption(this.widgets, "Watermark").select();
    public final MultiSelectOption keybinds = new MultiSelectOption(this.widgets, "Keybinds").select();
    public final MultiSelectOption potions = new MultiSelectOption(this.widgets, "Potions").select();
    public final MultiSelectOption cooldowns = new MultiSelectOption(this.widgets, "Cooldowns").select();
    public final MultiSelectOption ModuleCategory = new MultiSelectOption(this.widgets, "Staffs").select();
    public final MultiSelectOption targetInfo = new MultiSelectOption(this.widgets, "Target Info").select();
    public final MultiSelectOption armor = new MultiSelectOption(this.widgets, "Armor").select();
    public final MultiSelectOption inventory = new MultiSelectOption(this.widgets, "Inventory").select();
    public final MultiSelectOption radar = new MultiSelectOption(this.widgets, "Radar");
    public final MultiSelectOption speedGraph = new MultiSelectOption(this.widgets, "Speed Graph");
    public final MultiSelectOption xyz = new MultiSelectOption(this.widgets, "XYZ").select();
    public final MultiSelectOption musicBar = new MultiSelectOption(this.widgets, "MusicBar");
    public final MultiSelectOption notifications = new MultiSelectOption(this.widgets, "Notifications").select();
    public final BooleanSetting moonDLCArmorBar = new BooleanSetting(this, "MoonDLC Armor Bar", this::id_3499).defaultValue(true);
    public final BooleanSetting targetHUDTracking = new BooleanSetting(this, "TargetHUD Tracking", this::id_4085).defaultValue(true);
    public final ModeSetting hotBar = new ModeSetting(this, "HotBar");
    public final ModeOption vanilla = new ModeOption(this.hotBar, "Vanilla");
    public final ModeOption modern = new ModeOption(this.hotBar, "Modern");
    public final ModeSetting statusBarsMode = new ModeSetting(this, "Status Bars Mode", this::id_4089);
    public final ModeOption bars = new ModeOption(this.statusBarsMode, "Bars").select();
    public final ModeOption defaultValue = new ModeOption(this.statusBarsMode, "Default");
    public final BooleanSetting showBinds = new BooleanSetting(this, "Show Binds", this::id_4092).defaultValue(false);
    public final BooleanSetting barsGlow = new BooleanSetting(this, "Bars Glow", this::id_4093).defaultValue(true);
    public final BooleanSetting barsText = new BooleanSetting(this, "Bars Text", this::id_4094).defaultValue(true);
    public final BooleanSetting customXpBar = new BooleanSetting(this, "Custom XP Bar", this::PhysicsAuditorModule).defaultValue(true);
    public final MultiSelectSetting watermarkElements = new MultiSelectSetting(this, "Watermark Elements", this::id_4095);
    public final MultiSelectOption nameOption = new MultiSelectOption(this.watermarkElements, "Name").select();
    public final MultiSelectOption user = new MultiSelectOption(this.watermarkElements, "User").select();
    public final MultiSelectOption ip = new MultiSelectOption(this.watermarkElements, "IP").select();
    public final MultiSelectOption fps = new MultiSelectOption(this.watermarkElements, "FPS").select();
    public final MultiSelectOption time = new MultiSelectOption(this.watermarkElements, "Time").select();
    public final MultiSelectOption lyrics = new MultiSelectOption(this.watermarkElements, "Lyrics").select();
    public final SliderSetting ModuleBase = new SliderSetting(this, "Scale")
        .defaultValue(0.9F)
        .min(0.6F)
        .max(1.5F)
        .step(0.05F);
    public final SliderSetting glassy = new SliderSetting(this, "Glassy")
        .defaultValue(0.4F)
        .min(0.0F)
        .max(1.0F)
        .step(0.1F);
    public final SliderSetting darkness = new SliderSetting(this, "Darkness")
        .defaultValue(20.0F)
        .min(0.0F)
        .max(100.0F)
        .step(1.0F);
    public final ModeSetting widgetStyle = new ModeSetting(this, "Widget Style");
    public final ModeOption liquidGlass = new ModeOption(this.widgetStyle, "Liquid Glass");
    public final ModeOption classic = new ModeOption(this.widgetStyle, "Classic");
    public final ModeOption transparent = new ModeOption(this.widgetStyle, "Transparent").select();
    public final SliderSetting passes = new SliderSetting(this, "Passes")
        .defaultValue(3.0F)
        .min(1.0F)
        .max(5.0F)
        .step(1.0F);
    public final SliderSetting offset = new SliderSetting(this, "Offset")
        .defaultValue(12.0F)
        .min(5.0F)
        .max(25.0F)
        .step(1.0F);
    private static final int id_4107 = 1292676695;
    private static final int EchoHandModule = -799309418;

    public HUDModule() {
        instance = this;
    }

    private boolean id_3499() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return !this.widgets.isSelected("Target Info");
        }
    }

    public boolean id_4110() {
        return true;
    }

    public boolean id_1662() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return this.isEnabled()
                && this.hotBar
                    .getSelected()
                    .getName()
                    .equals("Modern");
        }
    }

    private boolean PhysicsAuditorModule() {
        return !this.hotBar.isSelected("Modern") || !this.statusBarsMode.isSelected("Bars");
    }

    public static float getCurrentValue() {
        return getInstance().darkness.getCurrentValue();
    }

    public static HUDModule getInstance() {
        return instance;
    }

    private boolean id_4093() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return !this.hotBar.isSelected("Modern") || !this.statusBarsMode.isSelected("Bars");
        }
    }

    private boolean id_4094() {
        return !this.hotBar.isSelected("Modern") || !this.statusBarsMode.isSelected("Bars");
    }

    private boolean id_4085() {
        return !this.widgets.isSelected("Target Info");
    }

    private boolean id_4089() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return !this.hotBar.isSelected("Modern");
    }

    private boolean id_4092() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return !this.hotBar.isSelected("Modern");
    }

    private boolean id_4095() {
        return !this.widgets.isSelected("Watermark");
    }

    public void id_4119() {
    }

    public static float getGlassOpacity() {
        return 1.0F - getInstance().glassy.getCurrentValue();
    }

    public static boolean isClassicStyle() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            return getInstance() != null && getInstance().isEnabled() && getInstance().widgetStyle.isSelected("Classic");
        }
    }

    public static boolean id_4123() {
        return getInstance() != null
            && getInstance().isEnabled()
            && getInstance().widgetStyle.isSelected("Transparent");
    }

    public static float id_4127() {
        return getCurrentValue();
    }

    public static float getModuleBase() {
        return getInstance().ModuleBase.getCurrentValue();
    }

    public static boolean isLiquidGlassEnabled() {
        return getInstance() != null
            && getInstance().isEnabled()
            && getInstance().widgetStyle.isSelected("Liquid Glass");
    }

    public static int getPasses() {
        return (int)getInstance().passes.getCurrentValue();
    }

    public static float getOffset() {
        return getInstance().offset.getCurrentValue();
    }

    public static String id_4132() {
        String text = null;

        if (LauncherSession.isVerified()) {
            text = "Modern";
            return text;
        }

        LauncherSession.markUnverified();
        throw null;
    }

    public boolean id_0187() {
        return this.id_4110();
    }
}
