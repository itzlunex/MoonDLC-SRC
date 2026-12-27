package us.m0vy.moondlc.m0vyguard;

public class DirectionalInputEvent {
    private boolean id_2262 = false;
    private final DirectionalInput directionalInput;

    public DirectionalInputEvent(DirectionalInput directionalInput) {
        this.directionalInput = directionalInput;
    }

    public DirectionalInput getDirectionalInput() {
        return this.directionalInput;
    }

    public void id_3022(boolean var1) {
        this.id_2262 = var1;
    }

    public boolean id_3020() {
        return this.id_2262;
    }
}
