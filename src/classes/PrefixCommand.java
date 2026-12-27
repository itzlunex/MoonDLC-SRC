package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import net.minecraft.text.Text;
import us.movy.moondlc.Moondlc;

public class PrefixCommand {
    private static final int id_0309 = -1089526824;
    private static final int id_3264 = -64980945;

    private static CommandResult computeCommandResult(String value) {
        return (CommandResult)(value.length() > 1 ? CommandResult.computeCommandErrorResult(Localization.translate("commands.prefix.invalid_length")) : CommandResult.success(value));
    }

    private void execute(CommandContext commandContext) {
        String arguments = (String)commandContext.arguments().get(0);
        String arguments2 = (String)commandContext.arguments().get(1);
        CommandManager commandManager = Moondlc.getInstance().getCommandManager();
        String arguments22 = commandManager.getArguments2();
        if (arguments == null) {
            ChatUtil.sendMessage(Text.of(Localization.id_3153("commands.prefix.current", arguments22)));
        } else {
            String arguments3 = arguments.toLowerCase();
            String arguments32 = arguments3;
            byte var8 = -1;
            switch (arguments32.hashCode()) {
                case -1352294148:
                    if (arguments32.equals("create")) {
                        var8 = 5;
                    }
                    break;
                case 113762:
                    if (arguments32.equals("set")) {
                        var8 = 4;
                    }
                    break;
                case 3322014:
                    if (arguments32.equals("list")) {
                        var8 = 0;
                    }
                    break;
                case 94746189:
                    if (arguments32.equals("clear")) {
                        var8 = 1;
                    }
                    break;
                case 108404047:
                    if (arguments32.equals("reset")) {
                        var8 = 3;
                    }
                    break;
                case 1544803905:
                    if (arguments32.equals("default")) {
                        var8 = 2;
                    }
            }

            switch (var8) {
                case 0:
                    ChatUtil.sendMessage(Text.of(Localization.id_3153("commands.prefix.current", arguments22)));
                    break;
                case 1:
                case 2:
                case 3:
                    commandManager.setArguments2(".");
                    ChatUtil.sendMessage(Text.of(Localization.translate("commands.prefix.reset")));
                    break;
                case 4:
                case 5:
                    if (arguments2 == null || arguments2.isEmpty()) {
                        ChatUtil.addMessage(Text.of(Localization.translate("commands.prefix.empty")));
                        return;
                    }

                    commandManager.setArguments2(arguments2);
                    ChatUtil.sendMessage(Text.of(Localization.id_3153(
                                "commands.prefix.set",
                                arguments2
                            )));
            }
        }
    }

    private void id_3201(CommandBuilder commandBuilder) {
        commandBuilder.description("commands.prefix.description").argument("action", PrefixCommand::computeParameterBuilder).argument("new", PrefixCommand::id_11558).handler(this::execute);
    }

    public CommandNode getCommandNode() {
        return CommandBuilder.create("prefix", this::id_3201).build();
    }

    private static void computeParameterBuilder(ParameterBuilder parameterBuilder) {
        parameterBuilder.optional().computeParameterBuilder("list", "clear", "default", "set", "create");
    }

    private static void id_11558(ParameterBuilder parameterBuilder) {
        parameterBuilder.optional().validator(PrefixCommand::computeCommandResult);
    }
}
