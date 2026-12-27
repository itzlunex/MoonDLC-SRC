package us.m0vy.moondlc.m0vyguard;

public final class PearlSlotPlan {
    public final int slot;
    public final SlotMove move;

    public int slot() {
        return this.slot;
    }

    public PearlSlotPlan(int slot, SlotMove move) {
        this.slot = slot;
        this.move = move;
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof PearlSlotPlan that)) return false;
        return java.util.Objects.equals(this.slot, that.slot) && java.util.Objects.equals(this.move, that.move);
    }

    @Override
    public final String toString() {
        return "PearlSlotPlan[slot=" + this.slot + ", " + "move=" + this.move + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.slot, this.move);
    }

    public SlotMove move() {
        return this.move;
    }
}
