package us.m0vy.moondlc.m0vyguard;

public enum MenuMouseButton {
    LEFT(0),
    RIGHT(1),
    MIDDLE(2),
    BUTTON_4(3),
    BUTTON_5(4),
    BUTTON_6(5),
    BUTTON_7(6);

    private final int code;
    private static final MenuMouseButton[] VALUES = $values();

    MenuMouseButton(int code) {
        this.code = code;
    }

    private static MenuMouseButton[] $values() {
        return new MenuMouseButton[]{LEFT, RIGHT, MIDDLE, BUTTON_4, BUTTON_5, BUTTON_6, BUTTON_7};
    }

    public static MenuMouseButton fromButtonIndex(int var0) {
        for (MenuMouseButton menuMouseButton : values()) {
            if (menuMouseButton.getButtonIndex() == var0) {
                return menuMouseButton;
            }
        }

        return LEFT;
    }

    public int getButtonIndex() {
        return this.code;
    }
}
