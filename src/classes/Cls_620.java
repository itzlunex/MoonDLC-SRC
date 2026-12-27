package us.m0vy.moondlc.m0vyguard;

import java.util.List;

public final class Cls_620 implements Cls_046 {
    private final List id_9554;
    private final String id_9555;
    private final List id_2447;
    private final List id_9556;
    private final boolean id_8925;
    private final Cls_719 id_9557;

    @Override
    public boolean executable() {
        return this.id_8925;
    }

    public Cls_620(List names, String description, List parameters, List subcommands, boolean executable, Cls_719 handler) {
        this.id_9554 = names;
        this.id_9555 = description;
        this.id_2447 = parameters;
        this.id_9556 = subcommands;
        this.id_8925 = executable;
        this.id_9557 = handler;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_620 that)) return false;
        return java.util.Objects.equals(this.id_9554, that.id_9554) && java.util.Objects.equals(this.id_9555, that.id_9555) && java.util.Objects.equals(this.id_2447, that.id_2447) && java.util.Objects.equals(this.id_9556, that.id_9556) && java.util.Objects.equals(this.id_8925, that.id_8925) && java.util.Objects.equals(this.id_9557, that.id_9557);
    }

    @Override
    public final String toString() {
        return "Cls_620[" + "id_9554=" + this.id_9554 + ", " + "id_9555=" + this.id_9555 + ", " + "id_2447=" + this.id_2447 + ", " + "id_9556=" + this.id_9556 + ", " + "id_8925=" + this.id_8925 + ", " + "id_9557=" + this.id_9557 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_9554, this.id_9555, this.id_2447, this.id_9556, this.id_8925, this.id_9557);
    }

    @Override
    public Cls_719 handler() {
        return this.id_9557;
    }

    @Override
    public List parameters() {
        return this.id_2447;
    }

    @Override
    public List names() {
        return this.id_9554;
    }

    @Override
    public String description() {
        return this.id_9555;
    }

    @Override
    public List subcommands() {
        return this.id_9556;
    }
}
