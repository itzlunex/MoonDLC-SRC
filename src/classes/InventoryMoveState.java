package us.m0vy.moondlc.m0vyguard;

public enum InventoryMoveState {
    IDLE,
    STOPPING,
    SENDING;

    private static final InventoryMoveState[] VALUES = $values();

    private static InventoryMoveState[] $values() {
        return new InventoryMoveState[]{IDLE, STOPPING, SENDING};
    }
}
