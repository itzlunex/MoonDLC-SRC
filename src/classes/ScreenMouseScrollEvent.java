package us.m0vy.moondlc.m0vyguard;

public class ScreenMouseScrollEvent extends CancellableEvent {
    private final double vertical;

    public ScreenMouseScrollEvent(double vertical) {
        this.vertical = vertical;
    }

    public double getVertical() {
        return this.vertical;
    }
}
