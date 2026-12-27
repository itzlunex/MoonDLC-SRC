package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import net.minecraft.text.Text;
import us.movy.moondlc.Moondlc;

public class FriendCommand {
    private static final int id_9418 = 87085321;
    private static final int id_9419 = -694894781;

    private static void id_7984(ParameterBuilder parameterBuilder) {
        String[] parts = new String[6];
        parts[0] = "add";
        parts[1] = "remove";
        parts[2] = "del";
        parts[3] = "delete";
        parts[4] = "clear";
        parts[5] = "list";
        parameterBuilder.computeParameterBuilder(parts);
    }

    private void id_9423(CommandBuilder commandBuilder) {
        commandBuilder.computeCommandBuilder("friends").description("commands.friends.description").argument("action", FriendCommand::id_7984).argument("id", FriendCommand::id_9424).handler(this::sendMessage);
    }

    private void listFriends() {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        List unmodifiableList = Moondlc.getInstance().getFriendManager().unmodifiableList();
        if (unmodifiableList.isEmpty()) {
            ChatUtil.sendMessage(
                Text.of(Localization.translate(
                        "commands.friends.empty"
                    ))
            );
        } else {
            ChatUtil.sendMessage(
                Text.of(Localization.translate(
                        "commands.friends.list"
                    ))
            );

            for (int i = 0; i < unmodifiableList.size(); i++) {
                ChatUtil.sendMessage(Text.of("[" + (i + 1) + "] " + (String)unmodifiableList.get(i)));
            }
        }
    }

    private void sendMessage(CommandContext commandContext) {
        String arguments = (String)commandContext.arguments().get(0);
        String arguments2 = (String)commandContext.arguments().get(1);
        FriendManager friendManager = Moondlc.getInstance().getFriendManager();
        String arguments3 = arguments.toLowerCase();
        switch (arguments3) {
            case "add":
                friendManager.addFriend(arguments2);
                break;
            case "remove":
            case "del":
            case "delete":
                friendManager.toggleFriend(arguments2);
                break;
            case "clear":
                friendManager.clearFriends();
                break;
            case "list":
                this.listFriends();
        }
    }

    public CommandNode getCommandNode() {
        return CommandBuilder.create("friend", this::id_9423).build();
    }

    private static void id_9424(ParameterBuilder parameterBuilder) {
        parameterBuilder.optional().validator(CommandResult::success);
    }
}
