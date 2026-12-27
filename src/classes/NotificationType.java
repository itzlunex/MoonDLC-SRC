package us.m0vy.moondlc.m0vyguard;

public enum NotificationType {
    ENABLED("success", ClientColor.SUCCESS),
    DISABLED("error", ClientColor.ERROR),
    INFO("info", new ClientColor(234.0F, 179.0F, 8.0F));

    private final String text;
    private final ClientColor color;
    private static final NotificationType[] VALUES = $values();

    public String getName() {
        return this.text;
    }

    NotificationType(String text, ClientColor success) {
        this.text = text;
        this.color = success;
    }

    public static NotificationType get(String text) {
        for (NotificationType notificationType : values()) {
            if (notificationType.getName().equalsIgnoreCase(text)) {
                return notificationType;
            }
        }

        return INFO;
    }

    private static NotificationType[] $values() {
        return new NotificationType[]{ENABLED, DISABLED, INFO};
    }

    public ClientColor getColor() {
        return this.color;
    }
}
