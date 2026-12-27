package us.m0vy.moondlc.m0vyguard;

public final class Cls_693 {
    public final int id_10318;
    public final Cls_320 id_4450;

    public int slot() {
        return this.id_10318;
    }

    public Cls_693(int slot, Cls_320 move) {
        this.id_10318 = slot;
        this.id_4450 = move;
    }

    @Override
    public final boolean equals(Object var1) {
        if (this == var1) return true;
        if (!(var1 instanceof Cls_693 that)) return false;
        return java.util.Objects.equals(this.id_10318, that.id_10318) && java.util.Objects.equals(this.id_4450, that.id_4450);
    }

    @Override
    public final String toString() {
        return "Cls_693[" + "id_10318=" + this.id_10318 + ", " + "id_4450=" + this.id_4450 + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.id_10318, this.id_4450);
    }

    public Cls_320 move() {
        return this.id_4450;
    }
}
