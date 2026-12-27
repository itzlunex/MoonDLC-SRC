package us.m0vy.moondlc.m0vyguard;

public interface IModule extends Toggleable, ClientAccess, ScreenSizeAccess, SettingContainer {
    String getName();

    default void setEnabledSilently(boolean enabled) {
        this.setEnabled(enabled, true);
    }

    void ncK();

    void disable();

    void enable();

    void setEnabled(boolean enabled, boolean silent);

    boolean isEnabled();

    default boolean hasKey() {
        return this.getKey() != -1 && this.getKey() != 0;
    }

    default int getKeyCode() {
        return this.getKey();
    }

    default String getDescription() {
        String key = "modules.descriptions.%s".formatted(this.getName().toLowerCase().replace(" ", "_"));
        String text = Localization.translate(key);
        if (!key.equals(text) && !text.isBlank()) {
            return text;
        }

        ModuleInfo info = this.getInfo();
        return info != null && !decodeText(info.desc()).isBlank() ? decodeText(info.desc()) : "No description available";
    }

    ModuleInfo getInfo();

    boolean id_2794();

    int getKey();

    Animation getToggleAnimation();

    void setKey(int key);

    ModuleCategory getCategory();

    default boolean id_1408() {
        return false;
    }

    static String decodeText(String text) {
        if (text == null) {
            return text;
        }

        if (text.length() < 2) {
            return text;
        }

        if (text.charAt(0) != 8291) {
            return text;
        }

        int var1 = text.charAt(1) - '\ue200';
        if (var1 >= 0 && var1 <= 255) {
            int var2 = text.length() - 2;
            if ((var2 & 1) != 0) {
                return text;
            }

            int var3 = var2 >> 1;
            char[] chars = new char[var3];

            for (int i = 0; i < var3; i++) {
                int var6 = 2 + (i << 1);
                int var7 = text.charAt(var6) - '\ue000';
                int var8 = text.charAt(var6 + 1) - '\ue100';
                int var9 = (var7 & 0xFF) << 8 | var8 & 0xFF;
                int var10 = (var1 * 131 ^ i * 17 ^ 24301) & 65535;
                chars[i] = (char)(var9 ^ var10);
            }

            return new String(chars);
        } else {
            return text;
        }
    }

    default void id_1381(boolean var1) {
    }
}
