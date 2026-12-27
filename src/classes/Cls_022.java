package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import java.util.function.Consumer;
import net.minecraft.class_2561;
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

    private static String id_0832(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 1722532118) + var2 ^ var5 * 291484177) ^ id_0822) + id_0823);
        }

        return new String(var4);
    }

    private static void NoClipModule(Cls_142 var0) {
        var0.id_0827().id_0828(Cls_022::id_0833);
    }

    private static int id_0834(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static int id_0835(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static class_2561 id_0836(String var0) {
        return class_2561.method_30163(var0);
    }

    public Cls_046 id_0048() {
        return id_0837(
                id_0832("顁뻮쒙", id_0835(-707659798, 25), -689472405, 2026634784),
                p -> this.id_0838((Cls_104)p)
            )
            .id_0839();
    }

    private void id_0842(Cls_041 var1) {
        if (!Cls_834.id_0021()) {
            id_0843();
        }

        String var2 = (String)var1.arguments().get(0);
        Integer var3 = (Integer)id_0844(var1).get(1);
        Integer var4 = (Integer)var1.arguments().get(2);
        Cls_706 var5 = Cls_706.id_0845();
        if (var2.equalsIgnoreCase("off")) {
            if (var5.id_0846() == null) {
                id_0847.id_0848(class_2561.method_30163("What are you trying to turn off?"));
            } else {
                Cls_171(var5, null);
                id_0847.id_0848(id_0849("Route successfully deleted."));
            }
        } else if (var2.equalsIgnoreCase("add")) {
            if (var3 == null || var4 == null) {
                id_0847.id_0850(id_0836("Usage: .gps add <x> <z>"));
                return;
            }

            if (var3 == 0 && var4 == 0) {
                id_0847.id_0850(
                    class_2561.method_30163(
                        "You can't set a "
                            .concat(
                                id_0832(
                                    "粨\ue23d\ue1e3\ue4da幙捔悼┯ᾫ⋙ꅂ",
                                    id_0834(1111240212, 7),
                                    609640430,
                                    335381514
                                )
                            )
                            .concat("ro coordinates.")
                    )
                );
            } else {
                Vector2i var6 = new Vector2i(var3, var4);
                if (var5.id_0846() != null && id_0851(var5.id_0846(), var6)) {
                    id_0847.id_0848(class_2561.method_30163("This point is already in the route."));
                } else {
                    var5.id_0852(var6);
                    id_0853(class_2561.method_30163("Route set: " + var6.x + " " + var6.y));
                }
            }
        }
    }

    private void id_0838(Cls_104 var1) {
        var1.WaypointsModule("commands.gps.description").id_0854("action", Cls_022::id_0830).id_0854("x", Cls_022::id_0825).id_0854("z", Cls_022::NoClipModule).id_0855(this::id_0842);
    }

    private static Cls_104 id_0837(String var0, Consumer var1) {
        return Cls_104.id_0856(var0, var1);
    }

    private static List id_0844(Cls_041 var0) {
        return var0.arguments();
    }

    private static class_2561 id_0849(String var0) {
        return class_2561.method_30163(var0);
    }

    private static void id_0853(class_2561 var0) {
        id_0847.id_0848(var0);
    }

    private static boolean id_0851(Vector2i var0, Object var1) {
        return var0.equals(var1);
    }

    private static Cls_714 id_0829(String var0) {
        try {
            return Cls_714.Cls_521(Integer.parseInt(var0));
        } catch (NumberFormatException var4) {
            return Cls_714.id_0857("'" + var0 + "' is not a number");
        }
    }

    private static String id_0858(String var0, int var1, int var2, int var3) {
        return id_0832(var0, var1, var2, var3);
    }

    private static String id_0859(String var0, int var1, int var2, int var3) {
        return id_0832(var0, var1, var2, var3);
    }

    private static String[] id_0841(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static Cls_714 id_0833(String var0) {
        try {
            return Cls_714.Cls_521(Integer.parseInt(var0));
        } catch (NumberFormatException var4) {
            return Cls_714.id_0857("'" + var0 + "' is not a number");
        }
    }

    private static void id_0843() {
        Cls_834.id_0022();
    }

    private static void Cls_171(Cls_706 var0, Vector2i var1) {
        var0.id_0852(var1);
    }
}
