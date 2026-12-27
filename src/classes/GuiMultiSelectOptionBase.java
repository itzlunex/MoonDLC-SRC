package us.m0vy.moondlc.m0vyguard;

public class GuiMultiSelectOptionBase {
    private boolean multiSelectOption2;
    private final String name;
    private final GuiAnimation guiAnimation = new GuiAnimation(250L, GuiEasing.CUBIC_OUT);

    public String getName() {
        return this.name;
    }

    public GuiMultiSelectOptionBase(String name, boolean multiSelectOption) {
        this.multiSelectOption2 = multiSelectOption;
        this.name = name;
    }

    public GuiMultiSelectOptionBase(GuiMultiSelectBase guiMultiSelectBase, String name, boolean multiSelectOption) {
        this.multiSelectOption2 = multiSelectOption;
        this.name = name;
        guiMultiSelectBase.list.add(this);
    }

    public void setMultiSelectOption2(boolean multiSelectOption) {
        this.multiSelectOption2 = multiSelectOption;
    }

    public GuiAnimation getGuiAnimation() {
        return this.guiAnimation;
    }

    public static GuiMultiSelectOptionBase createGuiMultiSelectOptionBase(String name, boolean multiSelectOption) {
        return new GuiMultiSelectOptionBase(name, multiSelectOption);
    }

    public boolean isMultiSelectOption() {
        return this.multiSelectOption2;
    }

    public void id_6053() {
        this.multiSelectOption2 = !this.multiSelectOption2;
    }

    public static GuiMultiSelectOptionBase createGuiMultiSelectOptionBase(String name) {
        return new GuiMultiSelectOptionBase(name, true);
    }
}
