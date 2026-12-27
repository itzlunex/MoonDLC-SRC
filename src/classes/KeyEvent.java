package us.m0vy.moondlc.m0vyguard;

public class KeyEvent extends Event {
    private final int action;
    private final int key;

    public KeyEvent(int action, int key) {
        this.action = action;
        this.key = key;
    }

    public int getKey() {
        return this.key;
    }

    public int getAction() {
        return this.action;
    }
}
