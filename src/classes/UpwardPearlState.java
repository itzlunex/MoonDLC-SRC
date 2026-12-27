package us.m0vy.moondlc.m0vyguard;

public enum UpwardPearlState {
    IDLE,
    PREPARE_PEARL,
    PREPARE_WIND_CHARGE,
    JUMP_PREPARE,
    JUMP_WIND_CHARGE,
    RISING,
    SELECT_PEARL,
    THROW_PEARL,
    PEARL_DELAY,
    SELECT_WIND_CHARGE,
    THROW_WIND_CHARGE,
    RESTORE_SLOT,
    RESTORE_PEARL,
    RESTORE_WIND_CHARGE;

    private static final UpwardPearlState[] VALUES = $values();

    private static UpwardPearlState[] $values() {
        UpwardPearlState[] upwardPearlStates = new UpwardPearlState[14];
        upwardPearlStates[0] = IDLE;
        upwardPearlStates[1] = PREPARE_PEARL;
        upwardPearlStates[2] = PREPARE_WIND_CHARGE;
        upwardPearlStates[3] = JUMP_PREPARE;
        upwardPearlStates[4] = JUMP_WIND_CHARGE;
        upwardPearlStates[5] = RISING;
        upwardPearlStates[6] = SELECT_PEARL;
        upwardPearlStates[7] = THROW_PEARL;
        upwardPearlStates[8] = PEARL_DELAY;
        upwardPearlStates[9] = SELECT_WIND_CHARGE;
        upwardPearlStates[10] = THROW_WIND_CHARGE;
        upwardPearlStates[11] = RESTORE_SLOT;
        upwardPearlStates[12] = RESTORE_PEARL;
        upwardPearlStates[13] = RESTORE_WIND_CHARGE;
        return upwardPearlStates;
    }
}
