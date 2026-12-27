package us.m0vy.moondlc.m0vyguard;

import us.movy.moondlc.Moondlc;

public class ModuleTickDispatcher implements EventListener<TickEvent> {
    public void onEvent(TickEvent event) {
        for (IModule module : Moondlc.getInstance().getModuleManager().getModules()) {
            if (module.isEnabled()) {
                module.ncK();
            }
        }

        ConfigManager.getInstance().id_1399();
    }
}
