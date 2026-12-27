package us.m0vy.moondlc.m0vyguard;

public class DragHandlers extends HandlerList {
    private static final DragHandlers DRAG_HANDLERS = new DragHandlers();

    public static DragHandlers getInstance() {
        return DRAG_HANDLERS;
    }
}
