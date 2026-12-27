package us.m0vy.moondlc.m0vyguard;

public final class CommandParameter {
    private final String name;
    private final boolean required;
    private final boolean vararg;
    private final ParameterValidator validator;

    public CommandParameter(String name, boolean required, boolean vararg, ParameterValidator validator) {
        this.name = name;
        this.required = required;
        this.vararg = vararg;
        this.validator = validator;
    }

    public String name() {
        return this.name;
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof CommandParameter that)) return false;
        return java.util.Objects.equals(this.name, that.name) && java.util.Objects.equals(this.required, that.required) && java.util.Objects.equals(this.vararg, that.vararg) && java.util.Objects.equals(this.validator, that.validator);
    }

    @Override
    public final String toString() {
        return "CommandParameter[name=" + this.name + ", " + "required=" + this.required + ", " + "vararg=" + this.vararg + ", " + "validator=" + this.validator + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.name, this.required, this.vararg, this.validator);
    }

    public boolean required() {
        return this.required;
    }

    public ParameterValidator validator() {
        return this.validator;
    }

    public boolean vararg() {
        return this.vararg;
    }
}
