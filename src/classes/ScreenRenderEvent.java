package us.m0vy.moondlc.m0vyguard;

public class ScreenRenderEvent extends Event {
    private final ClientDrawContext context;
    private final float delta;

    public ScreenRenderEvent(ClientDrawContext context, float delta) {
        this.context = context;
        this.delta = delta;
    }

    public ClientDrawContext getContext() {
        return this.context;
    }

    public float getDelta() {
        return this.delta;
    }
}
