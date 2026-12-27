package us.m0vy.moondlc.m0vyguard;

public final class CommandArgumentResult implements CommandResult {
    private final Object value;

    public CommandArgumentResult(Object value) {
        this.value = value;
    }

    public Object value() {
        return this.value;
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof CommandArgumentResult that)) return false;
        return java.util.Objects.equals(this.value, that.value);
    }

    @Override
    public final String toString() {
        return "CommandArgumentResult[value=" + this.value + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.value);
    }
}
