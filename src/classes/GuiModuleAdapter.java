package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonObject;
import java.util.List;

public class GuiModuleAdapter implements GuiClientHolder, Comparable<GuiModuleAdapter> {
    private final IModule module;
    public final String name;
    public final GuiCategory guiCategory;
    public final String description;
    private final List list;
    private final GuiAnimation guiAnimation = new GuiAnimation(250L, GuiEasing.CUBIC_OUT);
    private final GuiAnimation guiAnimation2 = new GuiAnimation(250L, GuiEasing.CUBIC_OUT);
    private final GuiModuleInfo defaultGuiModuleInfo;

    public String getName() {
        return this.name;
    }

    public GuiModuleAdapter(IModule module) {
        this.module = module;
        this.name = module.getName();
        this.guiCategory = convertCategory(module.getCategory());
        this.description = module.getDescription();
        this.list = GuiComponentFactory.id_8497(module.getSettings());
        this.defaultGuiModuleInfo = new DefaultGuiModuleInfo(this);
    }

    public int compareTo(GuiModuleAdapter guiModuleAdapter) {
        return guiModuleAdapter.getName().compareToIgnoreCase(this.name);
    }

    public void load(JsonObject json) {
    }

    public boolean isEnabled() {
        return this.module.isEnabled();
    }

    public JsonObject save() {
        return new JsonObject();
    }

    public IModule getSource() {
        return this.module;
    }

    public GuiModuleInfo getInfo() {
        return this.defaultGuiModuleInfo;
    }

    public GuiCategory getCategory() {
        return this.guiCategory;
    }

    public void setToggled(boolean enabled) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        this.module.setEnabled(enabled, true);
    }

    public void onDisable() {
        if (LauncherSession.isVerified()) {
            this.module.setEnabled(false, true);
            return;
        }

        LauncherSession.markUnverified();
        throw null;
    }

    public void onEnable() {
        this.module.setEnabled(true, true);
    }

    public void setKeyCode(int keyCode) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        this.module.setKey(toMoonBind(keyCode));
    }

    public int getKeyCode() {
        return toJavelinBind(this.module.getKey());
    }

    private static int toMoonBind(int keyCode) {
        if (keyCode == -1) {
            return -999;
        } else {
            return keyCode >= 0 && keyCode <= 4 ? keyCode - 100 : keyCode;
        }
    }

    public void setEnabled(boolean enabled) {
        this.module.setEnabled(enabled, true);
    }

    public void refreshAnimations() {
        this.guiAnimation.animate(this.isEnabled());
        GuiComponentFactory.id_6666(this.list);
    }

    private static GuiCategory convertCategory(ModuleCategory category) {
        if (category == null) {
            return GuiCategory.MISC;
        }

        return switch (GuiCategorySwitchMap.id_1416[category.ordinal()]) {
            case 1 -> GuiCategory.COMBAT;
            case 2 -> GuiCategory.MOVEMENT;
            case 3 -> GuiCategory.PLAYER;
            case 4 -> GuiCategory.RENDER;
            case 5 -> GuiCategory.MISC;
            default -> throw new MatchException(null, null);
        };
    }

    private static int toJavelinBind(int key) {
        if (key == -999) {
            return -1;
        } else {
            return key >= (-100) && key <= -96
                ? key + 100
                : key;
        }
    }

    public GuiAnimation getDescAnimation() {
        return this.guiAnimation2;
    }

    public GuiAnimation getAnimation() {
        return this.guiAnimation;
    }

    public List<GuiComponent> getSettings() {
        return this.list;
    }

    public void toggle() {
        this.module.toggle();
    }
}
