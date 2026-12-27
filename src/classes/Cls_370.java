package us.m0vy.moondlc.m0vyguard;

public final class Cls_370 {
    public final String Cls_657;
    public final boolean id_6412;
    public final boolean id_4413;

    public Cls_370(String name, boolean friend, boolean self) {
        this.Cls_657 = name;
        this.id_6412 = friend;
        this.id_4413 = self;
    }

    public String name() {
        return this.Cls_657;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_370 that)) return false;
        return java.util.Objects.equals(this.Cls_657, that.Cls_657) && java.util.Objects.equals(this.id_6412, that.id_6412) && java.util.Objects.equals(this.id_4413, that.id_4413);
    }

    @Override
    public final String toString() {
        return "Cls_370[" + "Cls_657=" + this.Cls_657 + ", " + "id_6412=" + this.id_6412 + ", " + "id_4413=" + this.id_4413 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.Cls_657, this.id_6412, this.id_4413);
    }

    public boolean self() {
        return this.id_4413;
    }

    public boolean friend() {
        return this.id_6412;
    }
}
