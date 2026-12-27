package us.m0vy.moondlc.m0vyguard;

public enum TotemTargetKind {
    SELF,
    FRIEND,
    OTHER;

    private static final TotemTargetKind[] VALUES = $values();

    private static TotemTargetKind[] $values() {
        return new TotemTargetKind[]{SELF, FRIEND, OTHER};
    }
}
