package us.m0vy.moondlc.m0vyguard;

import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.BlockPos;

public class AnimationSpeedController {
    private static final Map<Object, Object> MAP = new java.util.concurrent.ConcurrentHashMap<>();
    private static final Map<Long, AnimationTimerState> ANIMATION_TIMER_STATE_MAP = new java.util.concurrent.ConcurrentHashMap<>();

    public static Float id_6368(int x, int y, int z) {
        AnimationModule animationModule = AnimationModule.getInstance();
        if (animationModule != null && animationModule.isEnabled() && animationModule.isChunkUpdate()) {
            Long map = id_4255(x >> 4, z >> 4);
            if (map == null) {
                return null;
            }

            long map2 = BlockPos.asLong(x, y, z);
            return id_6369(map2, map, y, animationModule);
        } else {
            reset();
            return null;
        }
    }

    public static void id_0174(ChunkPos chunkPos, float var1) {
        AnimationModule animationModule = AnimationModule.getInstance();
        if (animationModule != null && animationModule.isEnabled() && animationModule.isChunkUpdate()) {
            MAP.put((Long)chunkPos.toLong(), System.currentTimeMillis());
        }
    }

    private static Long id_4255(int var0, int var1) {
        Long entry22 = null;
        long now = System.currentTimeMillis();

        for (Entry entry : MAP.entrySet()) {
            long key = (long)((Long)entry.getKey());
            int key2 = (int)key;
            int var10 = (int)(key >> 32);
            Long entry2 = (Long)entry.getValue();
            if (now - entry2 > 3000L) {
                MAP.remove(key, entry2);
            } else if (key2 >= var0
                && key2 < var0 + 8
                && var10 >= var1
                && var10 < var1 + 8
                && (entry22 == null || entry2 > ((long)entry22))) {
                entry22 = entry2;
            }
        }

        return entry22;
    }

    private static void reset() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        MAP.clear();
        ANIMATION_TIMER_STATE_MAP.clear();
    }

    public static Float Cls_819(ChunkPos chunkPos) {
        return null;
    }

    private static AnimationTimerState createAnimationTimerState(long map, Long k) {
        return new AnimationTimerState(map);
    }

    private static Float id_6369(long map2, long map, int y, AnimationModule animationModule) {
        AnimationTimerState animationTimerState = ANIMATION_TIMER_STATE_MAP.computeIfAbsent((Long)map2, k -> AnimationSpeedController.createAnimationTimerState(map2, k));
        if (animationTimerState.map != map) {
            animationTimerState.map = map;
            animationTimerState.atomicLong.set(-1L);
            animationTimerState.id_6380 = false;
        }

        if (animationTimerState.id_6380) {
            return null;
        }

        long now = animationTimerState.atomicLong.get();
        if (now == (-1L)) {
            now = System.currentTimeMillis();
            animationTimerState.atomicLong.set(now);
        }

        long var9 = Math.max(1L, animationModule.id_3937());
        long var11 = System.currentTimeMillis() - now;
        if (var11 > var9) {
            animationTimerState.id_6380 = true;
            return null;
        } else {
            double var13 = (double)var11 / var9;
            double var15 = animationModule.id_3906(var13);
            return (Float)((float)(-y + y * var15));
        }
    }

    public static Float id_6381(BlockPos pos) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        AnimationModule animationModule = AnimationModule.getInstance();
        if (animationModule != null && animationModule.isEnabled() && animationModule.isChunkUpdate()) {
            long var2 = new ChunkPos(pos.getX() >> 4, pos.getZ() >> 4).toLong();
            Long map = (Long)MAP.get(var2);
            return map == null ? null : id_6369(pos.asLong(), map, pos.getY(), animationModule);
        } else {
            reset();
            return null;
        }
    }
}
