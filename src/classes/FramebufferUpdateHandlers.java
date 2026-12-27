package us.m0vy.moondlc.m0vyguard;

public class FramebufferUpdateHandlers extends HandlerList {
    private static FramebufferUpdateHandlers framebufferUpdateHandlers = new FramebufferUpdateHandlers();

    public static FramebufferUpdateHandlers getInstance() {
        return framebufferUpdateHandlers;
    }
}
