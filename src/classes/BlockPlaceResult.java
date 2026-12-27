package us.m0vy.moondlc.m0vyguard;

public enum BlockPlaceResult {
    PACKET,
    INTERACTION_MANAGER;

    private static final BlockPlaceResult[] VALUES = $values();

    private static BlockPlaceResult[] $values() {
        return new BlockPlaceResult[]{PACKET, INTERACTION_MANAGER};
    }
}
