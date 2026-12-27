package us.m0vy.moondlc.m0vyguard;

public enum MouseButton {
    LEFT(0),
    RIGHT(1),
    MIDDLE(2),
    BUTTON_4(3),
    BUTTON_5(4),
    BUTTON_6(5),
    BUTTON_7(6);

    private final int code;
    private static final MouseButton[] VALUES = $values();

    MouseButton(int code) {
        this.code = code;
    }

    private static MouseButton[] $values() {
        MouseButton[] buttons = new MouseButton[7];
        buttons[0] = LEFT;
        buttons[1] = RIGHT;
        buttons[2] = MIDDLE;
        buttons[3] = BUTTON_4;
        buttons[4] = BUTTON_5;
        buttons[5] = BUTTON_6;
        buttons[6] = BUTTON_7;
        return buttons;
    }

    public static MouseButton fromButtonIndex(int var0) {
        for (MouseButton button : values()) {
            if (button.getButtonIndex() == var0) {
                return button;
            }
        }

        return LEFT;
    }

    public int getButtonIndex() {
        return this.code;
    }
}
