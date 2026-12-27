package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import net.minecraft.util.Formatting;
import net.minecraft.text.Text;

public class MacroCommand {
    private static final int id_3807 = -697407292;
    private static final int id_7769 = -2004151531;

    private static void id_5299(ParameterBuilder parameterBuilder) {
        parameterBuilder.optional().validator(CommandResult::success);
    }

    public CommandNode getCommandNode() {
        return CommandBuilder.create("macro", this::id_10146).build();
    }

    private void id_10146(CommandBuilder commandBuilder) {
        if (LauncherSession.isVerified()) {
            commandBuilder.description("commands.macro.description")
                .argument("action", MacroCommand::computeParameterBuilder)
                .argument("name", MacroCommand::id_5299)
                .argument("key", MacroCommand::id_10148)
                .argument("message", MacroCommand::id_10149)
                .handler(this::execute);
            return;
        }

        LauncherSession.markUnverified();
        throw null;
    }

    private void execute(CommandContext commandContext) {
        String arguments = (String)commandContext.arguments().get(0);
        String arguments2 = (String)commandContext.arguments().get(1);
        String name = (String)commandContext.arguments().get(2);
        List arguments3 = (List)commandContext.arguments().get(3);
        MacroManager macroManager = MacroManager.getInstance();
        String arguments4 = arguments.toLowerCase();
        byte var8 = -1;
        switch (arguments4.hashCode()) {
            case -934610812:
                if (arguments4.equals("remove")) {
                    var8 = 1;
                }
                break;
            case 96417:
                if (arguments4.equals("add")) {
                    var8 = 0;
                }
                break;
            case 3322014:
                if (arguments4.equals("list")) {
                    var8 = 3;
                }
                break;
            case 94746189:
                if (arguments4.equals("clear")) {
                    var8 = 2;
                }
        }

        switch (var8) {
            case 0:
                if (arguments2 == null || name == null || arguments3 == null || arguments3.isEmpty()) {
                    ChatUtil.addMessage(Text.of("Usage: .macro add <name> <key> <message>"));
                    return;
                }

                int keyCode = KeyNameUtil.getKeyCode(name);
                if (keyCode == -1) {
                    ChatUtil.addMessage(Text.of("Key " + name + " not found!"));
                    return;
                }

                if (macroManager.hasMacro(arguments2)) {
                    ChatUtil.addMessage(Text.of(
                            "A macro with this name already exists!"
                        ));
                    return;
                }

                String content = String.join(" ", arguments3);
                macroManager.Cls_457(arguments2, content, keyCode);
                ChatUtil.sendMessage(Text.of("Added macro named " + arguments2 + " with button " + name + " with command " + content));
                break;
            case 1:
                if (arguments2 == null) {
                    ChatUtil.addMessage(
                        Text.of(
                            "Usage: .macro remove <name>"
                        )
                    );
                    return;
                }

                if (!macroManager.hasMacro(arguments2)) {
                    ChatUtil.addMessage(Text.of("Macro with name '" + arguments2 + "' not found!"));
                    return;
                }

                macroManager.id_6115(arguments2);
                ChatUtil.sendMessage(Text.of("Macro " + arguments2 + " was successfully deleted!"));
                break;
            case 2:
                macroManager.id_6114();
                ChatUtil.sendMessage(
                    Text.of(
                        "All macros were deleted."
                    )
                );
                break;
            case 3:
                if (macroManager.getMacros().isEmpty()) {
                    ChatUtil.sendMessage(
                        Text.of("List is empty")
                    );
                    return;
                }

                getMacros(macroManager).forEach(MacroCommand::execute);
        }
    }

    private static void execute(Macro macro) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        ChatUtil.sendMessage(
            Text.of(
                "Name: "
                    + Formatting.GRAY
                    + macro.getName()
                    + Formatting.RESET
                    + ", Command: "
                    + Formatting.GRAY
                    + macro.getContent()
                    + Formatting.RESET
                    + ", Button: "
                    + Formatting.GRAY
                    + KeyNameUtil.getKeyName(macro.getKeyCode())
            )
        );
    }

    private static void computeParameterBuilder(ParameterBuilder parameterBuilder) {
        parameterBuilder.computeParameterBuilder("add", "remove", "clear", "list");
    }

    private static void id_10148(ParameterBuilder parameterBuilder) {
        parameterBuilder.optional().validator(CommandResult::success);
    }

    private static List<Macro> getMacros(MacroManager macroManager) {
        return macroManager.getMacros();
    }

    private static void id_10149(ParameterBuilder parameterBuilder) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        parameterBuilder.optional().getParameterBuilder().validator(CommandResult::success);
    }
}
