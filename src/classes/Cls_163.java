package us.m0vy.moondlc.m0vyguard;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import net.minecraft.text.Text;

public enum Cls_163 {
    id_3144("save", "create", "add"),
    id_3145("delete", "remove", "del"),
    id_3146("list"),
    id_2901("load", "use"),
    id_3147("dir", "direction");

    private final List id_3148;
    private static final Cls_163[] Cls_629 = $values();
    private static final int id_2492 = 975622783;
    private static final int id_3149 = -1153990722;

    Cls_163(String... var3) {
        this.id_3148 = Arrays.stream(var3).map(String::toLowerCase).collect(Collectors.toList());
    }

    public static Optional from(String var0) {
        String var1 = var0.toLowerCase();
        return Arrays.stream(values()).filter(x -> Cls_163.deobf_lambda_from_4(var1, x)).findFirst();
    }

    private static Cls_163[] $values() {
        return new Cls_163[]{id_3144, id_3145, id_3146, id_2901, id_3147};
    }

    private void saveConfig(String var1) {
        if (var1 != null) {
            Cls_067.id_0873().id_1240(var1);
            id_0847.id_0848(
                Text.of(
                    Cls_681.id_3153("commands.co"
                            .concat(
                                s7708ceiw("꓂ꕟ\uabefꩴ껖꼶꦳\ua8c9뭡맵", 508288437, 357563535, Integer.rotateLeft(-2117909842, 28))
                            ), new Object[]{var1})
                )
            );
        }
    }

    private static void deobf_lambda_createHandler_0(String var0) {
        if (var0 != null) {
            if (Cls_067.id_0873().id_1375(var0)) {
                Cls_067.id_0873().id_1227(var0);
                id_0847.id_0848(Text.of("Config " + var0 + " removed."));
            } else {
                id_0847.id_0850(Text.of("Config not found."));
            }
        }
    }

    private static void deobf_lambda_createHandler_1(String var0) {
        List var1 = Cls_067.id_0873().id_1392();
        if (var1.isEmpty()) {
            id_0847.id_0848(Text.of("Config list is empty."));
        } else {
            id_0847.id_0848(Text.of("Config list: " + String.join(", ", var1)));
        }
    }

    private static void deobf_lambda_createHandler_2(String var0) {
        if (var0 != null) {
            if (!Cls_067.id_0873().id_1375(var0)) {
                id_0847.id_0850(Text.of("Config not found."));
            } else {
                Cls_067.id_0873().id_0874(var0);
                id_0847.id_0848(Text.of("Loaded config: " + var0));
            }
        }
    }

    private static void deobf_lambda_createHandler_3(String var0) {
        if (Cls_470.id_3152(Cls_096.id_0220)) {
            id_0847.id_0848(Text.of("Opening configs folder..."));
        } else {
            id_0847.id_0850(Text.of("Failed to open configs folder."));
        }
    }

    public static List allNames() {
        return Arrays.stream(values()).map(Cls_163::deobf_lambda_allNames_5).collect(Collectors.toList());
    }

    private static String s7708ceiw(String var0, int var1, int var2, int var3) {
        char[] var4 = var0.toCharArray();

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (char)(var4[var5] ^ Integer.rotateRight((var1 ^ var3 ^ -77041496 ^ var2 - var5) + id_3149, 24) ^ id_2492 + var5 * 2130116715);
        }

        return new String(var4);
    }

    private static boolean deobf_lambda_from_4(String var0, Cls_163 var1) {
        return var1.id_3148.contains(var0);
    }

    private static String deobf_lambda_allNames_5(Cls_163 var0) {
        return (String)var0.id_3148.getFirst();
    }

    public Consumer<String> createHandler() {
        return switch (this.ordinal()) {
            case 0 -> this::saveConfig;
            case 1 -> Cls_163::deobf_lambda_createHandler_0;
            case 2 -> Cls_163::deobf_lambda_createHandler_1;
            case 3 -> Cls_163::deobf_lambda_createHandler_2;
            case 4 -> Cls_163::deobf_lambda_createHandler_3;
            default -> throw new MatchException(null, null);
        };
    }
}
