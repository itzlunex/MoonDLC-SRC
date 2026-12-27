package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.MinecraftClient;

public interface GuiClientAccess {
    MinecraftClient mc = MinecraftClient.getInstance();
}
