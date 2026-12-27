package us.m0vy.moondlc.m0vyguard;

import java.util.List;

public final class CommandContext {
    private final CommandNode command;
    private final List arguments;

    public CommandContext(CommandNode command, List arguments) {
        this.command = command;
        this.arguments = arguments;
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof CommandContext that)) return false;
        return java.util.Objects.equals(this.command, that.command) && java.util.Objects.equals(this.arguments, that.arguments);
    }

    @Override
    public final String toString() {
        return "CommandContext[command=" + this.command + ", " + "arguments=" + this.arguments + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.command, this.arguments);
    }

    public List arguments() {
        return this.arguments;
    }

    public CommandNode command() {
        return this.command;
    }
}
