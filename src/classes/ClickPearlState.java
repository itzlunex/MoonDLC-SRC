package us.m0vy.moondlc.m0vyguard;

public enum ClickPearlState {
    IDLE,
    SWAP_ITEM,
    SELECT_SLOT,
    THROW,
    RESTORE_SLOT,
    RESTORE_ITEM;

    private static final ClickPearlState[] VALUES = $values();

    private static ClickPearlState[] $values() {
        ClickPearlState[] clickPearlStates = new ClickPearlState[6];
        clickPearlStates[0] = IDLE;
        clickPearlStates[1] = SWAP_ITEM;
        clickPearlStates[2] = SELECT_SLOT;
        clickPearlStates[3] = THROW;
        clickPearlStates[4] = RESTORE_SLOT;
        clickPearlStates[5] = RESTORE_ITEM;
        return clickPearlStates;
    }
}
