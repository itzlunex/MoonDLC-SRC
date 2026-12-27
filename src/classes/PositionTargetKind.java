package us.m0vy.moondlc.m0vyguard;

public enum PositionTargetKind {
    SELF,
    FRIEND,
    OTHER;

    private static final PositionTargetKind[] VALUES = $values();

    private static PositionTargetKind[] $values() {
        return new PositionTargetKind[]{SELF, FRIEND, OTHER};
    }
}
