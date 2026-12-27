package us.m0vy.moondlc.m0vyguard;

public final class CommandErrorResult implements CommandResult {
    private final String message;

    public CommandErrorResult(String message) {
        this.message = message;
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof CommandErrorResult that)) return false;
        return java.util.Objects.equals(this.message, that.message);
    }

    @Override
    public final String toString() {
        return "CommandErrorResult[message=" + this.message + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.message);
    }

    public String message() {
        return this.message;
    }
}
