package us.m0vy.moondlc.m0vyguard;

public class DefaultGuiModuleInfo implements GuiModuleInfo {
    public final GuiModuleAdapter guiModuleAdapter;

    public DefaultGuiModuleInfo(GuiModuleAdapter guiModuleAdapter) {
        this.guiModuleAdapter = guiModuleAdapter;
    }

    @Override
    public String name() {
        return this.guiModuleAdapter.name;
    }

    @Override
    public Class annotationType() {
        return GuiModuleInfo.class;
    }

    @Override
    public String description() {
        return this.guiModuleAdapter.description;
    }

    @Override
    public GuiCategory category() {
        return this.guiModuleAdapter.guiCategory;
    }
}
