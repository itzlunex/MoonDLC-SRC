package us.m0vy.moondlc.m0vyguard;

public class MenuElasticIn extends MenuElasticEasing {
    public MenuElasticIn(float amplitude, float period) {
        super(amplitude, period);
    }

    public MenuElasticIn() {
    }

    @Override
    public float ease(float var1, float var2, float amplitude2, float var4) {
        float amplitude = 0.0F;
        float period = 0.0F;
        float var7 = 0.0F;
        float var8 = 0.0F;

        amplitude = this.getAmplitude();
        period = this.getPeriod();
        if (var1 == 0.0F) {
            var8 = var2;
        } else if ((var1 /= var4) == 1.0F) {
            var8 = var2 + amplitude2;
        } else {
            if (period == 0.0F) {
                period = var4 * 0.3F;
            }

            var7 = 0.0F;
            if (!(amplitude < Math.abs(amplitude2))) {
                var7 = period / 6.2831855F * (float)Math.asin(amplitude2 / amplitude);
            } else {
                amplitude = amplitude2;
                var7 = period / 4.0F;
            }

            var8 = -(
                    amplitude
                        * (float)Math.pow(
                            2.0,
                            10.0F * --var1
                        )
                        * (float)MenuMathUtil.fastSin((var1 * var4 - var7) * 6.283185307179586 / period)
                )
                + var2;
        }

        return var8;
    }
}
