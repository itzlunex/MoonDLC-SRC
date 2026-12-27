package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import us.movy.moondlc.Moondlc;

public class NotificationManager {
    private final List<ToastNotification> notifications = new CopyOnWriteArrayList<>();
    private final List<GlassNotification> glassNotifications = new CopyOnWriteArrayList<>();
    private final EventListener<Render2DEvent> render2DListener = this::onRender2D;

    public NotificationManager() {
        Moondlc.getInstance().getEventManager().register(this);
    }

    public void addIslandNotification(NotificationType disabled, String name, String message) {
        try {
            IslandNotifications.add(name, message);
        } catch (Exception exception) {
        }
    }

    public List getNotifications() {
        return this.notifications;
    }

    public List getGlassNotifications() {
        return this.glassNotifications;
    }

    private void onRender2D(Render2DEvent event) {
        for (ToastNotification toastNotification : this.notifications) {
            toastNotification.animateTo();
        }

        float target = 0.0F;

        for (GlassNotification glassNotification : this.glassNotifications) {
            glassNotification.id_5696();
            glassNotification.render(event.getContext(), target);
            if (glassNotification.getAnimation().getValue() >= 0.5F || !glassNotification.getTimer().hasElapsed(glassNotification.getMilliseconds())) {
                target += 30.0F;
            }
        }

        this.notifications.removeIf(ToastNotification::hasElapsed);
        this.glassNotifications.removeIf(GlassNotification::hasElapsed);
    }

    public void add(NotificationType type, String message) {
        this.notifications.add(new ToastNotification(type, message));

        try {
            String message2 = message.toLowerCase();
            if (!message2.contains("loaded") && !message2.contains("загружен")) {
                boolean closing = message2.contains("enabled") || message2.contains("включен") || message2.contains("enable");
                boolean var5 = message2.contains("disabled") || message2.contains("выключен") || message2.contains("disable");
                if (!closing && !var5) {
                    IslandNotifications.add("Info", message);
                } else {
                    String message3 = message;
                    message3 = message3.replace("enabled", "")
                        .replace("disabled", "")
                        .replace("Enabled", "")
                        .replace("Disabled", "")
                        .replace("включен", "")
                        .replace("выключен", "")
                        .trim();
                    IslandNotifications.id_5703(message3, closing);
                }
            } else {
                IslandNotifications.id_5704(message);
            }
        } catch (Exception exception) {
        }
    }
}
