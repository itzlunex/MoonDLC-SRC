package us.m0vy.moondlc.m0vyguard;

public class MouseButtonEvent extends Event {
    private final int button;
    private final int action;

    public MouseButtonEvent(int button, int action) {
        this.button = button;
        this.action = action;
    }

    public int getAction() {
        return this.action;
    }

    public int getButton() {
        return this.button;
    }
}
