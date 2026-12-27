package us.m0vy.moondlc.m0vyguard;

public final class Cls_745 {
    private final Object id_8320;
    private final Object id_10764;

    public Object index() {
        return this.id_10764;
    }

    public Cls_745(Object command, Object index) {
        this.id_8320 = command;
        this.id_10764 = index;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_745 that)) return false;
        return java.util.Objects.equals(this.id_8320, that.id_8320) && java.util.Objects.equals(this.id_10764, that.id_10764);
    }

    @Override
    public final String toString() {
        return "Cls_745[" + "id_8320=" + this.id_8320 + ", " + "id_10764=" + this.id_10764 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_8320, this.id_10764);
    }

    public Object command() {
        return this.id_8320;
    }
}
