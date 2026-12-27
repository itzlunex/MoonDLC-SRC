package us.m0vy.moondlc.m0vyguard;

import org.lwjgl.glfw.GLFW;

public enum CursorType {
    ARROW(GLFW.glfwCreateStandardCursor(221185)),
    HAND(GLFW.glfwCreateStandardCursor(221188)),
    RESIZE_HORIZONTAL(GLFW.glfwCreateStandardCursor(221189)),
    RESIZE_VERTICAL(GLFW.glfwCreateStandardCursor(221190)),
    TEXT(GLFW.glfwCreateStandardCursor(221186)),
    CROSSHAIR(GLFW.glfwCreateStandardCursor(221187)),
    NOT_ALLOWED(GLFW.glfwCreateStandardCursor(221194)),
    RESIZE_ALL(GLFW.glfwCreateStandardCursor(221193));

    private final long handle;
    private static final CursorType[] VALUES = $values();

    CursorType(long handle) {
        this.handle = handle;
    }

    private static CursorType[] $values() {
        CursorType[] cursorTypes = new CursorType[8];
        cursorTypes[0] = ARROW;
        cursorTypes[1] = HAND;
        cursorTypes[2] = RESIZE_HORIZONTAL;
        cursorTypes[3] = RESIZE_VERTICAL;
        cursorTypes[4] = TEXT;
        cursorTypes[5] = CROSSHAIR;
        cursorTypes[6] = NOT_ALLOWED;
        cursorTypes[7] = RESIZE_ALL;
        return cursorTypes;
    }

    public long getCode() {
        return this.handle;
    }
}
