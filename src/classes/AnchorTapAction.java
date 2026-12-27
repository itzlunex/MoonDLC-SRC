package us.m0vy.moondlc.m0vyguard;

public enum AnchorTapAction {
    PLACE_ANCHOR,
    PLACE_GLOWSTONE,
    PLACE_SHIELD_BLOCK,
    DETONATE;

    private static final AnchorTapAction[] VALUES = $values();

    private static AnchorTapAction[] $values() {
        return new AnchorTapAction[]{PLACE_ANCHOR, PLACE_GLOWSTONE, PLACE_SHIELD_BLOCK, DETONATE};
    }
}
