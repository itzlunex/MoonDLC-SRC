package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.util.InputUtil;

public class ModuleCard extends UiBounds {
    private final Animation animation;
    private final Animation animation2;
    private final Animation animation3;
    private final Animation animation4;
    private final Animation animation5;
    private static ClientColor color = new ClientColor(242.0F, 242.0F, 248.0F, 255.0F);
    private static ClientColor color2 = new ClientColor(24.0F, 24.0F, 30.0F, 255.0F);
    private static ClientColor color3 = new ClientColor(113.0F, 113.0F, 122.0F, 255.0F);
    private final IModule module;
    private final CategoryButton categoryButton;
    private boolean forward;
    private boolean id_1731;
    private long lastTime = 0L;
    private boolean hovered = false;
    private boolean binding = false;

    public ModuleCard(IModule module, CategoryButton categoryButton) {
        this.module = module;
        this.categoryButton = categoryButton;
        this.animation = new Animation(280L, 1.0F, Easing.EASE_IN_OUT);
        this.animation2 = new Animation(280L, 1.0F, Easing.EASE_IN_OUT);
        this.animation3 = new Animation(240L, 0.0F, Easing.QUART_OUT);
        this.animation4 = new Animation(90L, Easing.EASE_IN_OUT);
        this.animation5 = new Animation(500L, Easing.EASE_IN_OUT);
    }

    public boolean isBinding() {
        return this.binding;
    }

    @Override
    public void onMouseClicked(double mouseX, double mouseY, MouseButton button) {
        ClickGuiScreen currentScreen = ClickGuiScreen.getCurrentScreen();
        if (this.binding) {
            this.module.setKey(button.getButtonIndex());
            this.binding = false;
        } else {
            float x = this.x + 8.0F;
            String text = this.module.hasKey() ? getKeyLabel(this.module.getKey()) : "";
            if (!text.isEmpty()) {
                float width = MsdfFonts.SEMIBOLD.withSize(6.5F).getWidth(text);
                float width2 = Math.max(13.0F, width + 6.0F);
                if (MouseHoverUtil.isHovered(x, this.y + 4.0F, width2, 14.0, mouseX, mouseY)) {
                    this.binding = true;
                    return;
                }
            }

            float width = 22.0F;
            float x2 = this.x + this.width - width - 8.0F;
            if (MouseHoverUtil.isHovered(x2, this.y + 5.0F, width, 14.0, mouseX, mouseY) && button == MouseButton.LEFT) {
                this.module.toggle();
                UiSounds.uiSoundInstance3.play(0.8F);
            } else {
                switch (ModuleCardSwitchMap.id_3002[button.ordinal()]) {
                    case 1:
                        this.module.toggle();
                        UiSounds.uiSoundInstance3.play(0.8F);
                        break;
                    case 2:
                        if (currentScreen != null && this.hasVisibleSettings()) {
                            currentScreen.openFlyingSettingsTab(this, (float)mouseX, (float)mouseY);
                            UiSounds.uiSoundInstance9.play(0.8F);
                        }
                        break;
                    case 3:
                        if (currentScreen != null) {
                            currentScreen.openKeybindPopup(this, (float)mouseX, (float)mouseY);
                            UiSounds.uiSoundInstance9.play(0.8F);
                        }
                }
            }
        }
    }

    public void drawCenteredText(UiDrawContext context) {
        this.drawCenteredText(context, 1.0F);
    }

    @Override
    protected void draw(UiDrawContext context) {
        this.updateForward(context, 1.0F);
    }

    public void drawRoundedRect(UiDrawContext context) {
        this.drawRoundedRect(context, 1.0F);
    }

    public boolean hasVisibleSettings() {
        return this.module.getSettings() != null && this.module.getSettings().stream().anyMatch(Setting::isVisible);
    }

    public void setBinding(boolean binding) {
        this.binding = binding;
    }

    public void drawToggle(UiDrawContext context) {
        this.drawToggle(context, 1.0F);
    }

    public void id_3010(UiDrawContext context) {
        this.render(context, 1.0F);
    }

    public void drawCenteredText(UiDrawContext context, float animation) {
        float factor = this.animation.getValue() * animation;
        boolean darkMode = ThemeSettings.getInstance().isDarkMode();
        ClientColor color = darkMode ? new ClientColor(250.0F, 250.0F, 250.0F, 255.0F) : color2;
        float x = this.x + 8.0F + this.animation4.getValue() * 1.5F;
        String text = this.binding ? "..." : (this.module.hasKey() ? getKeyLabel(this.module.getKey()) : "");
        if (!text.isEmpty()) {
            float width = MsdfFonts.SEMIBOLD.withSize(6.5F).getWidth(text);
            float var9 = Math.max(13.0F, width + 6.0F);
            float var11 = this.y + 6.0F;
            ClientColor color2 = this.binding ? ThemeColorSetting.textColor : (darkMode ? new ClientColor(180.0F, 180.0F, 185.0F, 255.0F) : new ClientColor(100.0F, 100.0F, 105.0F, 255.0F));
            context.drawCenteredText(MsdfFonts.SEMIBOLD.withSize(6.5F), text, x + var9 / 2.0F, var11 + 2.5F, color2.multiplyAlpha(factor));
            x += var9 + 4.0F;
        }

        context.drawText(MsdfFonts.SEMIBOLD.withSize(8.5F), this.module.getName(), x, this.y + 8.5F, color.multiplyAlpha(factor));
    }

    public Animation getAnimation2() {
        return this.animation2;
    }

    public void drawRoundedRect(UiDrawContext context, float animation) {
        float progress = this.animation3.getValue();
        float factor = this.animation.getValue() * animation;
        boolean darkMode = ThemeSettings.getInstance().isDarkMode();
        ClientColor other2 = ThemeSettings.getInstance().computeColor(this.x);
        String text = this.binding ? "..." : (this.module.hasKey() ? getKeyLabel(this.module.getKey()) : "");
        if (!text.isEmpty()) {
            float x2 = this.x + 8.0F + this.animation4.getValue() * 1.5F;
            float width = MsdfFonts.SEMIBOLD.withSize(6.5F).getWidth(text);
            float width2 = Math.max(13.0F, width + 6.0F);
            float height = 11.0F;
            float x = x2;
            float y = this.y + 6.0F;
            ClientColor color = this.binding ? other2 : (darkMode ? new ClientColor(24.0F, 24.0F, 27.0F, 255.0F) : new ClientColor(225.0F, 225.0F, 230.0F, 255.0F));
            context.drawRoundedRect(x, y, width2, height, BorderRadius.all(3.0F), color.multiplyAlpha(factor));
        }

        float width = 20.0F;
        float height = 11.0F;
        float x = this.x + this.width - width - 8.0F;
        float y = this.y + 6.0F;
        ClientColor other = other2;
        ClientColor color = darkMode ? new ClientColor(28.0F, 28.0F, 32.0F, 255.0F) : new ClientColor(200.0F, 204.0F, 212.0F, 255.0F);
        context.drawRoundedRect(x, y, width, height, BorderRadius.all(5.5F), color.interpolate(other, progress).multiplyAlpha(factor));
    }

    public void drawToggle(UiDrawContext context, float animation) {
        float animation3 = this.animation3.getValue();
        float factor = this.animation.getValue() * animation;
        float var5 = 20.0F;
        float var6 = this.x + this.width - var5 - 8.0F;
        float var7 = this.y + 6.0F;
        float width = 7.0F;
        float x = var6 + 2.0F + 9.0F * animation3;
        context.drawRoundedRect(x, var7 + 2.0F, width, width, BorderRadius.all(3.5F), ThemeColorSetting.textColor.multiplyAlpha(factor));
    }

    public IModule getModule() {
        return this.module;
    }

    public void updateForward(UiDrawContext context, float animation) {
        this.animation3.setEasing(Easing.QUART_OUT);
        this.animation3.animate(this.module.isEnabled());
        this.animation5.animate(this.forward);
        this.animation4.animateTo(this.forward ? (this.id_1731 ? 1.0F : -1.0F) : 0.0F);
        if (this.animation5.getValue() == 1.0F) {
            this.forward = false;
        }

        if (this.animation4.getValue() == 1.0F) {
            this.id_1731 = false;
        }

        if (this.animation4.getValue() == -1.0F) {
            this.id_1731 = true;
        }

        float factor = this.animation.getValue() * animation;
        boolean darkMode = ThemeSettings.getInstance().isDarkMode();
        ClientColor color2 = darkMode ? new ClientColor(16.0F, 16.0F, 17.0F, 255.0F) : color;
        context.drawRoundedRect(this.x, this.y, this.width, this.height, BorderRadius.all(5.0F), color2.multiplyAlpha(factor));
    }

    public void render(UiDrawContext context, float animation) {
        float factor = this.animation.getValue() * animation;
        boolean darkMode = ThemeSettings.getInstance().isDarkMode();
        ClientColor color = darkMode ? new ClientColor(135.0F, 135.0F, 142.0F, 255.0F) : color3;
        String text = this.module.getDescription();
        if (text != null && !text.isEmpty()) {
            float width2 = this.width - 16.0F;
            float width = MsdfFonts.REGULAR.withSize(7.0F).getWidth(text);
            boolean hovered = this.isHovered(context);
            if (hovered && !this.hovered) {
                this.lastTime = System.currentTimeMillis();
            }

            this.hovered = hovered;
            if (width <= width2) {
                context.drawText(MsdfFonts.REGULAR.withSize(7.0F), text, this.x + 8.0F, this.y + 21.0F, color.multiplyAlpha(factor));
            } else if (hovered) {
                long var10 = Math.max(0L, System.currentTimeMillis() - this.lastTime);
                float var12 = width - width2 + 8.0F;
                float var13 = 0.0F;
                if (var10 > 400L) {
                    float var14 = (float)((var10 - 400L) % 3200L) / 3200.0F;
                    float var15 = (float)(Math.sin(var14 * 3.141592653589793 * 2.0 - 1.5707963267948966) * 0.5 + 0.5);
                    var13 = var15 * var12;
                }

                ScissorStack.push(context.getMatrices(), this.x + 8.0F, this.y + 19.0F, width2, 14.0F);
                context.drawText(MsdfFonts.REGULAR.withSize(7.0F), text, this.x + 8.0F - var13, this.y + 21.0F, color.multiplyAlpha(factor));
                ScissorStack.pop();
            } else {
                String text2 = text;

                while (text2.length() > 3 && MsdfFonts.REGULAR.withSize(7.0F).getWidth(text2 + "...") > width2) {
                    text2 = text2.substring(0, text2.length() - 1);
                }

                text2 = text2 + "...";
                context.drawText(MsdfFonts.REGULAR.withSize(7.0F), text2, this.x + 8.0F, this.y + 21.0F, color.multiplyAlpha(factor));
            }
        }
    }

    public Animation getAnimation() {
        return this.animation;
    }

    public static String getKeyLabel(int keyCode) {
        if (keyCode == 0 || keyCode == -1 || keyCode == -999) {
            return "";
        }

        if (keyCode >= 0 && keyCode <= 7) {
            return switch (keyCode) {
                case 0 -> "M1";
                case 1 -> "M2";
                case 2 -> "M3";
                case 3 -> "M4";
                case 4 -> "M5";
                case 5 -> "M6";
                case 6 -> "M7";
                case 7 -> "M8";
                default -> "M" + (keyCode + 1);
            };
        } else if (keyCode >= -100 && keyCode <= -90) {
            int var6 = keyCode + 100;

            return switch (var6) {
                case 0 -> "M1";
                case 1 -> "M2";
                case 2 -> "M3";
                case 3 -> "M4";
                case 4 -> "M5";
                case 5 -> "M6";
                case 6 -> "M7";
                case 7 -> "M8";
                default -> "M" + (var6 + 1);
            };
        } else {
            String keyName = KeyCode.getKeyName(keyCode);
            if (keyName == null || keyName.equals("KEY_NONE") || keyName.equalsIgnoreCase("none")) {
                try {
                    keyName = InputUtil.fromKeyCode(keyCode, -1).getTranslationKey();
                    keyName = keyName.replace("key.keyboard.", "").replace("key.", "").replace(".", "");
                } catch (Exception exception) {
                    keyName = String.valueOf(keyCode);
                }
            }

            keyName = keyName.replace("KEY_", "").replace("KEY", "");
            if (keyName.startsWith("NUMPAD_")) {
                keyName = "Num" + keyName.substring(7);
            }

            if (keyName.equals("LEFT_CONTROL") || keyName.equals("RIGHT_CONTROL")) {
                keyName = "Ctrl";
            }

            if (keyName.equals("LEFT_SHIFT") || keyName.equals("RIGHT_SHIFT")) {
                keyName = "Shift";
            }

            if (keyName.equals("LEFT_ALT") || keyName.equals("RIGHT_ALT")) {
                keyName = "Alt";
            }

            if (keyName.equals("GRAVE_ACCENT")) {
                keyName = "`";
            }

            if (keyName.equals("APOSTROPHE")) {
                keyName = "'";
            }

            if (keyName.equals("SEMICOLON")) {
                keyName = ";";
            }

            if (keyName.equals("BACKSLASH")) {
                keyName = "\\";
            }

            if (keyName.equals("SLASH")) {
                keyName = "/";
            }

            if (keyName.equals("LEFT_BRACKET")) {
                keyName = "[";
            }

            if (keyName.equals("RIGHT_BRACKET")) {
                keyName = "]";
            }

            if (keyName.equals("MINUS")) {
                keyName = "-";
            }

            if (keyName.equals("EQUAL")) {
                keyName = "=";
            }

            if (keyName.equals("PERIOD")) {
                keyName = ".";
            }

            if (keyName.equals("COMMA")) {
                keyName = ",";
            }

            return keyName.toUpperCase();
        }
    }

    public CategoryButton getCategoryButton() {
        return this.categoryButton;
    }
}
