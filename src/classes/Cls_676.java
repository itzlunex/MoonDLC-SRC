package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import net.minecraft.util.Formatting;
import net.minecraft.text.Text;

public class Cls_676 {
    private static final int id_3807 = -697407292;
    private static final int id_7769 = -2004151531;

    private static void id_5299(Cls_142 var0) {
        var0.id_0827().id_0828(Cls_714::Cls_521);
    }

    public Cls_046 id_10144() {
        return Cls_104.id_0856("macro", this::id_10146).id_0839();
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
        String var2 = (String)var1.arguments().get(0);
        String var3 = (String)var1.arguments().get(1);
        String var4 = (String)var1.arguments().get(2);
        List var5 = (List)var1.arguments().get(3);
        Cls_343 var6 = Cls_343.Cls_342();
        String var7 = var2.toLowerCase();
        byte var8 = -1;
        switch (var7.hashCode()) {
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
                if (var7.equals("clear")) {
                    var8 = 2;
                }
        }

        switch (var8) {
            case 0:
                if (var3 == null || var4 == null || var5 == null || var5.isEmpty()) {
                    id_0847.id_0850(Text.of("Usage: .macro".concat(" add <name> <k").concat("ey> <message>")));
                    return;
                }

                int var9 = Cls_119.id_0940(var4);
                if (var9 == -1) {
                    id_0847.id_0850(Text.of("Key " + var4 + " not found!"));
                    return;
                }

                if (var6.id_3850(var3)) {
                    id_0847.id_0850(Text.of(
                            id_7884("防鰮駏ꂉ钯麇靂ꅁ镈鳢驢鿒鐲鷔预ꊬᚊᬑᤱ•ᓫṿម≱ᗈᲗ᪬\u1f16ፋᴚ\u181e\ue2ef홠\udbd5\uda67\ue0e9풚\udee6", Integer.reverse(695706458) ^ 1262993029, -382456356, 170679084)
                        ));
                    return;
                }

                String var10 = String.join(" ", var5);
                var6.Cls_457(var3, var10, var9);
                id_0847.id_0848(Text.of("Added macro named " + var3 + " with button " + var4 + " with command " + var10));
                break;
            case 1:
                if (var3 == null) {
                    id_0847.id_0850(
                        Text.of(
                            id_7884("妑恮困子圾愜哞廼媝忽噦尛塎抯卉崳\ud947\ue16d횦\udb91ힵ\ue235퐉\ude7e\udafe\udf53핤", Integer.reverse(-890526371) ^ -1661735954, -1895992994, 170679084)
                        )
                    );
                    return;
                }

                if (!var6.id_3850(var3)) {
                    id_0847.id_0850(Text.of("Macro with name '" + var3 + "' not found!"));
                    return;
                }

                var6.id_6115(var3);
                id_0847.id_0848(Text.of("Macro " + var3 + " was successfully deleted!"));
                break;
            case 2:
                var6.id_6114();
                id_0847.id_0848(
                    Text.of(
                        id_7884("絗瓗芋瞁箐疵耿穚绥獍腓祸糒", -1453976633, Integer.reverse(-902182504) ^ -1017449767, Integer.reverse(864518647) ^ -441599264)
                            .concat("re deleted.")
                    )
                );
                break;
            case 3:
                if (var6.id_6104().isEmpty()) {
                    id_0847.id_0848(
                        Text.of("List".concat(id_7884(
                                    "\ue051\uda79\udbd7훆\ue2af\ud89a\udd5f팗\udf44",
                                    Integer.reverse(2088614226) ^ 150185729,
                                    -162144132,
                                    170679084
                                )))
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
            Text.of(
                "Name: "
                    + Formatting.GRAY
                    + var0.getName()
                    + Formatting.RESET
                    + ", Command: "
                    + Formatting.GRAY
                    + var0.id_4801()
                    + Formatting.RESET
                    + ", Button: "
                    + Formatting.GRAY
                    + Cls_119.id_0944(var0.id_6111())
            )
        );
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
}
