package us.m0vy.moondlc.m0vyguard;

public final class Cls_647 {
    private final String id_4622;
    private final boolean id_9850;
    private final boolean id_0508;
    private final Cls_677 id_9851;

    public Cls_647(String name, boolean required, boolean vararg, Cls_677 validator) {
        this.id_4622 = name;
        this.id_9850 = required;
        this.id_0508 = vararg;
        this.id_9851 = validator;
    }

    public String name() {
        return this.id_4622;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_647 that)) return false;
        return java.util.Objects.equals(this.id_4622, that.id_4622) && java.util.Objects.equals(this.id_9850, that.id_9850) && java.util.Objects.equals(this.id_0508, that.id_0508) && java.util.Objects.equals(this.id_9851, that.id_9851);
    }

    @Override
    public final String toString() {
        return "Cls_647[" + "id_4622=" + this.id_4622 + ", " + "id_9850=" + this.id_9850 + ", " + "id_0508=" + this.id_0508 + ", " + "id_9851=" + this.id_9851 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_4622, this.id_9850, this.id_0508, this.id_9851);
    }

    public boolean required() {
        return this.id_9850;
    }

    public Cls_677 validator() {
        return this.id_9851;
    }

    public boolean vararg() {
        return this.id_0508;
    }

    private static String[] vxqi59517jkj11(String var0) {
        return var0.split("\b\u000f", -1);
    }
}
