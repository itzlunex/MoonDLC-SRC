package us.m0vy.moondlc.m0vyguard;

import java.util.Objects;
import java.util.function.BooleanSupplier;

public class MultiSelectOption {
    private final MultiSelectSetting setting;
    private final String text;
    private final String text2;
    private final Animation animation = new Animation(300L, Easing.EASE_IN_OUT);
    private final Animation animation2 = new Animation(300L, Easing.EASE_IN_OUT);
    private final Animation animation3 = new Animation(300L, Easing.OVERSHOOT_STRONG);
    private float id_9962;
    private boolean id_2302;
    private final BooleanSupplier condition;
    private AnimatedIcon animatedIcon;
    private AnimatedIcon animatedIcon2;
    private AnimatedIcon animatedIcon3;
    private boolean id_9963;

    public String getName() {
        return this.text;
    }

    public MultiSelectOption(MultiSelectSetting setting, String text) {
        this(setting, text, "", MultiSelectOption::id_9964);
    }

    public MultiSelectOption(MultiSelectSetting setting, String text, String text2, BooleanSupplier condition) {
        this.setting = setting;
        this.text = text;
        this.text2 = text2;
        this.condition = condition;
        setting.id_0530(this);
    }

    public MultiSelectOption(MultiSelectSetting setting, String text, String text2) {
        this(setting, text, text2, MultiSelectOption::id_9965);
    }

    public boolean id_0520() {
        return this.id_2302;
    }

    public MultiSelectOption getMultiSelectOption() {
        if (this.id_2302) {
            return this;
        }

        if (this.setting.getSelected().contains(this)) {
            if (this.setting.getSelected().size() > this.setting.id_0531()) {
                this.setting.getSelected().remove(this);
            }
        } else {
            this.setting.getSelected().add(this);
        }

        return this;
    }

    public boolean isSelected() {
        return this.setting.getSelected().contains(this);
    }

    public boolean id_5271() {
        return this.id_9963;
    }

    public AnimatedIcon getAnimatedIcon() {
        return this.animatedIcon;
    }

    public void id_6522(float var1) {
        this.id_9962 = var1;
    }

    public float id_9966() {
        return this.id_9962;
    }

    public BooleanSupplier getCondition() {
        return this.condition;
    }

    public AnimatedIcon getAnimatedIcon2() {
        return this.animatedIcon2;
    }

    private static boolean id_9965() {
        return false;
    }

    public void id_9969(boolean var1) {
        this.id_2302 = var1;
    }

    public MultiSelectSetting getSetting() {
        return this.setting;
    }

    private static boolean id_9964() {
        return false;
    }

    public void setAnimatedIcon3(AnimatedIcon animatedIcon) {
        this.animatedIcon3 = animatedIcon;
    }

    public MultiSelectOption id_9970() {
        this.id_2302 = true;
        this.setting.id_0526(this);
        return this;
    }

    public boolean id_1373(Object object) {
        if (object == this) {
            return true;
        } else if (object != null && object.getClass() == this.getClass()) {
            MultiSelectOption multiSelectOption = (MultiSelectOption)object;
            return Objects.equals(this.setting, multiSelectOption.setting) && Objects.equals(this.text, multiSelectOption.text) && Objects.equals(this.text2, multiSelectOption.text2);
        } else {
            return false;
        }
    }

    public Animation getAnimation2() {
        return this.animation2;
    }

    public MultiSelectOption select() {
        if (!this.setting.getSelected().contains(this)) {
            this.setting.getSelected().add(this);
        }

        return this;
    }

    public Animation getAnimation3() {
        return this.animation3;
    }

    public void id_9973(boolean var1) {
        this.id_9963 = var1;
    }

    public String getText2() {
        return this.text2;
    }

    public void setAnimatedIcon(AnimatedIcon animatedIcon) {
        this.animatedIcon = animatedIcon;
    }

    public int id_9975() {
        return Objects.hash(this.setting, this.text, this.text2);
    }

    public AnimatedIcon getAnimatedIcon3() {
        return this.animatedIcon3;
    }

    public boolean isHidden() {
        return this.condition != null && this.condition.getAsBoolean();
    }

    public String getText() {
        return this.text;
    }

    public void setAnimatedIcon2(AnimatedIcon animatedIcon) {
        this.animatedIcon2 = animatedIcon;
    }

    public Animation getAnimation() {
        return this.animation;
    }
}
