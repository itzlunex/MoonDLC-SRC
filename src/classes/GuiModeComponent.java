package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.util.List;

public final class GuiModeComponent extends GuiModeBase {
    private final ModeSetting modeSetting;

    public GuiModeComponent(ModeSetting modeSetting, VisibilityCondition visible) {
        super(modeSetting.getName(), visible::visible, modeSetting.getOptions().stream().map(ModeOption::getName).toArray(GuiModeComponent::computeParts));
        this.modeSetting = modeSetting;
        this.id_1204();
    }

    @Override
    public boolean id_1205(String text) {
        return this.getSelectedName().equalsIgnoreCase(text);
    }

    private static String[] computeParts(int var0) {
        return new String[var0];
    }

    public void id_1204() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        List options = this.modeSetting.getOptions();
        int var2 = options.indexOf(this.modeSetting.getSelected());
        if (var2 < 0 || var2 >= this.getGuiModeOptions().size()) {
            var2 = 0;
        }

        if (!this.getGuiModeOptions().isEmpty()) {
            super.updateGuiModeOption((GuiModeOption)this.getGuiModeOptions().get(var2));
        }
    }

    @Override
    public void addProperty(JsonObject json) {
    }

    @Override
    public void updateDefaultColor(JsonObject json) {
    }

    @Override
    public void updateGuiModeOption(GuiModeOption guiModeOptions) {
        if (guiModeOptions != null) {
            int var2 = this.getGuiModeOptions().indexOf(guiModeOptions);
            if (var2 >= 0 && var2 < this.modeSetting.getOptions().size()) {
                this.modeSetting.select((ModeOption)this.modeSetting.getOptions().get(var2));
            }

            super.updateGuiModeOption(guiModeOptions);
        }
    }

    @Override
    public void select(String text) {
        for (ModeOption option : this.modeSetting.getOptions()) {
            if (option.getName().equalsIgnoreCase(text)) {
                this.modeSetting.select(option);
                break;
            }
        }

        this.id_1204();
    }

    @Override
    public String getSelectedName() {
        return this.modeSetting.getSelected() == null ? "" : this.modeSetting.getSelected().getName();
    }
}
