package us.m0vy.moondlc.m0vyguard;

public class MovementInputHandlers extends HandlerList {
    private static final MovementInputHandlers MOVEMENT_INPUT_HANDLERS = new MovementInputHandlers();

    public static MovementInputHandlers getInstance() {
        return MOVEMENT_INPUT_HANDLERS;
    }
}
