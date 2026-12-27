package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import net.minecraft.class_2561;
import us.movy.moondlc.Moondlc;

public class Cls_816 {
    private static final int id_0309 = -1089526824;
    private static final int id_3264 = -64980945;

    private static String id_6127(String var0, int var1, int var2, int var3) {
        return id_11547(var0, var1, var2, var3);
    }

    private static void id_7323(class_2561 var0) {
        id_0847.id_0850(var0);
    }

    private static Cls_714 id_5520(String var0) {
        return (Cls_714)(var0.length() > 1 ? Cls_714.id_0857(Cls_681.id_1398("commands.prefix.invalid_length")) : Cls_714.Cls_521(var0));
    }

    private void id_6436(Cls_041 var1) {
        String var2 = (String)var1.arguments().get(0);
        String var3 = (String)id_6935(var1).get(1);
        Cls_812 var4 = id_7153().getCommandManager();
        String var5 = var4.id_4970();
        if (var2 == null) {
            id_0847.id_0848(class_2561.method_30163(Cls_681.id_3153("commands.prefix.current", var5)));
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
                    if (Cls_366(var7, id_6127("펚평팧", 1781946643, -799766690, id_11548(1408277255) ^ -624202568))) {
                        var8 = 4;
                    }
                    break;
                case 3322014:
                    if (var7.equals(id_5684("ᗍᖍᕨᔪ", -2036658477, id_11549(-1516101678, 21), 974283634))) {
                        var8 = 0;
                    }
                    break;
                case 94746189:
                    if (var7.equals("clear")) {
                        var8 = 1;
                    }
                    break;
                case 108404047:
                    if (var7.equals(id_11547("㏄㎖㍿㌬㋶", -1659394545, 54880004, id_2521(-1777449315) ^ -2089807077))) {
                        var8 = 3;
                    }
                    break;
                case 1544803905:
                    if (var7.equals(id_11547("ᷞᶚᵦᴤ\u1cfbᲿᱠ", 889862737, id_10027(-1508878219) ^ 1625027841, id_11550(-1797433899) ^ -1850156965))) {
                        var8 = 2;
                    }
            }

            switch (var8) {
                case 0:
                    id_0847.id_0848(id_0583(Cls_681.id_3153("commands.prefix.current", var5)));
                    break;
                case 1:
                case 2:
                case 3:
                    var4.id_4958(".");
                    id_0847.id_0848(class_2561.method_30163(Cls_681.id_1398("commands.prefix.reset")));
                    break;
                case 4:
                case 5:
                    if (var3 == null || id_11551(var3)) {
                        id_7323(id_11552(id_11553(id_11554("commands.", "prefix.empty"))));
                        return;
                    }

                    var4.id_4958(var3);
                    id_11555(
                        id_11556(
                            Cls_681.id_3153(
                                "commands."
                                    .concat(
                                        id_11547(
                                            "\uf748\uf70f\uf7e7\uf7a1\uf665\uf629\uf6b8\uf6a8\uf685\uf551",
                                            1981893795,
                                            id_10473(-226319066) ^ 234390576,
                                            974283634
                                        )
                                    ),
                                var3
                            )
                        )
                    );
            }
        }
    }

    private static int id_10473(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_8134(String var0, int var1, int var2, int var3) {
        return id_11547(var0, var1, var2, var3);
    }

    private static int id_2521(int var0) {
        return Integer.reverse(var0);
    }

    private static class_2561 id_0583(String var0) {
        return class_2561.method_30163(var0);
    }

    private void id_3201(Cls_104 var1) {
        var1.WaypointsModule("commands.prefix.description").id_0854("action", Cls_816::id_11557).id_0854("new", Cls_816::id_11558).id_0855(this::id_6436);
    }

    private static List id_6935(Cls_041 var0) {
        return var0.arguments();
    }

    private static String id_5684(String var0, int var1, int var2, int var3) {
        return id_11547(var0, var1, var2, var3);
    }

    public Cls_046 id_11484() {
        return id_6327(Cls_104.id_0856("prefix", this::id_3201));
    }

    private static String id_11547(String var0, int var1, int var2, int var3) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -282649278 ^ var2 - var5) + id_3264, 7) ^ id_0309 + var5 * -1319043131);
        }

        return new String(var4);
    }

    private static void id_11557(Cls_142 var0) {
        var0.id_0827().id_0831("list", "clear", "default", "set", "create");
    }

    private static void id_11558(Cls_142 var0) {
        var0.id_0827().id_0828(Cls_816::id_5520);
    }

    private static String id_11560(String var0, int var1, int var2, int var3) {
        return id_11547(var0, var1, var2, var3);
    }

    private static Cls_046 id_6327(Cls_104 var0) {
        return var0.id_0839();
    }

    private static int id_11549(int var0, int var1) {
        return Integer.rotateLeft(var0, var1);
    }

    private static int id_10027(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_2342(String var0, int var1, int var2, int var3) {
        return id_11547(var0, var1, var2, var3);
    }

    private static void id_11555(class_2561 var0) {
        id_0847.id_0848(var0);
    }

    private static int id_11548(int var0) {
        return Integer.reverse(var0);
    }

    private static String[] id_1534(String var0) {
        return var0.split("\u0005\u001b", -1);
    }

    private static boolean Cls_366(String var0, Object var1) {
        return var0.equals(var1);
    }

    private static class_2561 id_11556(String var0) {
        return class_2561.method_30163(var0);
    }

    private static boolean id_11551(String var0) {
        return var0.isEmpty();
    }

    private static String id_11561(String var0, int var1, int var2, int var3) {
        return id_11547(var0, var1, var2, var3);
    }

    private static int id_11550(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_11553(String var0) {
        return Cls_681.id_1398(var0);
    }

    private static String[] thhjbrr1(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    private static String id_11562(String var0, int var1, int var2, int var3) {
        return id_11547(var0, var1, var2, var3);
    }

    private static class_2561 id_11552(String var0) {
        return class_2561.method_30163(var0);
    }

    private static String id_11554(String var0, String var1) {
        return var0.concat(var1);
    }

    private static Moondlc id_7153() {
        return Moondlc.getInstance();
    }
}
