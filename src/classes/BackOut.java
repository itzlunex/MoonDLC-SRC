package us.m0vy.moondlc.m0vyguard;

public class BackOut extends BackEasing {
    public BackOut() {
    }

    public BackOut(float overshoot) {
        super(overshoot);
    }

    @Override
    public float ease(float time, float start, float change, float duration) {
        float overshoot = this.getOvershoot();
        float var6;
        return change * ((var6 = time / duration - 1.0F) * var6 * ((overshoot + 1.0F) * var6 + overshoot) + 1.0F) + start;
    }
}
