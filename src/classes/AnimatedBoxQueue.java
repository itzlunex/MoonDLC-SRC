package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.util.math.MatrixStack;

public final class AnimatedBoxQueue {
    private static Map map = new java.util.concurrent.ConcurrentHashMap<>();

    private static void renderWithTime(MatrixStack matrices, AnimatedBlockBox k, Long v) {
        if (System.currentTimeMillis() - v > k.effectDuration) {
            map.remove(k);
        } else {
            k.renderWithTime(System.currentTimeMillis() - v, matrices);
        }
    }

    public static boolean id_1913(BlockPos pos) {
        return map.keySet().stream().anyMatch(x -> id_1914(pos, (AnimatedBlockBox)x));
    }

    private static boolean id_1914(BlockPos pos, AnimatedBlockBox x) {
        return x.pos().equals(pos);
    }

    public static void Cls_322(BlockPos pos, Color lineColor, int lineWidth, Color fillColor, WorldLineAnimation animationMode, WorldBoxRenderMode renderMode, long effectDuration) {
        if (renderMode != WorldBoxRenderMode.NONE) {
            map.put(new AnimatedBlockBox(pos, lineColor, lineWidth, fillColor, animationMode, renderMode, effectDuration), System.currentTimeMillis());
        }
    }

    public static void Cls_191(MatrixStack matrices) {
        map.forEach((k, v) -> renderWithTime(matrices, (AnimatedBlockBox)k, (Long)v));
    }
}
