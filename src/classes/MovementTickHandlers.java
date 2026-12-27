package us.m0vy.moondlc.m0vyguard;

public class MovementTickHandlers extends HandlerList {
    private static final MovementTickHandlers MOVEMENT_TICK_HANDLERS = new MovementTickHandlers();

    public static MovementTickHandlers getInstance() {
        return MOVEMENT_TICK_HANDLERS;
    }
}
