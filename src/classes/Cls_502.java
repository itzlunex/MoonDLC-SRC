package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import us.movy.moondlc.Moondlc;

public class Cls_502 implements Cls_412 {
    private static final int id_8419 = 304144557;
    private static final int id_7069 = -272097380;

    public Cls_046 id_8421() {
        return Cls_104.id_2195("fakeplayer").VehicleBoostModule(new String[]{"fp"})
                .WaypointsModule(
                    "commands.fakeplayer.description"
                )
                .id_0854("action", Cls_502::id_8424)
                .id_0855(this::id_0053).id_0839();
    }

    private static void id_8424(Cls_142 var0) {
        var0.id_0831("add", "del");
    }

    private void id_0053(Cls_041 var1) {
        String var2 = (String)var1.arguments().getFirst();
        FakePlayerModule var3 = (FakePlayerModule)Moondlc.getInstance().getModuleManager().id_0006(FakePlayerModule.class);
        if (var3 != null) {
            String var4 = var2.toLowerCase();
            switch (var4) {
                case "add":
                    if (!var3.id_0007()) {
                        var3.id_1384(true, false);
                    } else {
                        var3.id_1384(false, false);
                        var3.id_1384(true, false);
                    }
                    break;
                case "del":
                    if (var3.id_0007()) {
                        var3.id_1384(false, false);
                    }
            }
        }
    }
}
