package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import us.movy.moondlc.Moondlc;

public final class GuiModuleManager {
    private final List<GuiModuleAdapter> guiModuleAdapters = new ArrayList<>();
    private final Map map = new IdentityHashMap();

    public List<GuiModuleAdapter> getGuiModuleAdapters() {
        this.Cls_614();

        for (GuiModuleAdapter guiModuleAdapter : this.guiModuleAdapters) {
            guiModuleAdapter.refreshAnimations();
        }

        return this.guiModuleAdapters;
    }

    private static int id_5935(GuiModuleAdapter guiModuleAdapter, GuiModuleAdapter guiModuleAdapter2) {
        return guiModuleAdapter.getName().compareToIgnoreCase(guiModuleAdapter2.getName());
    }

    public void Cls_614() {
        List<IModule> modules = Moondlc.getInstance().getModuleManager().getModules();
        boolean var2 = false;

        for (IModule module : modules) {
            if (!module.id_2794() && !this.map.containsKey(module)) {
                GuiModuleAdapter guiModuleAdapter = new GuiModuleAdapter(module);
                this.map.put(module, guiModuleAdapter);
                this.guiModuleAdapters.add(guiModuleAdapter);
                var2 = true;
            }
        }

        if (var2) {
            this.guiModuleAdapters.sort(GuiModuleManager::id_5935);
        }
    }

    public void Cls_770() {
        ModernClickGuiScreen figmaMenuScreen = GuiClient.getInstance().getFigmaMenuScreen();
        if (figmaMenuScreen != null && figmaMenuScreen.Cls_077) {
            if (figmaMenuScreen.action != null) {
                figmaMenuScreen.action.run();
            }

            if (figmaMenuScreen.guiAnimation.getCategoryIndex() <= 0.01F) {
                figmaMenuScreen.action = null;
                figmaMenuScreen.Cls_077 = false;
                figmaMenuScreen.guiAnimation.setValue(0.0F);
                figmaMenuScreen.guiAnimation.setCategoryIndex2(0.0F);
            }
        }
    }
}
