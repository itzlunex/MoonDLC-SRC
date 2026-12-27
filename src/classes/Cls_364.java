package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import us.movy.moondlc.Moondlc;

public final class Cls_364 {
    private final List<Cls_513> Cls_243 = new ArrayList<>();
    private final Map Cls_786 = new IdentityHashMap();

    public List<Cls_513> id_6390() {
        this.Cls_614();

        for (Cls_513 var2 : this.Cls_243) {
            var2.refreshAnimations();
        }

        return this.Cls_243;
    }

    private static int id_5935(Cls_513 var0, Cls_513 var1) {
        return var0.getName().compareToIgnoreCase(var1.getName());
    }

    public void Cls_614() {
        List<IModule> var1 = Moondlc.getInstance().getModuleManager().id_1400();
        boolean var2 = false;

        for (IModule var4 : var1) {
            if (!var4.id_2794() && !this.Cls_786.containsKey(var4)) {
                Cls_513 var5 = new Cls_513(var4);
                this.Cls_786.put(var4, var5);
                this.Cls_243.add(var5);
                var2 = true;
            }
        }

        if (var2) {
            this.Cls_243.sort(Cls_364::id_5935);
        }
    }

    public void Cls_770() {
        Cls_716 var1 = Cls_126.getInstance().getFigmaMenuScreen();
        if (var1 != null && var1.Cls_077) {
            if (var1.id_6391 != null) {
                var1.id_6391.run();
            }

            if (var1.id_2465.id_5323() <= 0.01F) {
                var1.id_6391 = null;
                var1.Cls_077 = false;
                var1.id_2465.id_3027(0.0F);
                var1.id_2465.id_5862(0.0F);
            }
        }
    }
}
