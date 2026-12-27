package us.m0vy.moondlc.m0vyguard;

public final class SlotMove {
    public final int inventorySlot;
    public final int hotbarSlot;

    public SlotMove(int inventorySlot, int hotbarSlot) {
        this.inventorySlot = inventorySlot;
        this.hotbarSlot = hotbarSlot;
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof SlotMove that)) return false;
        return java.util.Objects.equals(this.inventorySlot, that.inventorySlot) && java.util.Objects.equals(this.hotbarSlot, that.hotbarSlot);
    }

    @Override
    public final String toString() {
        return "SlotMove[inventorySlot=" + this.inventorySlot + ", " + "ElytraBoosterModule=" + this.hotbarSlot + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.inventorySlot, this.hotbarSlot);
    }

    public int inventorySlot() {
        return this.inventorySlot;
    }

    public int hotbarSlot() {
        return this.hotbarSlot;
    }
}
