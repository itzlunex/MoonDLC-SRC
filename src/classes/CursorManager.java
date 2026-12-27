package us.m0vy.moondlc.m0vyguard;

public final class CursorManager {
    private static CursorType requestedCursor;
    private static CursorType activeCursor;
    private static final int id_9624 = 1952082991;
    private static final int id_4742 = -440461186;

    private CursorManager() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static CursorType getRequestedCursor() {
        return requestedCursor;
    }

    public static void setCursor(CursorType cursor) {
        requestedCursor = cursor;
    }

    public static CursorType getActiveCursor() {
        return activeCursor;
    }

    public static void setActiveCursor(CursorType cursor) {
        activeCursor = cursor;
    }
}
