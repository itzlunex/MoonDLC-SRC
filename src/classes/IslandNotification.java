package us.m0vy.moondlc.m0vyguard;

public class IslandNotification {
    public String name;
    public String message;
    public boolean closing;
    public NotificationKind notificationKind;
    public long lastTime;
    public long displayTime = 2000L;
    public TimedAnimation timedAnimation = new TimedAnimation();
    public TimedAnimation timedAnimation2 = new TimedAnimation();
    public TimedAnimation timedAnimation3 = new TimedAnimation();

    public IslandNotification(String text, String message, boolean closing) {
        this(text, message, closing, NotificationKind.TEXT);
    }

    public IslandNotification(String name, String message, boolean closing, NotificationKind text) {
        this.name = name;
        this.message = message;
        this.closing = closing;
        this.notificationKind = text;
        this.lastTime = System.currentTimeMillis();
        this.timedAnimation.setSpeedMs(350L);
        this.timedAnimation2.setSpeedMs(300L);
        this.timedAnimation3.setSpeedMs(250L);
        this.timedAnimation.setValue(0.0);
        this.timedAnimation2.setValue(0.0);
        this.timedAnimation3.setValue(-1.0);
    }

    public boolean isExpired() {
        return System.currentTimeMillis() - this.lastTime > this.displayTime;
    }

    public boolean isFinished() {
        return this.isExpired() && this.timedAnimation2.getValue() >= 0.95;
    }
}
