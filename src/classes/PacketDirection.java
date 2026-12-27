package us.m0vy.moondlc.m0vyguard;

public enum PacketDirection {
    SEND,
    RECEIVE;

    private static final PacketDirection[] VALUES = $values();

    private static PacketDirection[] $values() {
        return new PacketDirection[]{SEND, RECEIVE};
    }
}
