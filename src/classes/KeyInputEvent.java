package us.m0vy.moondlc.m0vyguard;

public final class KeyInputEvent {
    private final int key;
    private final int action;
    private final boolean mouse;

    public KeyInputEvent(int key, int action, boolean mouse) {
        this.key = key;
        this.action = action;
        this.mouse = mouse;
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof KeyInputEvent that)) return false;
        return java.util.Objects.equals(this.key, that.key) && java.util.Objects.equals(this.action, that.action) && java.util.Objects.equals(this.mouse, that.mouse);
    }

    @Override
    public final String toString() {
        return "KeyInputEvent[key=" + this.key + ", " + "action=" + this.action + ", " + "mouse=" + this.mouse + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.key, this.action, this.mouse);
    }

    public int key() {
        return this.key;
    }

    public int action() {
        return this.action;
    }

    public boolean mouse() {
        return this.mouse;
    }
}
