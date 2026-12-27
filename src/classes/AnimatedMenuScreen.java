package us.m0vy.moondlc.m0vyguard;

import us.movy.moondlc.Moondlc;

public abstract class AnimatedMenuScreen extends UiScreen {
    protected final Animation animation = new Animation(350L, Easing.OVERSHOOT_STRONG);
    protected boolean id_0005 = false;

    public boolean isClosing() {
        return this.id_0005;
    }

    public void finishCloseAnimation() {
        this.id_0005 = true;
        MenuModule module = (MenuModule)Moondlc.getInstance().getModuleManager().getModule(MenuModule.class);
        if (module != null && module.isEnabled()) {
            module.setEnabledSilently(false);
        }

        if (Moondlc.getInstance().getMenuScreen() == this) {
            Moondlc.getInstance().setMenuScreen(null);
        }
    }

    public Animation getMenuAnimation() {
        return this.animation;
    }

    public void setClosing(boolean var1) {
        this.id_0005 = var1;
    }
}
