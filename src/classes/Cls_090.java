package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.util.math.MatrixStack;

public final class Cls_090 {
    private static Map id_1910 = new java.util.concurrent.ConcurrentHashMap<>();

    private static void id_1911(MatrixStack var0, Cls_780 var1, Long var2) {
        if (System.currentTimeMillis() - var2 > var1.id_1912) {
            id_1910.remove(var1);
        } else {
            var1.renderWithTime(System.currentTimeMillis() - var2, var0);
        }
    }

    public static boolean id_1913(BlockPos var0) {
        return id_1910.keySet().stream().anyMatch(x -> id_1914(var0, (Cls_780)x));
    }

    private static String[] ai5frf32(String var0) {
        return var0.split("\u0001\u001d", -1);
    }

    private static boolean id_1914(BlockPos var0, Cls_780 var1) {
        return var1.pos().equals(var0);
    }

    public static void Cls_322(BlockPos var0, Color var1, int var2, Color var3, Cls_352 var4, Cls_489 var5, long var6) {
        if (var5 != Cls_489.id_0106) {
            id_1910.put(new Cls_780(var0, var1, var2, var3, var4, var5, var6), System.currentTimeMillis());
        }
    }

    public static void Cls_191(MatrixStack var0) {
        id_1910.forEach((k, v) -> id_1911(var0, (Cls_780)k, (Long)v));
    }
}
