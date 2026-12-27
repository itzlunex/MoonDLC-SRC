package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import net.minecraft.class_124;
import net.minecraft.class_2561;

public class Cls_676 {
    private static final int id_3807 = -697407292;
    private static final int id_7769 = -2004151531;

    private static boolean id_10141(String var0, Object var1) {
        return var0.equals(var1);
    }

    private static String id_10142(String var0, int var1, int var2, int var3) {
        return id_7884(var0, var1, var2, var3);
    }

    private static List id_10143(Cls_041 var0) {
        return var0.arguments();
    }

    private static void id_5299(Cls_142 var0) {
        var0.id_0827().id_0828(Cls_714::Cls_521);
    }

    private static int id_0556(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_7254(String var0, int var1, int var2, int var3) {
        return id_7884(var0, var1, var2, var3);
    }

    private static String[] id_9963(String var0) {
        String[] var1 = new String[5];
        int var2 = 0;

        for (int var3 = 0; var3 < 5; var3++) {
            char var4 = var0.charAt(var2++);
            var1[var3] = var0.substring(var2, var2 + var4);
            var2 += var4;
        }

        return var1;
    }

    public Cls_046 id_10144() {
        return id_10145(Cls_104.id_0856("macro", this::id_10146));
    }

    private void id_10146(Cls_104 var1) {
        if (Cls_834.id_0021()) {
            var1.WaypointsModule("commands.macro.description")
                .id_0854("action", Cls_676::id_10147)
                .id_0854("name", Cls_676::id_5299)
                .id_0854("key", Cls_676::id_10148)
                .id_0854("message", Cls_676::id_10149)
                .id_0855(this::id_10150);
            return;
        }

        Cls_834.id_0022();
        throw null;
    }

    private void id_10150(Cls_041 var1) {
        String var2 = (String)id_10151(var1).get(0);
        String var3 = (String)Cls_700(var1).get(1);
        String var4 = (String)var1.arguments().get(2);
        List var5 = (List)id_10143(var1).get(3);
        Cls_343 var6 = Cls_343.Cls_342();
        String var7 = var2.toLowerCase();
        byte var8 = -1;
        switch (id_6313(var7)) {
            case -934610812:
                if (var7.equals("remove")) {
                    var8 = 1;
                }
                break;
            case 96417:
                if (var7.equals("add")) {
                    var8 = 0;
                }
                break;
            case 3322014:
                if (var7.equals("list")) {
                    var8 = 3;
                }
                break;
            case 94746189:
                if (id_10141(var7, "clear")) {
                    var8 = 2;
                }
        }

        switch (var8) {
            case 0:
                if (var3 == null || var4 == null || var5 == null || var5.isEmpty()) {
                    id_0847.id_0850(class_2561.method_30163(id_10152("Usage: .macro", " add <name> <k").concat("ey> <message>")));
                    return;
                }

                int var9 = Cls_119.id_0940(var4);
                if (var9 == -1) {
                    id_0847.id_0850(class_2561.method_30163("Key " + var4 + " not found!"));
                    return;
                }

                if (id_10153(var6, var3)) {
                    id_10154(
                        class_2561.method_30163(
                            id_10155(
                                "防鰮駏ꂉ钯麇靂ꅁ镈鳢驢鿒鐲鷔预ꊬᚊᬑᤱ•ᓫṿម≱ᗈᲗ᪬\u1f16ፋᴚ\u181e\ue2ef홠\udbd5\uda67\ue0e9풚\udee6",
                                id_0273(695706458) ^ 1262993029,
                                -382456356,
                                170679084
                            )
                        )
                    );
                    return;
                }

                String var10 = String.join(" ", var5);
                var6.Cls_457(var3, var10, var9);
                id_0847.id_0848(class_2561.method_30163("Added macro named " + var3 + " with button " + var4 + " with command " + var10));
                break;
            case 1:
                if (var3 == null) {
                    id_0847.id_0850(
                        class_2561.method_30163(
                            id_7254(
                                "妑恮困子圾愜哞廼媝忽噦尛塎抯卉崳\ud947\ue16d횦\udb91ힵ\ue235퐉\ude7e\udafe\udf53핤",
                                id_3359(-890526371) ^ -1661735954,
                                -1895992994,
                                170679084
                            )
                        )
                    );
                    return;
                }

                if (!id_10156(var6, var3)) {
                    id_0847.id_0850(class_2561.method_30163("Macro with name '" + var3 + "' not found!"));
                    return;
                }

                var6.id_6115(var3);
                id_9851(class_2561.method_30163("Macro " + var3 + " was successfully deleted!"));
                break;
            case 2:
                id_10157(var6);
                id_0847.id_0848(
                    class_2561.method_30163(
                        id_7884("絗瓗芋瞁箐疵耿穚绥獍腓祸糒", -1453976633, id_0556(-902182504) ^ -1017449767, id_10158(864518647) ^ -441599264)
                            .concat("re deleted.")
                    )
                );
                break;
            case 3:
                if (var6.id_6104().isEmpty()) {
                    id_0847.id_0848(
                        id_10159(
                            id_10160(
                                "List",
                                id_7884(
                                    "\ue051\uda79\udbd7훆\ue2af\ud89a\udd5f팗\udf44",
                                    id_10161(2088614226) ^ 150185729,
                                    -162144132,
                                    170679084
                                )
                            )
                        )
                    );
                    return;
                }

                id_10162(var6).forEach(Cls_676::id_10163);
        }
    }

    private static void id_10163(Cls_800 var0) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        id_0847.id_0848(
            class_2561.method_30163(
                "Name: "
                    + class_124.field_1080
                    + var0.getName()
                    + class_124.field_1070
                    + ", Command: "
                    + class_124.field_1080
                    + var0.id_4801()
                    + class_124.field_1070
                    + ", Button: "
                    + class_124.field_1080
                    + Cls_119.id_0944(var0.id_6111())
            )
        );
    }

    private static void id_10154(class_2561 var0) {
        id_0847.id_0850(var0);
    }

    private static int id_0273(int var0) {
        return Integer.reverse(var0);
    }

    private static void id_10157(Cls_343 var0) {
        var0.id_6114();
    }

    private static void id_10147(Cls_142 var0) {
        var0.id_0831("add", "remove", "clear", "list");
    }

    private static void id_10148(Cls_142 var0) {
        var0.id_0827().id_0828(Cls_714::Cls_521);
    }

    private static String id_7884(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ (Integer.reverse((var1 ^ var3 ^ 1796038968) + var2 ^ var5 * -439349031) ^ id_3807) + id_7769);
        }

        return new String(var4);
    }

    private static boolean id_10156(Cls_343 var0, String var1) {
        return var0.id_3850(var1);
    }

    private static String id_10164(String var0, int var1, int var2, int var3) {
        return id_7884(var0, var1, var2, var3);
    }

    private static String id_10155(String var0, int var1, int var2, int var3) {
        return id_7884(var0, var1, var2, var3);
    }

    private static String id_10165(String var0, int var1, int var2, int var3) {
        return id_7884(var0, var1, var2, var3);
    }

    private static boolean id_10153(Cls_343 var0, String var1) {
        return var0.id_3850(var1);
    }

    private static String id_10152(String var0, String var1) {
        return var0.concat(var1);
    }

    private static int id_10158(int var0) {
        return Integer.reverse(var0);
    }

    private static String id_10160(String var0, String var1) {
        return var0.concat(var1);
    }

    private static List id_10151(Cls_041 var0) {
        return var0.arguments();
    }

    private static class_2561 id_10159(String var0) {
        return class_2561.method_30163(var0);
    }

    private static List<Cls_800> id_10162(Cls_343 var0) {
        return var0.id_6104();
    }

    private static void id_10149(Cls_142 var0) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
            throw null;
        }

        var0.id_0827().id_2812().id_0828(Cls_714::Cls_521);
    }

    private static int id_10161(int var0) {
        return Integer.reverse(var0);
    }

    private static List Cls_700(Cls_041 var0) {
        return var0.arguments();
    }

    private static Cls_046 id_10145(Cls_104 var0) {
        return var0.id_0839();
    }

    private static int id_3359(int var0) {
        return Integer.reverse(var0);
    }

    private static int id_6313(String var0) {
        return var0.hashCode();
    }

    private static void id_9851(class_2561 var0) {
        id_0847.id_0848(var0);
    }

    private static String[] n0a75clleb7igx(String var0) {
        return var0.split("\b\u001b", -1);
    }
}
