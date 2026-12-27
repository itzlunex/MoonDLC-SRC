package us.m0vy.moondlc.m0vyguard;

import com.mojang.brigadier.context.StringRange;
import com.mojang.brigadier.suggestion.Suggestion;
import com.mojang.brigadier.suggestion.Suggestions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.minecraft.text.Text;

public class CommandManager {
    private final List<CommandNode> commandNodes = new ArrayList<>();
    private String arguments2 = ".";
    private static final int id_8629 = -583800718;
    private static final int id_1350 = 1796278392;

    public void id_11483() {
        this.register(new ConfigCommand().getCommandNode());
        this.register(new FakePlayerCommand().getCommandNode());
        this.register(new FriendCommand().getCommandNode());
        this.register(new PrefixCommand().getCommandNode());
        this.register(new WaypointCommand().getCommandNode());
        this.register(new BindCommand().getCommandNode());
        this.register(new SkinCommand().getCommandNode());
        this.register(new StaffCommand().getCommandNode());
        this.register(new ClickGuiCommand().getCommandNode());
        this.register(new GpsCommand().getCommandNode());
        this.register(new MacroCommand().getCommandNode());
        this.register(new NeuroCommand().getCommandNode());
    }

    public String getArguments2() {
        return this.arguments2;
    }

    public void register(CommandNode commandNode) {
        this.commandNodes.add(commandNode);
    }

    public List unmodifiableList() {
        return Collections.unmodifiableList(this.commandNodes);
    }

    private ParsedCommand findParsedCommand(List list, CommandNode command2, int index) {
        List<CommandNode> commandNodes = command2 == null ? this.commandNodes : command2.subcommands();
        if (index >= list.size()) {
            return this.computeParsedCommand(command2, index - 1);
        }

        String list2 = (String)list.get(index);

        for (CommandNode command : commandNodes) {
            for (String name : command.names()) {
                if (name.equalsIgnoreCase(list2)) {
                    ParsedCommand parsedCommand = this.findParsedCommand(list, command, index + 1);
                    if (parsedCommand != null) {
                        return parsedCommand;
                    }

                    return new ParsedCommand(command, index);
                }
            }
        }

        return this.computeParsedCommand(command2, index - 1);
    }

    private ParsedCommand computeParsedCommand(CommandNode command, int index) {
        return command != null ? new ParsedCommand(command, index) : null;
    }

    private List id_9741(CommandNode command, String[] parts, int index) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        List<CommandParameter> parameters = command.parameters();
        ArrayList list = new ArrayList();
        int i2 = index + 1;
        int partCount = parts.length;

        for (CommandParameter commandParameter : parameters) {
            if (commandParameter.vararg()) {
                ArrayList list2 = new ArrayList();

                for (int i = i2; i < partCount; i++) {
                    CommandResult commandResult = commandParameter.validator().validate(parts[i]);
                    if (commandResult instanceof CommandErrorResult) {
                        return null;
                    }

                    list2.add(((CommandArgumentResult)commandResult).value());
                }

                list.add(list2);
                return list;
            }

            if (i2 >= partCount) {
                if (commandParameter.required()) {
                    return null;
                }

                list.add(null);
            } else {
                CommandResult commandResult = commandParameter.validator().validate(parts[i2]);
                if (commandResult instanceof CommandErrorResult) {
                    return null;
                }

                list.add(((CommandArgumentResult)commandResult).value());
                i2++;
            }
        }

        return list;
    }

    public CompletableFuture computeCompletableFuture(String text, int var2) {
        if (text.startsWith(this.arguments2) && var2 >= this.arguments2.length()) {
            String text2 = text.substring(0, Math.min(var2, text.length()));
            String text3 = text2.substring(this.arguments2.length());
            boolean var5 = text3.endsWith(" ");
            String text4 = text3.trim();
            String[] parts = text4.isEmpty() ? new String[0] : text4.split("\\s+");
            List<CommandNode> subcommands = this.commandNodes;
            CommandNode commandNode = null;
            int var10 = 0;

            for (int i = 0; i < parts.length; i++) {
                CommandNode commandNode2 = this.findCommandNode(subcommands, parts[i]);
                if (commandNode2 == null) {
                    break;
                }

                commandNode = commandNode2;
                var10 = i + 1;
                subcommands = commandNode2.subcommands();
                if (subcommands.isEmpty()) {
                    break;
                }
            }

            int var25 = parts.length - var10;
            String text5 = !var5 && parts.length > 0 ? parts[parts.length - 1] : "";
            int var13 = Math.max(this.arguments2.length(), text.lastIndexOf(32, Math.max(0, var2 - 1)) + 1);
            StringRange stringRange = StringRange.between(var13, var2);
            ArrayList list = new ArrayList();
            if (commandNode == null) {
                String text6 = text5.toLowerCase();

                for (CommandNode commandNode2 : subcommands) {
                    String text7 = (String)commandNode2.names().getFirst();
                    if (text7.toLowerCase().startsWith(text6)) {
                        list.add(new Suggestion(stringRange, text7));
                    }
                }
            } else if (!subcommands.isEmpty() && var25 == 0) {
                String text6 = text5.toLowerCase();

                for (CommandNode commandNode2 : subcommands) {
                    String text7 = (String)commandNode2.names().getFirst();
                    if (text7.toLowerCase().startsWith(text6)) {
                        list.add(new Suggestion(stringRange, text7));
                    }
                }
            } else {
                List parameters = commandNode.parameters();
                int var29 = var25 - (var5 ? 0 : 1);
                if (var29 < 0) {
                    var29 = 0;
                }

                CommandParameter parameters2 = null;
                if (var29 >= parameters.size()) {
                    if (!parameters.isEmpty() && ((CommandParameter)parameters.getLast()).vararg()) {
                        parameters2 = (CommandParameter)parameters.getLast();
                    }
                } else {
                    parameters2 = (CommandParameter)parameters.get(var29);
                }

                if (parameters2 != null) {
                    String text6 = text5.toLowerCase();

                    for (String text7 : parameters2.validator().suggestions(text6)) {
                        list.add(new Suggestion(stringRange, text7));
                    }
                }
            }

            return !list.isEmpty() ? CompletableFuture.completedFuture(new Suggestions(stringRange, list)) : Suggestions.empty();
        } else {
            return Suggestions.empty();
        }
    }

    public void setArguments2(String arguments2) {
        this.arguments2 = arguments2;
    }

    private CommandNode findCommandNode(List<CommandNode> subcommands, String text) {
        for (CommandNode commandNode : subcommands) {
            for (String name : commandNode.names()) {
                if (name.equalsIgnoreCase(text)) {
                    return commandNode;
                }
            }
        }

        return null;
    }

    public boolean id_7886(String text) {
        if (!text.startsWith(this.arguments2)) {
            return false;
        }

        try {
            String[] parts = text.substring(this.arguments2.length()).split("\\s+");
            if (parts.length == 0 || parts[0].isEmpty()) {
                return true;
            }

            List list = Arrays.asList(parts);
            ParsedCommand parsedCommand = this.findParsedCommand(list, null, 0);
            if (parsedCommand == null) {
                ChatUtil.addMessage(Text.of("Unknown command."));
                return true;
            }

            CommandNode command = (CommandNode)parsedCommand.command();
            int index = (Integer)parsedCommand.index();
            if (!command.executable()) {
                ChatUtil.addMessage(Text.of("Command is not executable."));
                return true;
            }

            List arguments = this.id_9741(command, parts, index);
            if (arguments == null) {
                StringBuilder builder = new StringBuilder(
                    "Invalid command arguments. Usage: "
                );
                builder.append(this.arguments2).append((String)command.names().getFirst());

                for (CommandParameter commandParameter : command.parameters()) {
                    builder.append(" ");
                    if (commandParameter.required()) {
                        builder.append("<").append(commandParameter.name()).append(">");
                    } else {
                        builder.append("[").append(commandParameter.name()).append("]");
                    }
                }

                ChatUtil.addMessage(Text.of(builder.toString()));
                return true;
            }

            command.handler().execute(new CommandContext(command, arguments));
        } catch (Exception exception) {
            ChatUtil.addMessage(Text.of("Error executing command: " + exception.getMessage()));
            exception.printStackTrace();
        }

        return true;
    }
}
