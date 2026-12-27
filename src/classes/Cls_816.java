package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import net.minecraft.text.Text;
import us.movy.moondlc.Moondlc;

public class Cls_816 {
    private static final int id_0309 = -1089526824;
    private static final int id_3264 = -64980945;

    private static Cls_714 id_5520(String var0) {
        return (Cls_714)(var0.length() > 1 ? Cls_714.id_0857(Cls_681.id_1398("commands.prefix.invalid_length")) : Cls_714.Cls_521(var0));
    }

    private void id_6436(Cls_041 var1) {
        String var2 = (String)var1.arguments().get(0);
        String var3 = (String)var1.arguments().get(1);
        Cls_812 var4 = Moondlc.getInstance().getCommandManager();
        String var5 = var4.id_4970();
        if (var2 == null) {
            id_0847.id_0848(Text.of(Cls_681.id_3153("commands.prefix.current", var5)));
        } else {
            String var6 = var2.toLowerCase();
            String var7 = var6;
            byte var8 = -1;
            switch (var7.hashCode()) {
                case -1352294148:
                    if (var7.equals("create")) {
                        var8 = 5;
                    }
                    break;
                case 113762:
                    if (var7.equals("set")) {
                        var8 = 4;
                    }
                    break;
                case 3322014:
                    if (var7.equals("list")) {
                        var8 = 0;
                    }
                    break;
                case 94746189:
                    if (var7.equals("clear")) {
                        var8 = 1;
                    }
                    break;
                case 108404047:
                    if (var7.equals("reset")) {
                        var8 = 3;
                    }
                    break;
                case 1544803905:
                    if (var7.equals("default")) {
                        var8 = 2;
                    }
            }

            switch (var8) {
                case 0:
                    id_0847.id_0848(Text.of(Cls_681.id_3153("commands.prefix.current", var5)));
                    break;
                case 1:
                case 2:
                case 3:
                    var4.id_4958(".");
                    id_0847.id_0848(Text.of(Cls_681.id_1398("commands.prefix.reset")));
                    break;
                case 4:
                case 5:
                    if (var3 == null || var3.isEmpty()) {
                        id_0847.id_0850(Text.of(Cls_681.id_1398("commands.prefix.empty")));
                        return;
                    }

                    var4.id_4958(var3);
                    id_0847.id_0848(Text.of(Cls_681.id_3153(
                                "commands.prefix.set",
                                var3
                            )));
            }
        }
    }

    private void id_3201(Cls_104 var1) {
        var1.WaypointsModule("commands.prefix.description").id_0854("action", Cls_816::id_11557).id_0854("new", Cls_816::id_11558).id_0855(this::id_6436);
    }

    public Cls_046 id_11484() {
        return Cls_104.id_0856("prefix", this::id_3201).id_0839();
    }

    private static void id_11557(Cls_142 var0) {
        var0.id_0827().id_0831("list", "clear", "default", "set", "create");
    }

    private static void id_11558(Cls_142 var0) {
        var0.id_0827().id_0828(Cls_816::id_5520);
    }
}
