package us.m0vy.moondlc.m0vyguard;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import org.lwjgl.glfw.GLFW;
import us.movy.moondlc.Moondlc;

public class Cls_199 {
    private static final int id_1482 = 1756842441;
    private static final int id_3941 = 208901134;

    private static void id_3944(class_2561 var0) {
        id_0847.id_0850(var0);
    }

    public Cls_046 id_3945() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        List var1 = Moondlc.getInstance().getModuleManager().id_1400().stream().map(Cls_199::id_3946).toList();
        List var2 = this.id_3947();
        return id_3948(id_3303(Cls_242("bind", s -> id_3949((Cls_104)s)), "action", p -> id_3950((Cls_142)p)).id_0854("module", p -> id_3951(var1, (Cls_142)p)).id_0854("key", p -> id_3952(var2, (Cls_142)p)), this::id_3953).id_0839();
    }

    private static Cls_104 id_3303(Cls_104 var0, String var1, Consumer var2) {
        return var0.id_0854(var1, var2);
    }

    private int id_1651(String var1) {
        if (!Cls_834.id_0021()) {
            id_3954();
        }

        if (var1 != null && !var1.isBlank()) {
            var1 = var1.toUpperCase(Locale.ROOT).replace(" ", id_3955("몠", id_3956(-1432187823) ^ -239270916, 1201236092, -1139976426));

            try {
                return (Integer)GLFW.class.getDeclaredField("GLFW_KEY_" + var1).get(null);
            } catch (Exception var5) {
                return -1;
            }
        } else {
            return -1;
        }
    }

    private static Cls_104 id_3948(Cls_104 var0, Cls_719 var1) {
        return var0.id_0855(var1);
    }

    private static void id_3954() {
        Cls_834.id_0022();
    }

    private static List id_3959(Cls_041 var0) {
        return var0.arguments();
    }

    private static String id_3960(String var0, int var1, int var2, int var3) {
        return id_3955(var0, var1, var2, var3);
    }

    private static String Cls_426(String var0, int var1, int var2, int var3) {
        return id_3955(var0, var1, var2, var3);
    }

    private static class_2561 id_3961(String var0) {
        return class_2561.method_30163(var0);
    }

    private static void id_3951(List var0, Cls_142 var1) {
        var1.id_0827().id_0828(Cls_142.id_2802).id_2808(var0);
    }

    private static String id_3946(IModule var0) {
        return var0.getName().replace(" ", "");
    }

    private static void id_3949(Cls_104 var0) {
        var0.VehicleBoostModule("binds").WaypointsModule("Bind a module to a key");
    }

    private static void id_3950(Cls_142 var0) {
        if (Cls_834.id_0021()) {
            var0.id_0831("add", "delete", "remove", "create", "list");
            return;
        }

        Cls_834.id_0022();
        throw null;
    }

    private static void id_3952(List var0, Cls_142 var1) {
        var1.id_0827().id_0828(Cls_199::id_3962).id_2808(var0);
    }

    private void id_3953(Cls_041 var1) {
        String var2 = (String)id_3963(var1).getFirst();
        IModule var3 = (IModule)var1.arguments().get(1);
        String var4 = (String)id_3959(var1).get(2);
        if (var2.equalsIgnoreCase("list")) {
            List var5 = Moondlc.getInstance().getModuleManager().id_1400().stream().filter(Cls_199::id_3964).toList();
            if (var5.isEmpty()) {
                id_0847.id_0848(class_2561.method_30163("Bind list is empty"));
            } else {
                id_0847.id_0848(id_3965("Bind list:"));

                for (int var6 = 0; var6 < var5.size(); var6++) {
                    IModule var7 = (IModule)var5.get(var6);
                    id_0847.id_0848(
                        class_2561.method_30163(
                            id_3966(class_124.field_1080)
                                + "["
                                + (var6 + 1)
                                + "] "
                                + class_124.field_1068
                                + var7.getName()
                                + Cls_404(class_124.field_1080)
                                + " ("
                                + id_3556.id_3557(var7.id_2791())
                                + ")"
                        )
                    );
                }
            }
        } else if (var3 == null) {
            id_3944(class_2561.method_30163("Module not specified"));
        } else if (!var2.equalsIgnoreCase("add") && !id_3967(var2, "create")) {
            if (var2.equalsIgnoreCase("delete") || var2.equalsIgnoreCase("remove")) {
                var3.id_0942(-1);
                id_3968(id_3961("Bind removed from module " + var3.getName()));
            }
        } else {
            if (var4 == null) {
                id_0847.id_0850(class_2561.method_30163("Key not specified"));
                return;
            }

            int var10 = this.id_1651(var4);
            if (var10 == -1) {
                id_3969(class_2561.method_30163("Unknown key: " + var4));
                return;
            }

            var3.id_0942(var10);
            id_0847.id_0848(id_3970("Bind set to key " + id_3556.id_3557(var10)));
        }
    }

    private static boolean id_3964(IModule var0) {
        return var0.id_2791() != -1;
    }

    private static Cls_104 Cls_242(String var0, Consumer var1) {
        return Cls_104.id_0856(var0, var1);
    }

    private static String id_3971(String var0, int var1, int var2, int var3) {
        return id_3955(var0, var1, var2, var3);
    }

    private static String id_3955(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -590173321 ^ var2 - var5) + id_3941, 5) ^ id_1482 + var5 * -46875665);
        }

        return new String(var4);
    }

    private static List id_3963(Cls_041 var0) {
        return var0.arguments();
    }

    private static String id_3972(String var0, int var1, int var2, int var3) {
        return id_3955(var0, var1, var2, var3);
    }

    private static Cls_714 id_3962(String var0) {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return (Cls_714)(var0.isBlank() ? Cls_714.id_0857("key is empty") : Cls_714.Cls_521(var0));
        }
    }

    private static class_2561 id_3970(String var0) {
        return class_2561.method_30163(var0);
    }

    private static boolean id_3967(String var0, String var1) {
        return var0.equalsIgnoreCase(var1);
    }

    private List id_3947() {
        return Stream.of(id_3973(GLFW.class)).map(Field::getName).filter(Cls_199::id_3974).map(Cls_199::id_3975).filter(Cls_199::id_3976).collect(Collectors.toList());
    }

    private static boolean id_3974(String var0) {
        return var0.startsWith("GLFW_KEY_");
    }

    private static class_2561 id_3965(String var0) {
        return class_2561.method_30163(var0);
    }

    private static String id_3966(Object var0) {
        return String.valueOf(var0);
    }

    private static String Cls_404(Object var0) {
        return String.valueOf(var0);
    }

    private static void id_3968(class_2561 var0) {
        id_0847.id_0848(var0);
    }

    private static void id_3969(class_2561 var0) {
        id_0847.id_0850(var0);
    }

    private static int id_3956(int var0) {
        return Integer.reverse(var0);
    }

    private static String[] id_3958(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String[] a9kk5ond(String var0) {
        return var0.split("\u0003\u0017", -1);
    }

    private static String id_3975(String var0) {
        return var0.substring("GLFW_KEY_".length());
    }

    private static boolean id_3976(String var0) {
        return !var0.matches("LAST|UNKNOWN|WORLD_\\d+");
    }

    private static Field[] id_3973(Class var0) {
        return var0.getFields();
    }
}
