package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.util.Window;

public interface GuiWindowAccess extends GuiClientAccess {
    Window WINDOW = mc.getWindow();
}
