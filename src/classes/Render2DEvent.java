package us.m0vy.moondlc.m0vyguard;

public class Render2DEvent extends Event {
    private final ClientDrawContext context;
    private final float tickDelta;

    public Render2DEvent(ClientDrawContext ctx, float tickDelta) {
        this.context = ctx;
        this.tickDelta = tickDelta;
    }

    public ClientDrawContext getContext() {
        return this.context;
    }

    public float getTickDelta() {
        return this.tickDelta;
    }
}
