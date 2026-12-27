package us.m0vy.moondlc.m0vyguard;

public enum ElytraHelperState {
    IDLE,
    JUMPING,
    STARTING_GLIDE;

    private static final ElytraHelperState[] VALUES = $values();

    private static ElytraHelperState[] $values() {
        return new ElytraHelperState[]{IDLE, JUMPING, STARTING_GLIDE};
    }
}
