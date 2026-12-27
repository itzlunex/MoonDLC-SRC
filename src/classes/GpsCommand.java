package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import java.util.function.Consumer;
import net.minecraft.text.Text;
import org.joml.Vector2i;

public class GpsCommand {
    private static final int id_0822 = 974333709;
    private static final int id_0823 = -228086306;

    private static void id_0825(ParameterBuilder parameterBuilder) {
        parameterBuilder.optional().validator(GpsCommand::computeCommandResult);
    }

    private static void computeParameterBuilder(ParameterBuilder parameterBuilder) {
        parameterBuilder.computeParameterBuilder("add", "off");
    }

    private static void NoClipModule(ParameterBuilder parameterBuilder) {
        parameterBuilder.optional().validator(GpsCommand::id_0833);
    }

    public CommandNode getCommandNode() {
        return CommandBuilder.create("gps", p -> this.id_0838((CommandBuilder)p))
            .build();
    }

    private void execute(CommandContext commandContext) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        String arguments = (String)commandContext.arguments().get(0);
        Integer arguments2 = (Integer)commandContext.arguments().get(1);
        Integer arguments3 = (Integer)commandContext.arguments().get(2);
        GpsArrow gpsArrow = GpsArrow.getInstance();
        if (arguments.equalsIgnoreCase("off")) {
            if (gpsArrow.getVector2i() == null) {
                ChatUtil.sendMessage(Text.of("What are you trying to turn off?"));
            } else {
                gpsArrow.setVector2i(null);
                ChatUtil.sendMessage(Text.of("Route successfully deleted."));
            }
        } else if (arguments.equalsIgnoreCase("add")) {
            if (arguments2 == null || arguments3 == null) {
                ChatUtil.addMessage(Text.of("Usage: .gps add <x> <z>"));
                return;
            }

            if (arguments2 == 0 && arguments3 == 0) {
                ChatUtil.addMessage(
                    Text.of(
                        "You can't set a route to zero coordinates."
                    )
                );
            } else {
                Vector2i vector2i = new Vector2i(arguments2, arguments3);
                if (gpsArrow.getVector2i() != null && gpsArrow.getVector2i().equals(vector2i)) {
                    ChatUtil.sendMessage(Text.of("This point is already in the route."));
                } else {
                    gpsArrow.setVector2i(vector2i);
                    ChatUtil.sendMessage(Text.of("Route set: " + vector2i.x + " " + vector2i.y));
                }
            }
        }
    }

    private void id_0838(CommandBuilder p) {
        p.description("commands.gps.description").argument("action", GpsCommand::computeParameterBuilder).argument("x", GpsCommand::id_0825).argument("z", GpsCommand::NoClipModule).handler(this::execute);
    }

    private static CommandResult computeCommandResult(String text) {
        try {
            return CommandResult.success(Integer.parseInt(text));
        } catch (NumberFormatException exception) {
            return CommandResult.computeCommandErrorResult("'" + text + "' is not a number");
        }
    }

    private static CommandResult id_0833(String text) {
        try {
            return CommandResult.success(Integer.parseInt(text));
        } catch (NumberFormatException exception) {
            return CommandResult.computeCommandErrorResult("'" + text + "' is not a number");
        }
    }
}
