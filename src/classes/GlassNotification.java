package us.m0vy.moondlc.m0vyguard;

import us.movy.moondlc.Moondlc;

public class GlassNotification {
    private final NotificationType notificationType;
    private final String text;
    private final String text2;
    private final Timer timer = new Timer();
    private final long milliseconds;
    private final Animation animation = new Animation(400L, Easing.OVERSHOOT_STRONG);
    private final Animation animation2 = new Animation(300L, Easing.OVERSHOOT_SOFT);
    private final Animation animation3 = new Animation(300L, Easing.OVERSHOOT_MEDIUM);

    public GlassNotification(NotificationType notificationType, String text, String text2) {
        this.notificationType = notificationType;
        this.text = text;
        this.text2 = text2;
        this.milliseconds = 2000L;
    }

    public void id_5696() {
        this.animation.setDuration(400L);
        this.animation.setEasing(this.timer.hasElapsed(this.milliseconds) ? Easing.ANTICIPATE : Easing.OVERSHOOT_STRONG);
        this.animation.animateTo(this.timer.hasElapsed(this.milliseconds) ? 0.0F : 1.0F);
    }

    public Animation getAnimation() {
        return this.animation;
    }

    public void render(ClientDrawContext context, float target) {
        float var3 = Math.max(MsdfFonts.BOLD.withSize(7.0F).getWidth(this.text), MsdfFonts.SEMIBOLD.withSize(6.0F).getWidth(this.text2));
        float width = var3 + 32.0F;
        this.animation3.setEasing(Easing.OVERSHOOT_SOFT);
        this.animation3.setDuration(300L);
        float x = context.getScaledWindowWidth() / 2.0F - width / 2.0F;
        float y = context.getScaledWindowHeight() - 90.0F - this.animation3.animateTo(target);
        float height = 26.0F;
        int alpha = (int)(255.0F * this.animation.getValue());
        WorldRenderUtil.pushScaled(context.getMatrices(), x + width / 2.0F, y + 12.0F + height / 2.0F, 0.5F + 0.5F * this.animation.getValue());
        if (GlassSettings.isGlassEnabled()) {
            context.drawLiquidGlass(x, y, width, height, 7.0F, 0.08F, BorderRadius.all(7.0F), ClientColor.BLACK.withAlpha(255.0F * this.animation.getValue() * GlassSettings.getGlassFactor()));
            context.drawSquircle(x, y, width, height, 7.0F, BorderRadius.all(7.0F), ThemeColorSetting.getBackgroundColor().withAlpha(255.0F * (0.8F - 0.6F * GlassSettings.getGlassFactor()) * this.animation.getValue()));
        } else {
            context.drawBlurredRect(x, y, width, height, 45.0F, 7.0F, BorderRadius.all(7.0F), ClientColor.BLACK.withAlpha(255.0F * this.animation.getValue() * GlassSettings.getFlatFactor()));
            context.drawSquircle(x, y, width, height, 7.0F, BorderRadius.all(7.0F), new ClientColor(0.0F, 0.0F, 0.0F).withAlpha((int)(140.25F * this.animation.getValue())));
            context.drawRoundedRect(
                x + height / 2.0F - 9.0F, y + height / 2.0F - 9.0F, 18.0F, 18.0F, BorderRadius.all(4.0F), new ClientColor(0.0F, 0.0F, 0.0F).withAlpha((int)(51.0F * this.animation.getValue()))
            );
        }

        context.drawTexture(
            Moondlc.id("icons/" + this.notificationType.getName() + ".png"),
            x + height / 2.0F - 4.5F,
            y + height / 2.0F - 4.5F,
            10.0F,
            10.0F,
            this.notificationType.getColor().withAlpha(alpha * 0.8F)
        );
        context.drawText(MsdfFonts.BOLD.withSize(7.0F), this.text, x + 27.0F, y + 7.0F, ClientColor.BLACK.withAlpha(alpha));
        context.drawText(MsdfFonts.SEMIBOLD.withSize(6.0F), this.text2, x + 27.0F, y + 15.0F, ClientColor.BLACK.withAlpha(alpha));
        WorldRenderUtil.pop(context.getMatrices());
    }

    public Timer getTimer() {
        return this.timer;
    }

    public boolean hasElapsed() {
        return this.animation.getValue() == 0.0F && this.timer.hasElapsed(this.milliseconds);
    }

    public long getMilliseconds() {
        return this.milliseconds;
    }

    public Animation getAnimation2() {
        return this.animation2;
    }

    public NotificationType getNotificationType() {
        return this.notificationType;
    }

    public Animation getAnimation3() {
        return this.animation3;
    }

    public String getText2() {
        return this.text2;
    }

    public String getText() {
        return this.text;
    }
}
