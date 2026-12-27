package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import us.movy.moondlc.Moondlc;

public class ClickGuiCommand {
    private static final int Cls_691 = -1278622601;
    private static final int id_0928 = -1661202197;

    private static void setScreen() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        MinecraftClient.getInstance().setScreen(new ClickGuiScreen());
    }

    private void execute(CommandContext commandContext) {
        String text = commandContext.arguments().size() > 0 ? (String)commandContext.arguments().get(0) : null;
        String name = commandContext.arguments().size() > 1 ? (String)commandContext.arguments().get(1) : null;
        if (text == null || text.equalsIgnoreCase("open")) {
            MinecraftClient.getInstance().execute(ClickGuiCommand::setScreen);
        } else if (text.equalsIgnoreCase("bind")) {
            if (name == null) {
                ChatUtil.addMessage(
                    Text.of(
                        "Usage: .clickgui bind <key>"
                    )
                );
                return;
            }

            int key = KeyNameUtil.getKeyCode(name);
            if (key == -1) {
                ChatUtil.addMessage(Text.of("Key " + name + " not found."));
                return;
            }

            ClickGUIModule module = (ClickGUIModule)Moondlc.getInstance().getModuleManager().getModule(ClickGUIModule.class);
            if (module != null) {
                module.setKey(key);
                ChatUtil.sendMessage(Text.of("Click GUI bound to " + KeyNameUtil.getKeyName(key) + "."));
            } else {
                ChatUtil.addMessage(Text.of("Click GUI module not found."));
            }
        }
    }

    public CommandNode getCommandNode() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        return CommandBuilder.create("clickgui", this::id_0948).build();
    }

    private void id_0948(CommandBuilder commandBuilder) {
        if (!LauncherSession.isTampered()) {
            commandBuilder.description("commands.clickgui.description").argument("action", ClickGuiCommand::computeParameterBuilder).argument("key", ClickGuiCommand::id_0952).handler(this::execute);
            return;
        }

        throw null;
    }

    private static void id_0952(ParameterBuilder parameterBuilder) {
        parameterBuilder.optional().validator(CommandResult::success);
    }

    private static void computeParameterBuilder(ParameterBuilder parameterBuilder) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        parameterBuilder.optional().computeParameterBuilder("open", "bind");
    }
}
