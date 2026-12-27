package us.m0vy.moondlc.m0vyguard;

import java.util.List;

public class CategoryButton {
    private final MenuCategory menuCategory;
    private final List list;
    private final Animation animation = new Animation(500L, Easing.OVERSHOOT_STRONG);
    private AnimatedIcon animatedIcon;
    private float id_1109;

    public CategoryButton(MenuCategory menuCategory, List list) {
        this.menuCategory = menuCategory;
        this.list = list;
    }

    public Animation getAnimation() {
        return this.animation;
    }

    public void setAnimatedIcon(AnimatedIcon animatedIcon) {
        this.animatedIcon = animatedIcon;
    }

    public float id_2566() {
        return this.id_1109;
    }

    public List<ModuleCard> getList() {
        return this.list;
    }

    public void id_2065(float var1) {
        this.id_1109 = var1;
    }

    public AnimatedIcon getAnimatedIcon() {
        return this.animatedIcon;
    }

    public MenuCategory getMenuCategory() {
        return this.menuCategory;
    }
}
