package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import us.movy.moondlc.Moondlc;

public class Cls_035 {
    private static final int Cls_691 = -1278622601;
    private static final int id_0928 = -1661202197;

    private static void Cls_676(class_310 var0, Runnable var1) {
        var0.execute(var1);
    }

    private static Cls_046 id_0932(Cls_104 var0) {
        return var0.id_0839();
    }

    private static void id_0933() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        class_310.method_1551().method_1507(new Cls_445());
    }

    private static int id_0934(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private void id_0935(Cls_041 var1) {
        String var2 = var1.arguments().size() > 0 ? (String)id_0936(var1).get(0) : null;
        String var3 = id_0937(var1).size() > 1 ? (String)var1.arguments().get(1) : null;
        if (var2 == null || var2.equalsIgnoreCase("open")) {
            Cls_676(class_310.method_1551(), Cls_035::id_0933);
        } else if (id_0938(var2, "bind")) {
            if (var3 == null) {
                id_0847.id_0850(
                    class_2561.method_30163(
                        id_0939("Ꙟ這㶨콏飪櫔瑭Ƃ印㴞꺸塓\u05fc", 745665133, 292155862, id_0934(796566566, 7))
                            .concat("gui bind <key>")
                    )
                );
                return;
            }

            int var4 = Cls_119.id_0940(var3);
            if (var4 == -1) {
                id_0941(class_2561.method_30163("Key " + var3 + " not found."));
                return;
            }

            ClickGUIModule var5 = (ClickGUIModule)Moondlc.getInstance().getModuleManager().id_0006(ClickGUIModule.class);
            if (var5 != null) {
                var5.id_0942(var4);
                id_0847.id_0848(id_0943("Click GUI bound to " + Cls_119.id_0944(var4) + "."));
            } else {
                id_0945(class_2561.method_30163("Click GUI module not found."));
            }
        }
    }

    private static List id_0937(Cls_041 var0) {
        return var0.arguments();
    }

    private static boolean id_0946() {
        return Cls_834.id_0021();
    }

    public Cls_046 id_0947() {
        if (!id_0946()) {
            Cls_834.id_0022();
        }

        return id_0932(Cls_104.id_0856("clickgui", this::id_0948));
    }

    private void id_0948(Cls_104 var1) {
        if (!Cls_834.id_0025()) {
            var1.WaypointsModule("commands.clickgui.description").id_0854("action", Cls_035::id_0951).id_0854("key", Cls_035::id_0952).id_0855(this::id_0935);
            return;
        }

        throw null;
    }

    private static List id_0936(Cls_041 var0) {
        return var0.arguments();
    }

    private static boolean id_0938(String var0, String var1) {
        return var0.equalsIgnoreCase(var1);
    }

    private static void id_0945(class_2561 var0) {
        id_0847.id_0850(var0);
    }

    private static void id_0952(Cls_142 var0) {
        var0.id_0827().id_0828(Cls_714::Cls_521);
    }

    private static String Cls_186(String var0, int var1, int var2, int var3) {
        return id_0953(var0, var1, var2, var3);
    }

    private static String[] id_0950(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String id_0939(String var0, int var1, int var2, int var3) {
        return id_0953(var0, var1, var2, var3);
    }

    private static String id_0954(String var0, int var1, int var2, int var3) {
        return id_0953(var0, var1, var2, var3);
    }

    private static String id_0953(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ 176568743 ^ var2 - var5) + id_0928, 20) ^ Cls_691 + var5 * -1818698337);
        }

        return new String(var4);
    }

    private static void id_0941(class_2561 var0) {
        id_0847.id_0850(var0);
    }

    private static class_2561 id_0943(String var0) {
        return class_2561.method_30163(var0);
    }

    private static String id_0955(String var0, int var1, int var2, int var3) {
        return id_0953(var0, var1, var2, var3);
    }

    private static void id_0951(Cls_142 var0) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        var0.id_0827().id_0831("open", "bind");
    }

    private static String[] q3knu4sb59von(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }
}
