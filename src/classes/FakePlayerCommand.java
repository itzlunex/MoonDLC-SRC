package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import us.movy.moondlc.Moondlc;

public class FakePlayerCommand implements ClientAccess {
    private static final int id_8419 = 304144557;
    private static final int id_7069 = -272097380;

    public CommandNode getCommandNode() {
        return CommandBuilder.createCommandBuilder("fakeplayer").computeCommandBuilder(new String[]{"fp"})
                .description(
                    "commands.fakeplayer.description"
                )
                .argument("action", FakePlayerCommand::computeParameterBuilder)
                .handler(this::id_0053).build();
    }

    private static void computeParameterBuilder(ParameterBuilder parameterBuilder) {
        parameterBuilder.computeParameterBuilder("add", "del");
    }

    private void id_0053(CommandContext commandContext) {
        String text = (String)commandContext.arguments().getFirst();
        FakePlayerModule module = (FakePlayerModule)Moondlc.getInstance().getModuleManager().getModule(FakePlayerModule.class);
        if (module != null) {
            String text2 = text.toLowerCase();
            switch (text2) {
                case "add":
                    if (!module.isEnabled()) {
                        module.setEnabled(true, false);
                    } else {
                        module.setEnabled(false, false);
                        module.setEnabled(true, false);
                    }
                    break;
                case "del":
                    if (module.isEnabled()) {
                        module.setEnabled(false, false);
                    }
            }
        }
    }
}
