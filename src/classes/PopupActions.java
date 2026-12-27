package us.m0vy.moondlc.m0vyguard;

public class PopupActions {
    private final Runnable action;
    private final Runnable action2;

    public PopupActions(Runnable action, Runnable action2) {
        this.action = action;
        this.action2 = action2;
    }

    public Runnable getAction2() {
        return this.action2;
    }

    public Runnable getAction() {
        return this.action;
    }
}
