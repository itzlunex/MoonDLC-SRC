package us.m0vy.moondlc.m0vyguard;

import java.util.Objects;
import java.util.function.BooleanSupplier;

public class ModeOption {
    private final ModeSetting setting;
    private final String name;
    private final String text;
    private final Animation animation = new Animation(300L, Easing.EASE_IN_OUT);
    private final Animation animation2 = new Animation(300L, Easing.EASE_IN_OUT);
    private final BooleanSupplier condition;
    private AnimatedIcon animatedIcon;
    private AnimatedIcon animatedIcon2;
    private AnimatedIcon animatedIcon3;
    private boolean id_0857;

    public String getName() {
        return this.name;
    }

    public ModeOption(ModeSetting setting, String name) {
        this(setting, name, "", ModeOption::id_10755);
    }

    public ModeOption(ModeSetting setting, String name, String text, BooleanSupplier condition) {
        this.setting = setting;
        this.name = name;
        this.text = text;
        this.condition = condition;
        setting.updateSelected(this);
    }

    public ModeOption(ModeSetting setting, String name, String text) {
        this(setting, name, text, ModeOption::id_10756);
    }

    private static boolean id_10756() {
        return false;
    }

    public boolean isHidden() {
        return this.condition != null && this.condition.getAsBoolean();
    }

    public String id_10757() {
        return this.name;
    }

    public boolean isSelected() {
        return this.setting.getSelected() == this;
    }

    public ModeOption select() {
        this.setting.select(this);
        return this;
    }

    public boolean id_5311(Object algorithm) {
        if (algorithm == this) {
            return true;
        } else if (algorithm != null && algorithm.getClass() == this.getClass()) {
            ModeOption algorithm2 = (ModeOption)algorithm;
            return Objects.equals(this.setting, algorithm2.setting) && Objects.equals(this.name, algorithm2.name) && Objects.equals(this.text, algorithm2.text);
        } else {
            return false;
        }
    }

    private static boolean id_10755() {
        return false;
    }

    public BooleanSupplier getCondition() {
        return this.condition;
    }

    public int id_6540() {
        return Objects.hash(this.setting, this.name, this.text);
    }

    public void setAnimatedIcon2(AnimatedIcon animatedIcon) {
        this.animatedIcon2 = animatedIcon;
    }

    public void setAnimatedIcon3(AnimatedIcon animatedIcon) {
        this.animatedIcon3 = animatedIcon;
    }

    public void id_6791(boolean var1) {
        this.id_0857 = var1;
    }

    public ModeSetting getSetting() {
        return this.setting;
    }

    public Animation getAnimation() {
        return this.animation;
    }

    public boolean id_8998() {
        return this.id_0857;
    }

    public AnimatedIcon getAnimatedIcon() {
        return this.animatedIcon;
    }

    public void setAnimatedIcon(AnimatedIcon animatedIcon) {
        this.animatedIcon = animatedIcon;
    }

    public AnimatedIcon getAnimatedIcon2() {
        return this.animatedIcon2;
    }

    public Animation getAnimation2() {
        return this.animation2;
    }

    public String getText() {
        return this.text;
    }

    public AnimatedIcon getAnimatedIcon3() {
        return this.animatedIcon3;
    }
}
