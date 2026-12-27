package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import java.util.Optional;

public final class ConfigCommand {
    private static ParameterValidator validator;
    private static final int id_7456 = -479563045;
    private static final int id_7457 = -2137814327;

    private void id_1086(CommandContext commandContext) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        ConfigAction arguments = (ConfigAction)commandContext.arguments().get(0);
        String arguments2 = (String)commandContext.arguments().get(1);
        arguments.createHandler().accept(arguments2);
    }

    private void id_7461(List allNames, CommandBuilder x2) {
        x2.computeCommandBuilder("cfg").description("commands.config.description").argument("action", ConfigCommand::setStrings).argument("id", x -> ConfigCommand.setStrings(allNames, x)).handler(this::id_1086);
    }

    public CommandNode getCommandNode() {
        List list = ConfigManager.getInstance().getStrings();
        return CommandBuilder.create("config", x -> this.id_7461(list, x)).build();
    }

    private static CommandResult computeCommandResult(String text) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        Optional optional = ConfigAction.from(text);
        return optional.isPresent() ? CommandResult.success((ConfigAction)optional.get()) : CommandResult.computeCommandErrorResult(Localization.translate("commands.config.invalid_action"));
    }

    private static void setStrings(ParameterBuilder parameterBuilder) {
        parameterBuilder.validator(ConfigCommand::computeCommandResult).setStrings(ConfigAction.allNames());
    }

    private static void setStrings(List allNames, ParameterBuilder x) {
        x.optional().validator(validator).setStrings(allNames);
    }
}
