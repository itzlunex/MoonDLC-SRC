package us.m0vy.moondlc.m0vyguard;

public class ScreenMouseClickEvent extends Event {
    private final float mouseX;
    private final float mouseY;
    private final int button;

    public ScreenMouseClickEvent(float mouseX, float mouseY, int button) {
        this.mouseX = mouseX;
        this.mouseY = mouseY;
        this.button = button;
    }

    public int getButton() {
        return this.button;
    }

    public float getMouseY() {
        return this.mouseY;
    }

    public float getMouseX() {
        return this.mouseX;
    }
}
