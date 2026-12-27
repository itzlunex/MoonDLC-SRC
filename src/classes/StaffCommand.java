package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import net.minecraft.text.Text;

public class StaffCommand {
    private static final int Cls_799 = 815790446;
    private static final int id_7860 = -618345840;

    private void execute(CommandContext commandContext) {
        String arguments = (String)commandContext.arguments().get(0);
        String arguments2 = (String)commandContext.arguments().get(1);
        StaffStorage staffStorage = StaffStorage.getInstance();
        switch (arguments.toLowerCase()) {
            case "add":
                if (arguments2 == null || arguments2.isBlank()) {
                    ChatUtil.addMessage(
                        Text.of(
                            "Please specify a player name"
                        )
                    );
                    return;
                }

                if (staffStorage.contains(arguments2)) {
                    ChatUtil.sendMessage(Text.of("Player is already in the staff list."));
                } else {
                    staffStorage.add(arguments2);
                    ChatUtil.sendMessage(Text.of(arguments2 + " added to the staff list."));
                }
                break;
            case "remove":
            case "del":
            case "delete":
                if (arguments2 == null || arguments2.isBlank()) {
                    ChatUtil.addMessage(Text.of("Please specify a player name"));
                    return;
                }

                if (!staffStorage.contains(arguments2)) {
                    ChatUtil.addMessage(
                        Text.of("Player not found in the staff list.")
                    );
                } else {
                    staffStorage.remove(arguments2);
                    ChatUtil.sendMessage(Text.of(arguments2 + " removed from the staff list."));
                }
                break;
            case "clear":
                staffStorage.clear();
                ChatUtil.sendMessage(
                    Text.of(
                        "Staff list cleared."
                    )
                );
                break;
            case "list":
                List list = staffStorage.createList();
                if (list.isEmpty()) {
                    ChatUtil.sendMessage(Text.of("Staff list is empty."));
                } else {
                    ChatUtil.sendMessage(Text.of("Staff list: " + String.join(", ", list)));
                }
        }
    }

    public CommandNode getCommandNode() {
        return CommandBuilder.create(
                "staffs",
                this::id_7875
            ).build();
    }

    private static void id_7876(ParameterBuilder parameterBuilder) {
        parameterBuilder.optional().validator(CommandResult::success);
    }

    private static void id_7881(ParameterBuilder parameterBuilder) {
        String[] parts = new String[6];
        parts[0] = "add";
        parts[1] = "remove";
        parts[2] = "del";
        parts[3] = "delete";
        parts[4] = "clear";
        parts[5] = "list";
        parameterBuilder.computeParameterBuilder(parts);
    }

    private void id_7875(CommandBuilder commandBuilder) {
        commandBuilder.computeCommandBuilder("staff", "lohi").description("Controls the staff list").argument("action", StaffCommand::id_7881).argument("player", StaffCommand::id_7876).handler(this::execute);
    }
}
