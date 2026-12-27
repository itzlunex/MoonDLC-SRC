package us.m0vy.moondlc.m0vyguard;

public class DirectionalInputHandlers extends HandlerList {
    private static DirectionalInputHandlers directionalInputHandlers = new DirectionalInputHandlers();

    public static DirectionalInputHandlers getInstance() {
        return directionalInputHandlers;
    }

    public boolean id_3018(DirectionalInputEvent event) {
        event.id_3022(false);
        super.id_3018(event);
        return event.id_3020();
    }
}
