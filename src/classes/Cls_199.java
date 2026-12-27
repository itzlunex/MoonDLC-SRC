package us.m0vy.moondlc.m0vyguard;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.util.Formatting;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import us.movy.moondlc.Moondlc;

public class Cls_199 {
    private static final int id_1482 = 1756842441;
    private static final int id_3941 = 208901134;

    public Cls_046 id_3945() {
        if (Cls_834.id_0025()) {
            throw null;
        }

        List var1 = Moondlc.getInstance().getModuleManager().id_1400().stream().map(Cls_199::id_3946).toList();
        List var2 = this.id_3947();
        return Cls_104.id_0856("bind", s -> id_3949((Cls_104)s)).id_0854("action", p -> id_3950((Cls_142)p)).id_0854("module", p -> id_3951(var1, (Cls_142)p)).id_0854("key", p -> id_3952(var2, (Cls_142)p)).id_0855(this::id_3953).id_0839();
    }

    private int id_1651(String var1) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        if (var1 != null && !var1.isBlank()) {
            var1 = var1.toUpperCase(Locale.ROOT).replace(" ", id_3955("몠", Integer.reverse(-1432187823) ^ -239270916, 1201236092, -1139976426));

            try {
                return (Integer)GLFW.class.getDeclaredField("GLFW_KEY_" + var1).get(null);
            } catch (Exception var5) {
                return -1;
            }
        } else {
            return -1;
        }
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
        String var2 = (String)var1.arguments().getFirst();
        IModule var3 = (IModule)var1.arguments().get(1);
        String var4 = (String)var1.arguments().get(2);
        if (var2.equalsIgnoreCase("list")) {
            List var5 = Moondlc.getInstance().getModuleManager().id_1400().stream().filter(Cls_199::id_3964).toList();
            if (var5.isEmpty()) {
                id_0847.id_0848(Text.of("Bind list is empty"));
            } else {
                id_0847.id_0848(Text.of("Bind list:"));

                for (int var6 = 0; var6 < var5.size(); var6++) {
                    IModule var7 = (IModule)var5.get(var6);
                    id_0847.id_0848(
                        Text.of(
                            String.valueOf(Formatting.GRAY)
                                + "["
                                + (var6 + 1)
                                + "] "
                                + Formatting.WHITE
                                + var7.getName()
                                + String.valueOf(Formatting.GRAY)
                                + " ("
                                + id_3556.id_3557(var7.id_2791())
                                + ")"
                        )
                    );
                }
            }
        } else if (var3 == null) {
            id_0847.id_0850(Text.of("Module not specified"));
        } else if (!var2.equalsIgnoreCase("add") && !var2.equalsIgnoreCase("create")) {
            if (var2.equalsIgnoreCase("delete") || var2.equalsIgnoreCase("remove")) {
                var3.id_0942(-1);
                id_0847.id_0848(Text.of("Bind removed from module " + var3.getName()));
            }
        } else {
            if (var4 == null) {
                id_0847.id_0850(Text.of("Key not specified"));
                return;
            }

            int var10 = this.id_1651(var4);
            if (var10 == -1) {
                id_0847.id_0850(Text.of("Unknown key: " + var4));
                return;
            }

            var3.id_0942(var10);
            id_0847.id_0848(Text.of("Bind set to key " + id_3556.id_3557(var10)));
        }
    }

    private static boolean id_3964(IModule var0) {
        return var0.id_2791() != -1;
    }

    private static String id_3955(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -590173321 ^ var2 - var5) + id_3941, 5) ^ id_1482 + var5 * -46875665);
        }

        return new String(var4);
    }

    private static Cls_714 id_3962(String var0) {
        if (Cls_834.id_0025()) {
            throw null;
        } else {
            return (Cls_714)(var0.isBlank() ? Cls_714.id_0857("key is empty") : Cls_714.Cls_521(var0));
        }
    }

    private List id_3947() {
        return Stream.of(GLFW.class.getFields()).map(Field::getName).filter(Cls_199::id_3974).map(Cls_199::id_3975).filter(Cls_199::id_3976).collect(Collectors.toList());
    }

    private static boolean id_3974(String var0) {
        return var0.startsWith("GLFW_KEY_");
    }

    private static String id_3975(String var0) {
        return var0.substring("GLFW_KEY_".length());
    }

    private static boolean id_3976(String var0) {
        return !var0.matches("LAST|UNKNOWN|WORLD_\\d+");
    }
}
