package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class CommandBuilder {
    private final List list = new ArrayList();
    private String description = "";
    private final List list2 = new ArrayList();
    private final List list3 = new ArrayList();
    private boolean executable = true;
    private CommandHandler handler;

    private CommandBuilder(String name) {
        this.list.add(name);
    }

    public static CommandBuilder createCommandBuilder(String name) {
        return new CommandBuilder(name);
    }

    public CommandNode build() {
        if (this.executable && this.handler == null) {
            throw new IllegalStateException("Executable command requires handler");
        } else if (!this.executable && this.handler != null) {
            throw new IllegalStateException("Hub command cannot have handler");
        } else {
            return new CommandDefinition(this.list, this.description, this.list2, this.list3, this.executable, this.handler);
        }
    }

    public CommandBuilder description(String description) {
        this.description = description;
        return this;
    }

    public CommandBuilder computeCommandBuilder(String... parts) {
        this.list.addAll(Arrays.asList(parts));
        return this;
    }

    public CommandBuilder id_2199(CommandNode commandNode) {
        this.list3.add(commandNode);
        return this;
    }

    public CommandBuilder getCommandBuilder() {
        CommandBuilder commandBuilder = null;

        if (!LauncherSession.isTampered()) {
            this.executable = false;
            commandBuilder = this;
            return commandBuilder;
        }

        throw null;
    }

    public CommandBuilder argument(String name, Consumer<ParameterBuilder> configurator) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        ParameterBuilder parameterBuilder = ParameterBuilder.createParameterBuilder(name);
        configurator.accept(parameterBuilder);
        this.list2.add(parameterBuilder.getCommandParameter());
        return this;
    }

    public CommandBuilder handler(CommandHandler handler) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        } else {
            this.handler = handler;
            return this;
        }
    }

    public static CommandBuilder create(String name, Consumer<CommandBuilder> register) {
        if (LauncherSession.isTampered()) {
            throw null;
        }

        CommandBuilder commandBuilder = new CommandBuilder(name);
        register.accept(commandBuilder);
        return commandBuilder;
    }
}
