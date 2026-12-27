package us.m0vy.moondlc.m0vyguard;

public interface GuiClientHolder extends GuiWindowAccess {
    GuiClient GUI_CLIENT = GuiClient.getInstance();
}
