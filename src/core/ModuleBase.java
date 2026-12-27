package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.List;
import us.movy.moondlc.Moondlc;

public abstract class ModuleBase implements IModule {
    private final ModuleInfo info = this.getClass().getAnnotation(ModuleInfo.class);
    private int key;
    private ModuleCategory category;
    private boolean enabled;
    private boolean id_5588;
    private boolean id_5589 = false;
    private String name;
    private List settings = new ArrayList();
    private final Animation toggleAnimation = new Animation(300L, 0.0F, Easing.EASE_IN_OUT);
    private static final int id_5592 = 958895131;
    private static final int Cls_627 = -187196671;

    @Override
    public String getName() {
        return this.name;
    }

    public ModuleBase() {
        this.name = id_5594(this.info.name());
        ModuleInfo info = this.info;
        this.category = computeModuleCategory(this.info.name(), info.category());
        this.key = this.info.key();
    }

    @Override
    public void onEnable() {
    }

    @Override
    public void onDisable() {
    }

    @Override
    public void setEnabledSilently(boolean enabled) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        this.setEnabled(enabled, true);
    }

    @Override
    public void ncK() {
    }

    @Override
    public void disable() {
        this.setEnabled(false, false);
    }

    @Override
    public void toggle() {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        this.setEnabled(!this.enabled, false);
    }

    @Override
    public void enable() {
        this.setEnabled(true, false);
    }

    @Override
    public void setEnabled(boolean enabled, boolean silent) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        if (this.enabled != enabled) {
            this.enabled = enabled;
            if (!(this instanceof MenuModule) && !silent) {
                ToggleSoundsModule.playToggleSound(this.enabled);
            }

            if (this.enabled) {
                Moondlc.getInstance().getEventManager().register(this);
                if (!silent) {
                    Moondlc.getInstance().getNotificationManager().add(NotificationType.ENABLED, this.name.replace(" ", "")
                            + " "
                            + Localization.translate("enabled")
                            + (Localization.getLanguage() == Language.RU_RU ? KeyUtil.id_5607(this.name) : ""));
                }

                this.onEnable();
            } else {
                Moondlc.getInstance().getEventManager().unregister(this);
                if (!silent) {
                    Moondlc.getInstance().getNotificationManager()
                        .add(
                            NotificationType.DISABLED,
                            this.name.replace(" ", "")
                                + " "
                                + Localization.translate("disabled")
                                + (Localization.getLanguage() == Language.RU_RU ? KeyUtil.id_5607(this.name) : "")
                        );
                }

                this.onDisable();
            }
        }
    }

    @Override
    public boolean isEnabled() {
        return this.enabled;
    }

    private static ModuleCategory computeModuleCategory(String name, ModuleCategory category) {
        String text = id_2793(name);
        int var3 = text.indexOf(0);
        if (var3 >= 0) {
            int var4 = text.length() - 1;
            return var3 < var4 ? ModuleCategory.valueOf(text.substring(var3 + 1)) : category;
        } else {
            return category;
        }
    }

    @Override
    public List<Setting> getSettings() {
        return this.settings;
    }

    @Override
    public ModuleInfo getInfo() {
        return this.info;
    }

    public String id_0573(String text) {
        return "modules.settings."
            + this.getName().toLowerCase().replace(" ", "_")
            + "."
            + text;
    }

    public void setCategory(ModuleCategory category) {
        this.category = category;
    }

    @Override
    public boolean id_2794() {
        return this.id_5588;
    }

    @Override
    public int getKey() {
        return this.key;
    }

    @Override
    public Animation getToggleAnimation() {
        return this.toggleAnimation;
    }

    @Override
    public void setKey(int key) {
        this.key = key;
    }

    @Override
    public ModuleCategory getCategory() {
        return this.category;
    }

    public void id_1612(boolean var1) {
        this.id_5588 = var1;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSettings(List settings) {
        this.settings = settings;
    }

    @Override
    public boolean id_1408() {
        return this.id_5589;
    }

    private static String id_2793(String name) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (name == null) {
            return name;
        }

        if (name.length() < 2) {
            return name;
        }

        if (name.charAt(0) != 8291) {
            return name;
        }

        int var1 = name.charAt(1) - 57856;
        if (var1 >= 0 && var1 <= 255) {
            int var2 = name.length() - 2;
            if ((var2 & 1) != 0) {
                return name;
            }

            int var3 = var2 >> 1;
            char[] chars = new char[var3];

            for (int i = 0; i < var3; i++) {
                int var6 = 2 + (i << 1);
                int var7 = name.charAt(var6) - 57344;
                int var8 = name.charAt(var6 + 1) - 57600;
                int var9 = (var7 & 255) << 8 | var8 & 255;
                int var10 = (var1 * 131 ^ i * 17 ^ 24301)
                    & 65535;
                chars[i] = (char)(var9 ^ var10);
            }

            return new String(chars);
        } else {
            return name;
        }
    }

    private static String id_5594(String name) {
        String text = id_2793(name);
        int var2 = text.indexOf(0);
        return var2 >= 0 ? text.substring(0, var2) : text;
    }

    @Override
    public void id_1381(boolean var1) {
        this.id_5589 = var1;
    }
}
