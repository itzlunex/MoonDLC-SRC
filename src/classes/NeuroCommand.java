package us.m0vy.moondlc.m0vyguard;

import java.util.Locale;
import java.util.function.Consumer;
import net.minecraft.text.Text;

public final class NeuroCommand {
    private final NeuroRotationManager neuroRotationManager = NeuroRotationManager.getInstance();
    private static final int id_6474 = -2019545937;
    private static final int id_6475 = 1928054873;

    public CommandNode getCommandNode() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        this.neuroRotationManager.initialize();
        return CommandBuilder.createCommandBuilder("neuro").description("Records, trains and plays the learned Aura rotation").argument("action", p -> id_2758((ParameterBuilder)p))
            .handler(this::execute)
            .build();
    }

    private void execute(CommandContext commandContext) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        String text = ((String)commandContext.arguments().getFirst()).toLowerCase(Locale.ROOT);
        String text2 = text;
        byte var5 = -1;
        switch (text2.hashCode()) {
            case -934908847:
                if (text2.equals("record")) {
                    var5 = 0;
                }
                break;
            case -892481550:
                if (text2.equals("status")) {
                    var5 = 3;
                }
                break;
            case 3443508:
                if (text2.equals("play")) {
                    var5 = 4;
                }
                break;
            case 3540994:
                if (text2.equals("stop")) {
                    var5 = 1;
                }
                break;
            case 94746189:
                if (text2.equals("clear")) {
                    var5 = 2;
                }
        }
        String string = switch (var5) {
            case 0 -> this.neuroRotationManager.id_4215();
            case 1 -> this.neuroRotationManager.id_4227();
            case 2 -> this.neuroRotationManager.id_4207();
            case 3 -> this.neuroRotationManager.id_0005();
            case 4 -> this.neuroRotationManager.id_4229();
            default -> throw new IllegalArgumentException("Unsupported Neuro action: " + text);
        };
        ChatUtil.sendMessage(Text.of(string));
    }

    private static void id_2758(ParameterBuilder p) {
        if (!LauncherSession.isTampered()) {
            p.computeParameterBuilder("record", "stop", "clear", "status", "play");
            return;
        }

        throw null;
    }
}
