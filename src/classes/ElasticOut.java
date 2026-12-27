package us.m0vy.moondlc.m0vyguard;

public class ElasticOut extends ElasticEasing {
    public ElasticOut(float amplitude, float period) {
        super(amplitude, period);
    }

    public ElasticOut() {
    }

    @Override
    public float ease(float time, float start, float change, float duration) {
        float change2 = this.getAmplitude();
        float period = this.getPeriod();
        if (time == 0.0F) {
            return start;
        }

        if ((time = time / duration) == 1.0F) {
            return start + change;
        }

        if (period == 0.0F) {
            period = duration * 0.3F;
        }

        float var7 = 0.0F;
        if (change2 < Math.abs(change)) {
            change2 = change;
            var7 = period / 4.0F;
        } else {
            var7 = period / 6.2831855F * (float)Math.asin(change / change2);
        }

        return change2 * (float)Math.pow(2.0, -10.0F * time) * (float)MathUtil.fastSin((time * duration - var7) * 6.283185307179586 / period) + change + start;
    }
}
