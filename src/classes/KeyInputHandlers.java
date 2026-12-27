package us.m0vy.moondlc.m0vyguard;

public class KeyInputHandlers extends HandlerList {
    private static KeyInputHandlers keyInputHandlers = new KeyInputHandlers();

    public static KeyInputHandlers getInstance() {
        return keyInputHandlers;
    }
}
