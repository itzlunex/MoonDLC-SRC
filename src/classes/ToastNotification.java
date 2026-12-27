package us.m0vy.moondlc.m0vyguard;

public class ToastNotification {
    private final NotificationType notificationType;
    private final String message;
    private final Timer timer = new Timer();
    private final long milliseconds;
    private final Animation animation = new Animation(300L, Easing.EXPO_OUT);
    private final Animation animation2 = new Animation(300L, Easing.OVERSHOOT_SOFT);

    public ToastNotification(NotificationType type, String message) {
        this.notificationType = type;
        this.message = message;
        this.milliseconds = 1000L;
    }

    public boolean hasElapsed() {
        return this.animation.getValue() == 0.0F && this.timer.hasElapsed(this.milliseconds);
    }

    public void animateTo() {
        this.animation.animateTo(this.timer.hasElapsed(this.milliseconds) ? 0.0F : 1.0F);
    }

    public String getMessage() {
        return this.message;
    }

    public Timer getTimer() {
        return this.timer;
    }

    public Animation getAnimation2() {
        return this.animation2;
    }

    public long getMilliseconds() {
        return this.milliseconds;
    }

    public NotificationType getNotificationType() {
        return this.notificationType;
    }

    public Animation getAnimation() {
        return this.animation;
    }
}
