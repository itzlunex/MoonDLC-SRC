package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.util.Window;
import net.minecraft.client.MinecraftClient;

public class Cls_807 implements Cls_412 {
    public float id_7597() {
        return id_11450(mc).getScaledHeight();
    }

    public Number id_10706() {
        return mc.getWindow().getScaledHeight();
    }

    public float id_7596() {
        return mc.getWindow().getScaledWidth();
    }

    private static String[] odz4n8c3hi5(String var0) {
        return var0.split("\u0007\u000f", -1);
    }

    public double id_1359() {
        return mc.getWindow().getScaleFactor();
    }

    public Number id_11451() {
        return mc.getWindow().getScaledWidth();
    }

    public Number id_11452() {
        return id_11453(mc).getScaleFactor();
    }

    private static Window id_11450(MinecraftClient var0) {
        return var0.getWindow();
    }

    private static Window id_11453(MinecraftClient var0) {
        return var0.getWindow();
    }

    private static String[] Cls_565(String var0) {
        return var0.split("\u0007\u0018", -1);
    }
}
