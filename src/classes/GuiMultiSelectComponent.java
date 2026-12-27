package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;

public final class GuiMultiSelectComponent extends GuiMultiSelectBase {
    private final MultiSelectSetting multiSelectSetting;

    public GuiMultiSelectComponent(MultiSelectSetting multiSelectSetting, VisibilityCondition visible) {
        super(multiSelectSetting.getName());
        this.multiSelectSetting = multiSelectSetting;
        this.setSupplier(visible::visible);

        for (MultiSelectOption multiSelectOption : multiSelectSetting.getOptions()) {
            this.getGuiMultiSelectOptionBases().add(new GuiMultiSelectOption(multiSelectSetting, multiSelectOption));
        }

        this.id_10507();
    }

    @Override
    public void addProperty(JsonObject json) {
    }

    public void id_10507() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        for (GuiMultiSelectOptionBase guiMultiSelectOptionBase : this.getGuiMultiSelectOptionBases()) {
            if (guiMultiSelectOptionBase instanceof GuiMultiSelectOption guiMultiSelectOption) {
                guiMultiSelectOption.setMultiSelectOption2();
            }
        }
    }

    @Override
    public void updateDefaultColor(JsonObject json) {
    }
}
