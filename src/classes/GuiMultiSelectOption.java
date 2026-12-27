package us.m0vy.moondlc.m0vyguard;

public final class GuiMultiSelectOption extends GuiMultiSelectOptionBase {
    private final MultiSelectSetting multiSelectSetting;
    private final MultiSelectOption multiSelectOption;

    public GuiMultiSelectOption(MultiSelectSetting multiSelectSetting, MultiSelectOption multiSelectOption) {
        super(multiSelectOption.getName(), multiSelectOption.isSelected());
        this.multiSelectSetting = multiSelectSetting;
        this.multiSelectOption = multiSelectOption;
    }

    @Override
    public void setMultiSelectOption2(boolean multiSelectOption) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        if (multiSelectOption != this.multiSelectOption.isSelected()) {
            this.multiSelectOption.getMultiSelectOption();
        }

        super.setMultiSelectOption2(multiSelectOption);
    }

    public void setMultiSelectOption2() {
        super.setMultiSelectOption2(this.multiSelectOption.isSelected());
    }

    @Override
    public boolean isMultiSelectOption() {
        return this.multiSelectOption.isSelected();
    }

    @Override
    public void id_6053() {
        this.multiSelectOption.getMultiSelectOption();
        this.setMultiSelectOption2();
    }
}
