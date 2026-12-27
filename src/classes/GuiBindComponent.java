package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;

public final class GuiBindComponent extends GuiBindBase {
    private final KeyBindSetting keyBindSetting;

    public GuiBindComponent(KeyBindSetting keyBindSetting, VisibilityCondition visible) {
        super(keyBindSetting.getName(), GuiComponentFactory.id_10698(keyBindSetting.getKey()), visible::visible);
        this.keyBindSetting = keyBindSetting;
    }

    public void id_10704() {
        if (LauncherSession.isVerified()) {
            super.id_8524(GuiComponentFactory.id_10698(this.keyBindSetting.getKey()));
            return;
        }

        LauncherSession.markUnverified();
        throw null;
    }

    @Override
    public String getKeyName() {
        return KeyCode.getKeyName(this.getKeyCode());
    }

    @Override
    public void addProperty(JsonObject json) {
    }

    @Override
    public void updateDefaultColor(JsonObject json) {
    }

    @Override
    public void id_8524(int keyCode) {
        this.keyBindSetting.updateKey(GuiComponentFactory.id_2341(keyCode));
        super.id_8524(keyCode);
    }

    @Override
    public int getKeyCode() {
        return GuiComponentFactory.id_10698((Integer)this.keyBindSetting.getKey());
    }
}
