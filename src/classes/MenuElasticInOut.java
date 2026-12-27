package us.m0vy.moondlc.m0vyguard;

public class MenuElasticInOut extends MenuElasticEasing {
    public MenuElasticInOut(float amplitude, float period) {
        super(amplitude, period);
    }

    public MenuElasticInOut() {
    }

    @Override
    public float ease(float var1, float var2, float amplitude2, float var4) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        float amplitude = this.getAmplitude();
        float period = this.getPeriod();
        if (var1 == 0.0F) {
            return var2;
        }

        if ((var1 = var1 / (var4 / 2.0F)) == 2.0F) {
            return var2 + amplitude2;
        }

        if (period == 0.0F) {
            period = var4 * 0.45000002F;
        }

        float var7 = 0.0F;
        if (amplitude < Math.abs(amplitude2)) {
            amplitude = amplitude2;
            var7 = period / 4.0F;
        } else {
            var7 = period / 6.2831855F * (float)Math.asin(amplitude2 / amplitude);
        }

        return var1 < 1.0F
            ? -0.5F
                    * (
                        amplitude
                            * (float)Math.pow(
                                2.0,
                                10.0F * --var1
                            )
                            * (float)MenuMathUtil.fastSin((var1 * var4 - var7) * 6.283185307179586 / period)
                    )
                + var2
            : amplitude
                    * (float)Math.pow(
                        2.0, -10.0F * --var1
                    )
                    * (float)MenuMathUtil.fastSin((var1 * var4 - var7) * 6.283185307179586 / period)
                    * 0.5F
                + amplitude2
                + var2;
    }
}
