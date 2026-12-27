package us.m0vy.moondlc.m0vyguard;

import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.class_1923;
import net.minecraft.class_2338;

public class Cls_363 {
    private static final Map<Object, Object> id_6365 = new java.util.concurrent.ConcurrentHashMap<>();
    private static final Map<Long, Cls_404> id_6366 = new java.util.concurrent.ConcurrentHashMap<>();

    private static AnimationModule id_6164() {
        return AnimationModule.id_3934();
    }

    private static String[] k612eke56ux(String var0) {
        return var0.split("\u0001\u001b", -1);
    }

    public static Float id_6368(int var0, int var1, int var2) {
        AnimationModule var3 = AnimationModule.id_3934();
        if (var3 != null && var3.id_0007() && var3.id_3935()) {
            Long var4 = id_4255(var0 >> 4, var2 >> 4);
            if (var4 == null) {
                return null;
            }

            long var5 = class_2338.method_10064(var0, var1, var2);
            return id_6369(var5, var4, var1, var3);
        } else {
            id_6370();
            return null;
        }
    }

    public static void id_0174(class_1923 var0, float var1) {
        AnimationModule var2 = AnimationModule.id_3934();
        if (var2 != null && var2.id_0007() && id_1902(var2)) {
            id_6365.put(Cls_139(var0.method_8324()), System.currentTimeMillis());
        }
    }

    private static Long id_4255(int var0, int var1) {
        Long var2 = null;
        long var3 = id_5781();

        for (Entry var6 : id_6365.entrySet()) {
            long var7 = id_6371((Long)var6.getKey());
            int var9 = (int)var7;
            int var10 = (int)(var7 >> 32);
            Long var11 = (Long)var6.getValue();
            if (var3 - var11 > (3000L)) {
                id_6365.remove(var7, var11);
            } else if (var9 >= var0
                && var9 < var0 + 8
                && var10 >= var1
                && var10 < var1 + 8
                && (var2 == null || var11 > id_4553(var2))) {
                var2 = var11;
            }
        }

        return var2;
    }

    private static void id_6372(AtomicLong var0, long var1) {
        var0.set(var1);
    }

    private static void id_1655() {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        id_6365.clear();
        id_6366.clear();
    }

    private static boolean id_6373(AnimationModule var0) {
        return var0.id_0007();
    }

    public static Float Cls_819(class_1923 var0) {
        return null;
    }

    private static String[] id_6374(String var0) {
        return var0.split("\b\u0017", -1);
    }

    private static Cls_404 id_6375(long var0, Long var2) {
        return new Cls_404(var0);
    }

    private static void id_6370() {
        id_1655();
    }

    private static Float id_6261(float var0) {
        return var0;
    }

    private static double id_6376(AnimationModule var0, double var1) {
        return var0.id_3906(var1);
    }

    private static long id_4553(Long var0) {
        return var0;
    }

    private static Float id_6369(long var0, long var2, int var4, AnimationModule var5) {
        Cls_404 var6 = id_6366.computeIfAbsent(id_6377(var0), k -> Cls_363.id_6375(var0, k));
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
            id_6372(var6.id_6379, var7);
        }

        long var9 = Math.max(1L, var5.id_3937());
        long var11 = System.currentTimeMillis() - var7;
        if (var11 > var9) {
            var6.id_6380 = true;
            return null;
        } else {
            double var13 = (double)var11 / var9;
            double var15 = id_6376(var5, var13);
            return id_6261((float)(-var4 + var4 * var15));
        }
    }

    public static Float id_6381(class_2338 var0) {
        if (!Cls_834.id_0021()) {
            Cls_834.id_0022();
        }

        AnimationModule var1 = id_6164();
        if (var1 != null && id_6373(var1) && var1.id_3935()) {
            long var2 = new class_1923(var0.method_10263() >> 4, id_6382(var0) >> 4).method_8324();
            Long var4 = (Long)id_6365.get(var2);
            return var4 == null ? null : id_6369(id_6383(var0), var4, var0.method_10264(), var1);
        } else {
            id_6384();
            return null;
        }
    }

    private static void id_6384() {
        id_1655();
    }

    private static long id_5781() {
        return System.currentTimeMillis();
    }

    private static int id_6382(class_2338 var0) {
        return var0.method_10260();
    }

    private static Long id_6377(long var0) {
        return var0;
    }

    private static long id_6383(class_2338 var0) {
        return var0.method_10063();
    }

    private static boolean id_1902(AnimationModule var0) {
        return var0.id_3935();
    }

    private static long id_6371(Long var0) {
        return var0;
    }

    private static Long Cls_139(long var0) {
        return var0;
    }
}
