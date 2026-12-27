package us.m0vy.moondlc.m0vyguard;

import java.util.concurrent.atomic.AtomicLong;

public final class AnimationTimerState {
    public long map;
    public final AtomicLong atomicLong = new AtomicLong(-1L);
    public boolean id_6380;

    public AnimationTimerState(long map) {
        this.map = map;
    }
}
