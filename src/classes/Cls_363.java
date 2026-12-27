package us.m0vy.moondlc.m0vyguard;

import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.BlockPos;

public class Cls_363 {
    private static final Map<Object, Object> id_6365 = new java.util.concurrent.ConcurrentHashMap<>();
    private static final Map<Long, Cls_404> id_6366 = new java.util.concurrent.ConcurrentHashMap<>();

    public static Float id_6368(int var0, int var1, int var2) {
        AnimationModule var3 = AnimationModule.id_3934();
        if (var3 != null && var3.id_0007() && var3.id_3935()) {
            Long var4 = id_4255(var0 >> 4, var2 >> 4);
            if (var4 == null) {
                return null;
            }

            long var5 = BlockPos.asLong(var0, var1, var2);
            return id_6369(var5, var4, var1, var3);
        } else {
            id_1655();
            return null;
        }
    }

    public static void id_0174(ChunkPos var0, float var1) {
        AnimationModule var2 = AnimationModule.id_3934();
        if (var2 != null && var2.id_0007() && var2.id_3935()) {
            id_6365.put((Long)var0.toLong(), System.currentTimeMillis());
        }
    }

    private static Long id_4255(int var0, int var1) {
        Long var2 = null;
        long var3 = System.currentTimeMillis();

        for (Entry var6 : id_6365.entrySet()) {
            long var7 = (long)((Long)var6.getKey());
            int var9 = (int)var7;
            int var10 = (int)(var7 >> 32);
            Long var11 = (Long)var6.getValue();
            if (var3 - var11 > (3000L)) {
                id_6365.remove(var7, var11);
            } else if (var9 >= var0
                && var9 < var0 + 8
                && var10 >= var1
                && var10 < var1 + 8
                && (var2 == null || var11 > ((long)var2))) {
                var2 = var11;
            }
        }

        return var2;
    }

    private static void id_1655() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        id_6365.clear();
        id_6366.clear();
    }

    public static Float Cls_819(ChunkPos var0) {
        return null;
    }

    private static Cls_404 id_6375(long var0, Long var2) {
        return new Cls_404(var0);
    }

    private static Float id_6369(long var0, long var2, int var4, AnimationModule var5) {
        Cls_404 var6 = id_6366.computeIfAbsent((Long)var0, k -> Cls_363.id_6375(var0, k));
        if (var6.id_6378 != var2) {
            var6.id_6378 = var2;
            var6.id_6379.set(-1L);
            var6.id_6380 = false;
        }

        if (var6.id_6380) {
            return null;
        }

        long var7 = var6.id_6379.get();
        if (var7 == (-1L)) {
            var7 = System.currentTimeMillis();
            var6.id_6379.set(var7);
        }

        long var9 = Math.max(1L, var5.id_3937());
        long var11 = System.currentTimeMillis() - var7;
        if (var11 > var9) {
            var6.id_6380 = true;
            return null;
        } else {
            double var13 = (double)var11 / var9;
            double var15 = var5.id_3906(var13);
            return (Float)((float)(-var4 + var4 * var15));
        }
    }

    public static Float id_6381(BlockPos var0) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        AnimationModule var1 = AnimationModule.id_3934();
        if (var1 != null && var1.id_0007() && var1.id_3935()) {
            long var2 = new ChunkPos(var0.getX() >> 4, var0.getZ() >> 4).toLong();
            Long var4 = (Long)id_6365.get(var2);
            return var4 == null ? null : id_6369(var0.asLong(), var4, var0.getY(), var1);
        } else {
            id_1655();
            return null;
        }
    }
}
