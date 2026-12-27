package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.util.Window;
import net.minecraft.client.MinecraftClient;

public interface MenuWindowAccess {
    Window WINDOW = MinecraftClient.getInstance().getWindow();
}
