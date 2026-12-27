package us.m0vy.moondlc.m0vyguard;

public final class ParsedCommand {
    private final Object command;
    private final Object index;

    public Object index() {
        return this.index;
    }

    public ParsedCommand(Object command, Object index) {
        this.command = command;
        this.index = index;
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof ParsedCommand that)) return false;
        return java.util.Objects.equals(this.command, that.command) && java.util.Objects.equals(this.index, that.index);
    }

    @Override
    public final String toString() {
        return "ParsedCommand[command=" + this.command + ", " + "index=" + this.index + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.command, this.index);
    }

    public Object command() {
        return this.command;
    }
}
