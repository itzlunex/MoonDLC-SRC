package us.m0vy.moondlc.m0vyguard;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import net.minecraft.text.Text;

public enum ConfigAction {
    SAVE("save", "create", "add"),
    DELETE("delete", "remove", "del"),
    LIST("list"),
    LOAD("load", "use"),
    DIR("dir", "direction");

    private final List list;
    private static final ConfigAction[] VALUES = $values();
    private static final int id_2492 = 975622783;
    private static final int id_3149 = -1153990722;

    ConfigAction(String... parts) {
        this.list = Arrays.stream(parts).map(String::toLowerCase).collect(Collectors.toList());
    }

    public static Optional from(String text) {
        String text2 = text.toLowerCase();
        return Arrays.stream(values()).filter(x -> ConfigAction.lambdaFrom4(text2, x)).findFirst();
    }

    private static ConfigAction[] $values() {
        return new ConfigAction[]{SAVE, DELETE, LIST, LOAD, DIR};
    }

    private void saveConfig(String name) {
        if (name != null) {
            ConfigManager.getInstance().save(name);
            ChatUtil.sendMessage(
                Text.of(
                    Localization.id_3153("commands.config.saved", new Object[]{name})
                )
            );
        }
    }

    private static void lambdaCreateHandler0(String name) {
        if (name != null) {
            if (ConfigManager.getInstance().exists(name)) {
                ConfigManager.getInstance().delete(name);
                ChatUtil.sendMessage(Text.of("Config " + name + " removed."));
            } else {
                ChatUtil.addMessage(Text.of("Config not found."));
            }
        }
    }

    private static void lambdaCreateHandler1(String text) {
        List list = ConfigManager.getInstance().getStrings();
        if (list.isEmpty()) {
            ChatUtil.sendMessage(Text.of("Config list is empty."));
        } else {
            ChatUtil.sendMessage(Text.of("Config list: " + String.join(", ", list)));
        }
    }

    private static void lambdaCreateHandler2(String name) {
        if (name != null) {
            if (!ConfigManager.getInstance().exists(name)) {
                ChatUtil.addMessage(Text.of("Config not found."));
            } else {
                ConfigManager.getInstance().load(name);
                ChatUtil.sendMessage(Text.of("Loaded config: " + name));
            }
        }
    }

    private static void lambdaCreateHandler3(String text) {
        if (SystemUtil.id_3152(ClientPaths.ALTS_PATH)) {
            ChatUtil.sendMessage(Text.of("Opening configs folder..."));
        } else {
            ChatUtil.addMessage(Text.of("Failed to open configs folder."));
        }
    }

    public static List allNames() {
        return Arrays.stream(values()).map(ConfigAction::lambdaAllNames5).collect(Collectors.toList());
    }

    private static boolean lambdaFrom4(String text, ConfigAction x) {
        return x.list.contains(text);
    }

    private static String lambdaAllNames5(ConfigAction configAction) {
        return (String)configAction.list.getFirst();
    }

    public Consumer<String> createHandler() {
        return switch (this.ordinal()) {
            case 0 -> this::saveConfig;
            case 1 -> ConfigAction::lambdaCreateHandler0;
            case 2 -> ConfigAction::lambdaCreateHandler1;
            case 3 -> ConfigAction::lambdaCreateHandler2;
            case 4 -> ConfigAction::lambdaCreateHandler3;
            default -> throw new MatchException(null, null);
        };
    }
}
