package us.m0vy.moondlc.m0vyguard;

import java.util.List;

public final class CommandDefinition implements CommandNode {
    private final List names;
    private final String description;
    private final List parameters;
    private final List subcommands;
    private final boolean executable;
    private final CommandHandler handler;

    @Override
    public boolean executable() {
        return this.executable;
    }

    public CommandDefinition(List names, String description, List parameters, List subcommands, boolean executable, CommandHandler handler) {
        this.names = names;
        this.description = description;
        this.parameters = parameters;
        this.subcommands = subcommands;
        this.executable = executable;
        this.handler = handler;
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof CommandDefinition that)) return false;
        return java.util.Objects.equals(this.names, that.names) && java.util.Objects.equals(this.description, that.description) && java.util.Objects.equals(this.parameters, that.parameters) && java.util.Objects.equals(this.subcommands, that.subcommands) && java.util.Objects.equals(this.executable, that.executable) && java.util.Objects.equals(this.handler, that.handler);
    }

    @Override
    public final String toString() {
        return "CommandDefinition[names=" + this.names + ", " + "description=" + this.description + ", " + "parameters=" + this.parameters + ", " + "subcommands=" + this.subcommands + ", " + "executable=" + this.executable + ", " + "handler=" + this.handler + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.names, this.description, this.parameters, this.subcommands, this.executable, this.handler);
    }

    @Override
    public CommandHandler handler() {
        return this.handler;
    }

    @Override
    public List parameters() {
        return this.parameters;
    }

    @Override
    public List names() {
        return this.names;
    }

    @Override
    public String description() {
        return this.description;
    }

    @Override
    public List subcommands() {
        return this.subcommands;
    }
}
