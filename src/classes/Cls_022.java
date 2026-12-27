package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import java.util.function.Consumer;
import net.minecraft.text.Text;
import org.joml.Vector2i;

public class Cls_022 {
    private static final int id_0822 = 974333709;
    private static final int id_0823 = -228086306;

    private static void id_0825(Cls_142 var0) {
        var0.id_0827().id_0828(Cls_022::id_0829);
    }

    private static void id_0830(Cls_142 var0) {
        var0.id_0831("add", "off");
    }

    private static void NoClipModule(Cls_142 var0) {
        var0.id_0827().id_0828(Cls_022::id_0833);
    }

    public Cls_046 id_0048() {
        return Cls_104.id_0856("gps", p -> this.id_0838((Cls_104)p))
            .id_0839();
    }

    private void id_0842(Cls_041 var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        String var2 = (String)var1.arguments().get(0);
        Integer var3 = (Integer)var1.arguments().get(1);
        Integer var4 = (Integer)var1.arguments().get(2);
        Cls_706 var5 = Cls_706.id_0845();
        if (var2.equalsIgnoreCase("off")) {
            if (var5.id_0846() == null) {
                id_0847.id_0848(Text.of("What are you trying to turn off?"));
            } else {
                var5.id_0852(null);
                id_0847.id_0848(Text.of("Route successfully deleted."));
            }
        } else if (var2.equalsIgnoreCase("add")) {
            if (var3 == null || var4 == null) {
                id_0847.id_0850(Text.of("Usage: .gps add <x> <z>"));
                return;
            }

            if (var3 == 0 && var4 == 0) {
                id_0847.id_0850(
                    Text.of(
                        "You can't set a route to zero coordinates."
                    )
                );
            } else {
                Vector2i var6 = new Vector2i(var3, var4);
                if (var5.id_0846() != null && var5.id_0846().equals(var6)) {
                    id_0847.id_0848(Text.of("This point is already in the route."));
                } else {
                    var5.id_0852(var6);
                    id_0847.id_0848(Text.of("Route set: " + var6.x + " " + var6.y));
                }
            }
        }
    }

    private void id_0838(Cls_104 var1) {
        var1.WaypointsModule("commands.gps.description").id_0854("action", Cls_022::id_0830).id_0854("x", Cls_022::id_0825).id_0854("z", Cls_022::NoClipModule).id_0855(this::id_0842);
    }

    private static Cls_714 id_0829(String var0) {
        try {
            return Cls_714.Cls_521(Integer.parseInt(var0));
        } catch (NumberFormatException var4) {
            return Cls_714.id_0857("'" + var0 + "' is not a number");
        }
    }

    private static Cls_714 id_0833(String var0) {
        try {
            return Cls_714.Cls_521(Integer.parseInt(var0));
        } catch (NumberFormatException var4) {
            return Cls_714.id_0857("'" + var0 + "' is not a number");
        }
    }
}
