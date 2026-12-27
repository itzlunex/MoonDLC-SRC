package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.MinecraftClient;

public interface ClientAccess {
    MinecraftClient mc = MinecraftClient.getInstance();
}
