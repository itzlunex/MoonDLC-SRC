package us.m0vy.moondlc.m0vyguard;

public class MenuBackIn extends MenuBackEasing {
    public MenuBackIn() {
    }

    public MenuBackIn(float overshoot) {
        super(overshoot);
    }

    @Override
    public float ease(float var1, float var2, float var3, float var4) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        float overshoot = this.getOvershoot();
        float var6;
        return var3 * (var6 = var1 / var4) * var6 * ((overshoot + 1.0F) * var6 - overshoot) + var2;
    }
}
