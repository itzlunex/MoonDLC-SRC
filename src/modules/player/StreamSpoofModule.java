package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "Stream Spoof", category = ModuleCategory.PLAYER, desc = "Hides the Minecraft window from supported capture APIs")
public class StreamSpoofModule extends ModuleBase {
    private final ModeSetting captureMode = new ModeSetting(this, "Capture Mode");
    private final ModeOption blackout = new ModeOption(this.captureMode, "Blackout").select();
    private final ModeOption exclude = new ModeOption(this.captureMode, "Exclude");
    private final ModeOption cleanGame = new ModeOption(this.captureMode, "Clean Game");
    private boolean open;
    private String name2 = "";
    private final EventListener<TickEvent> tickListener = this::onTick;
    private static final int id_6346 = 1072857178;
    private static final int id_6347 = 2037826474;

    @Override
    public void onEnable() {
        this.id_1805();
    }

    @Override
    public void onDisable() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        StreamSpoofRenderer.id_0881();
        this.open = false;
        this.name2 = "";
    }

    public boolean id_6353() {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return this.isEnabled() && this.captureMode.isSelected(this.cleanGame);
        }
    }

    private void id_1805() {
        if (this.captureMode.isSelected(this.cleanGame)) {
            StreamSpoofRenderer.id_0881();
            this.open = StreamSpoofWindow.isOpen();
            this.name2 = this.captureMode.getSelected().getName();
        } else {
            this.open = this.captureMode.isSelected(this.blackout) ? StreamSpoofWindow.id_6354() : StreamSpoofWindow.isOpen();
            this.name2 = this.captureMode.getSelected().getName();
        }
    }

    private void onTick(TickEvent event) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        String name = this.captureMode.getSelected().getName();
        if (!this.open || !this.name2.equals(name)) {
            this.id_1805();
        }
    }
}
