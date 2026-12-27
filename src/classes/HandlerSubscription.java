package us.m0vy.moondlc.m0vyguard;

public final class HandlerSubscription {
    private final Runnable action;

    public HandlerSubscription(Runnable action) {
        this.action = action;
    }

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof HandlerSubscription that)) return false;
        return java.util.Objects.equals(this.action, that.action);
    }

    @Override
    public final String toString() {
        return "HandlerSubscription[action=" + this.action + "]";
    }

    @Override
    public final int hashCode() {
        return java.util.Objects.hash(this.action);
    }

    public Runnable action() {
        return this.action;
    }

    public void unsubscribe() {
        this.action.run();
    }
}
