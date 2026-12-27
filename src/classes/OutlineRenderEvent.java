package us.m0vy.moondlc.m0vyguard;

public class OutlineRenderEvent extends Event {
    private final ClientDrawContext context;
    private final float id_3159;

    public OutlineRenderEvent(ClientDrawContext context, float var2) {
        this.context = context;
        this.id_3159 = var2;
    }

    public ClientDrawContext getContext() {
        return this.context;
    }

    public float Cls_272() {
        return this.id_3159;
    }
}
