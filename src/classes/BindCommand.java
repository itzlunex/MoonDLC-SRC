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

public class BindCommand {
    private static final int id_1482 = 1756842441;
    private static final int id_3941 = 208901134;

    public CommandNode getCommandNode() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        List allNames = Moondlc.getInstance().getModuleManager().getModules().stream().map(BindCommand::replace).toList();
        List allNames2 = this.id_3947();
        return CommandBuilder.create("bind", s -> id_3949((CommandBuilder)s)).argument("action", p -> id_3950((ParameterBuilder)p)).argument("module", p -> setStrings(allNames, (ParameterBuilder)p)).argument("key", p -> id_3952(allNames2, (ParameterBuilder)p)).handler(this::execute).build();
    }

    private int computeDeclaredField(String arguments2) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (arguments2 != null && !arguments2.isBlank()) {
            arguments2 = arguments2.toUpperCase(Locale.ROOT).replace(" ", "_");

            try {
                return (Integer)GLFW.class.getDeclaredField("GLFW_KEY_" + arguments2).get(null);
            } catch (Exception exception) {
                return -1;
            }
        } else {
            return -1;
        }
    }

    private static void setStrings(List allNames, ParameterBuilder p) {
        p.optional().validator(ParameterBuilder.VALIDATOR).setStrings(allNames);
    }

    private static String replace(IModule module) {
        return module.getName().replace(" ", "");
    }

    private static void id_3949(CommandBuilder s) {
        s.computeCommandBuilder("binds").description("Bind a module to a key");
    }

    private static void id_3950(ParameterBuilder p) {
        if (LauncherSession.isVerified()) {
            p.computeParameterBuilder("add", "delete", "remove", "create", "list");
            return;
        }

        LauncherSession.markUnverified();
        throw null;
    }

    private static void id_3952(List allNames, ParameterBuilder p) {
        p.optional().validator(BindCommand::computeCommandResult).setStrings(allNames);
    }

    private void execute(CommandContext commandContext) {
        String text = (String)commandContext.arguments().getFirst();
        IModule arguments = (IModule)commandContext.arguments().get(1);
        String arguments2 = (String)commandContext.arguments().get(2);
        if (text.equalsIgnoreCase("list")) {
            List modules = Moondlc.getInstance().getModuleManager().getModules().stream().filter(BindCommand::id_3964).toList();
            if (modules.isEmpty()) {
                ChatUtil.sendMessage(Text.of("Bind list is empty"));
            } else {
                ChatUtil.sendMessage(Text.of("Bind list:"));

                for (int i = 0; i < modules.size(); i++) {
                    IModule modules2 = (IModule)modules.get(i);
                    ChatUtil.sendMessage(
                        Text.of(
                            String.valueOf(Formatting.GRAY)
                                + "["
                                + (i + 1)
                                + "] "
                                + Formatting.WHITE
                                + modules2.getName()
                                + String.valueOf(Formatting.GRAY)
                                + " ("
                                + KeyUtil.computeKey(modules2.getKey())
                                + ")"
                        )
                    );
                }
            }
        } else if (arguments == null) {
            ChatUtil.addMessage(Text.of("Module not specified"));
        } else if (!text.equalsIgnoreCase("add") && !text.equalsIgnoreCase("create")) {
            if (text.equalsIgnoreCase("delete") || text.equalsIgnoreCase("remove")) {
                arguments.setKey(-1);
                ChatUtil.sendMessage(Text.of("Bind removed from module " + arguments.getName()));
            }
        } else {
            if (arguments2 == null) {
                ChatUtil.addMessage(Text.of("Key not specified"));
                return;
            }

            int key = this.computeDeclaredField(arguments2);
            if (key == -1) {
                ChatUtil.addMessage(Text.of("Unknown key: " + arguments2));
                return;
            }

            arguments.setKey(key);
            ChatUtil.sendMessage(Text.of("Bind set to key " + KeyUtil.computeKey(key)));
        }
    }

    private static boolean id_3964(IModule module) {
        return module.getKey() != -1;
    }

    private static CommandResult computeCommandResult(String value) {
        if (LauncherSession.isTampered()) {
            throw null;
        } else {
            return (CommandResult)(value.isBlank() ? CommandResult.computeCommandErrorResult("key is empty") : CommandResult.success(value));
        }
    }

    private List id_3947() {
        return Stream.of(GLFW.class.getFields()).map(Field::getName).filter(BindCommand::id_3974).map(BindCommand::id_3975).filter(BindCommand::id_3976).collect(Collectors.toList());
    }

    private static boolean id_3974(String text) {
        return text.startsWith("GLFW_KEY_");
    }

    private static String id_3975(String text) {
        return text.substring("GLFW_KEY_".length());
    }

    private static boolean id_3976(String text) {
        return !text.matches("LAST|UNKNOWN|WORLD_\\d+");
    }
}
