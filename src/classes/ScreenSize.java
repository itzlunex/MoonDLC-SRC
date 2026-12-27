package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.util.Window;
import net.minecraft.client.MinecraftClient;

public class ScreenSize implements ClientAccess {
    public float getScaledHeight() {
        return mc.getWindow().getScaledHeight();
    }

    public Number id_10706() {
        return mc.getWindow().getScaledHeight();
    }

    public float getScaledWidth() {
        return mc.getWindow().getScaledWidth();
    }

    public double getScaleFactor() {
        return mc.getWindow().getScaleFactor();
    }

    public Number id_11451() {
        return mc.getWindow().getScaledWidth();
    }

    public Number id_11452() {
        return mc.getWindow().getScaleFactor();
    }
}
