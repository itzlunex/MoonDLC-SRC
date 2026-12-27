package us.m0vy.moondlc.m0vyguard;

public class BackIn extends BackEasing {
    public BackIn() {
    }

    public BackIn(float overshoot) {
        super(overshoot);
    }

    @Override
    public float ease(float time, float start, float change, float duration) {
        float overshoot = this.getOvershoot();
        float var6;
        return change * (var6 = time / duration) * var6 * ((overshoot + 1.0F) * var6 - overshoot) + start;
    }
}
