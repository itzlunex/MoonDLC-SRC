package us.m0vy.moondlc.m0vyguard;

import java.util.Objects;

public class GuiModeOption {
    private final GuiModeBase guiModeBase;
    private final String text;
    private final String text2;
    private final GuiAnimation guiAnimation = new GuiAnimation(250L, GuiEasing.CUBIC_OUT);

    public String getName() {
        return this.text;
    }

    public GuiModeOption(GuiModeBase guiModeBase, String text) {
        this.guiModeBase = guiModeBase;
        this.text = text;
        this.text2 = "";
        if (guiModeBase.guiModeOptions.isEmpty()) {
            this.getGuiModeOption();
        }

        guiModeBase.guiModeOptions.add(this);
    }

    public GuiModeOption(GuiModeBase guiModeBase, String text, String text2) {
        this.guiModeBase = guiModeBase;
        this.text = text;
        this.text2 = text2;
        if (guiModeBase.guiModeOptions.isEmpty()) {
            this.getGuiModeOption();
        }

        guiModeBase.guiModeOptions.add(this);
    }

    public int id_9743() {
        return Objects.hash(this.guiModeBase, this.text, this.text2);
    }

    public String getText2() {
        return this.text2;
    }

    public GuiModeBase getGuiModeBase() {
        return this.guiModeBase;
    }

    public String getText() {
        return this.text;
    }

    public GuiAnimation getGuiAnimation() {
        return this.guiAnimation;
    }

    public boolean isSelected() {
        return this.guiModeBase.getGuiModeOption() == this;
    }

    public GuiModeOption getGuiModeOption() {
        this.guiModeBase.updateGuiModeOption(this);
        return this;
    }

    public boolean id_4179(Object object) {
        if (object == this) {
            return true;
        } else if (object != null && object.getClass() == this.getClass()) {
            GuiModeOption guiModeOption = (GuiModeOption)object;
            return Objects.equals(this.guiModeBase, guiModeOption.guiModeBase) && Objects.equals(this.text, guiModeOption.text) && Objects.equals(this.text2, guiModeOption.text2);
        } else {
            return false;
        }
    }
}
