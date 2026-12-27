package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.util.math.MatrixStack;

public class IslandNotifications {
    public static CopyOnWriteArrayList<IslandNotification> islandNotifications = new CopyOnWriteArrayList<>();

    private static void trimOldest() {
        int var0 = islandNotifications.size() - 5;
        if (var0 > 0) {
            for (int i = 0; i < var0; i++) {
                IslandNotification islandNotifications2 = (IslandNotification)islandNotifications.get(i);
                if (!islandNotifications2.isExpired() && !islandNotifications2.isFinished()) {
                    islandNotifications2.lastTime = System.currentTimeMillis() - islandNotifications2.displayTime;
                }
            }
        }
    }

    private static void drawRoundedRect(
        MatrixStack matrices,
        float x,
        float y,
        float width,
        float height,
        float var5,
        float moduleBase,
        float var7,
        String text3,
        String text4,
        boolean closing,
        long lastTime
    ) {
        int var13 = Math.max(0, Math.min(255, (int)(200.0F * var7)));
        int alpha = Math.max(0, Math.min(255, (int)(255.0F * var7)));
        Color color = new Color(12, 12, 18, var13);
        RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x, y, width, height, 3.0F * moduleBase, color);
        long var16 = System.currentTimeMillis() - lastTime;
        float var18 = 2000.0F;
        float var19 = Math.max(0.0F, 1.0F - (float)var16 / var18);
        float height2 = 1.5F * moduleBase;
        float var21 = width - 4.0F * moduleBase;
        float width2 = var21 * var19;
        Color color2 = ThemeColorUtil.getThemeColor(alpha);
        if (width2 > 0.0F && (text3.equals("Disabled") || text3.equals("Enabled") || text3.equals("Loaded config"))) {
            RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x + 2.0F * moduleBase, y + height - height2 - 1.5F * moduleBase, width2, height2, height2 / 2.0F, color2);
        }

        String text = "q";
        BasicFont iconDeshuxFont = Fonts.ICON_DESHUX_FONT;
        float size = 11.0F * moduleBase;
        Color color3 = closing ? ThemeColorUtil.getThemeColor(alpha) : new Color(150, 150, 150, alpha);
        float var28 = height - var5 * 1.5F;
        float y2 = y + (height - size) / 2.0F - 0.5F * moduleBase;
        iconDeshuxFont.draw(matrices, text, x + var5, y2, size, color3, 0.0F);
        BasicFont sfMediumFont = Fonts.SF_MEDIUM_FONT;
        float size2 = 6.8F * moduleBase;
        float x2 = x + var5 * 1.5F + var28 + 2.0F * moduleBase;
        String text2 = text4 + " " + translateTitle(text3).toLowerCase() + "!";
        sfMediumFont.draw(matrices, text2, x2, y + height / 2.0F - size2 / 2.2F - 0.5F * moduleBase, size2, new Color(220, 220, 220, alpha), 0.0F);
    }

    public static void add(String name, String message) {
        islandNotifications.add(new IslandNotification(name, message, true, NotificationKind.id_0861));
        trimOldest();
    }

    public static void id_5704(String message) {
        islandNotifications.add(new IslandNotification("Loaded config", message, true, NotificationKind.id_0861));
        trimOldest();
    }

    public static void drawRoundedRect(MatrixStack matrices, float x, float y) {
        float moduleBase = HUDModule.getModuleBase();
        BasicFont productSansMedium = Fonts.PRODUCT_SANS_MEDIUM;
        float size = 6.8F * moduleBase;
        String text2 = "Aura";
        String text3 = translateTitle("Disabled").toLowerCase() + "!";
        String text = text2 + " " + text3;
        float width = productSansMedium.getWidth(text, size);
        float height = 21.0F * moduleBase;
        float var11 = 6.0F * moduleBase;
        float var12 = height - var11 * 1.5F;
        float width2 = var12 + var11 * 2.5F + width + var11;
        drawRoundedRect(matrices, x, y, width2, height, var11, moduleBase, 1.0F, "Disabled", text2, false, 0L);
    }

    public static void id_4774(String text, String message, long displayTime) {
        IslandNotification islandNotification = new IslandNotification(text, message, true, NotificationKind.id_0861);
        islandNotification.displayTime = displayTime;
        islandNotifications.add(islandNotification);
        trimOldest();
    }

    public static void id_5774(MatrixStack matrices, float x2, float targetValue3) {
        if (!islandNotifications.isEmpty()) {
            float moduleBase = HUDModule.getModuleBase();
            float targetValue2 = targetValue3;
            float var5 = 4.0F * moduleBase;

            for (int i = 0; i < islandNotifications.size(); i++) {
                IslandNotification islandNotifications2 = (IslandNotification)islandNotifications.get(i);
                islandNotifications2.timedAnimation.computeTimedAnimation(1.0, 350L, EasingFunction.BACK_OUT, true);
                islandNotifications2.timedAnimation.update();
                if (System.currentTimeMillis() - islandNotifications2.lastTime > 2000L) {
                    islandNotifications2.timedAnimation2.computeTimedAnimation(1.0, 300L, EasingFunction.SINE_OUT, true);
                    islandNotifications2.timedAnimation2.update();
                }

                if (islandNotifications2.isFinished()) {
                    islandNotifications.remove(islandNotifications2);
                    i--;
                } else {
                    float timedAnimation = (float)islandNotifications2.timedAnimation.getValue();
                    float var9 = 1.0F - (float)islandNotifications2.timedAnimation2.getValue();
                    float var10 = var9;
                    if (!(var10 <= 0.01F)) {
                        BasicFont productSansMedium = Fonts.PRODUCT_SANS_MEDIUM;
                        float size = 6.8F * moduleBase;
                        float width = productSansMedium.getWidth(translateTitle(islandNotifications2.name) + " ", size);
                        float width2 = productSansMedium.getWidth(islandNotifications2.message, size);
                        float height = 21.0F * moduleBase;
                        float var16 = 6.0F * moduleBase;
                        float var17 = height + var16;
                        float width3 = var17 + width + width2 + var16 * 2.0F;
                        float targetValue = targetValue2;
                        if (islandNotifications2.timedAnimation3.getValue() == -1.0) {
                            islandNotifications2.timedAnimation3.setValue(targetValue - height * 0.5F);
                        }

                        islandNotifications2.timedAnimation3.computeTimedAnimation(targetValue, 250L, EasingFunction.CUBIC_OUT, true);
                        islandNotifications2.timedAnimation3.update();
                        float y = (float)islandNotifications2.timedAnimation3.getValue();
                        float x = x2;
                        drawRoundedRect(matrices, x, y, width3, height, var16, moduleBase, var10, islandNotifications2.name, islandNotifications2.message, islandNotifications2.closing, islandNotifications2.lastTime);
                        targetValue2 += height + var5;
                    }
                }
            }
        }
    }

    public static void id_5703(String message3, boolean closing) {
        String text = closing ? "Enabled" : "Disabled";
        islandNotifications.add(new IslandNotification(text, message3, closing, NotificationKind.TEXT));
        trimOldest();
    }

    public static String translateTitle(String text) {
        if (text != null && !text.isEmpty()) {
            return switch (text) {
                case "Enabled" -> ConfigKeyUtil.id_5778("notification.enabled", "Enabled");
                case "Disabled" -> ConfigKeyUtil.id_5778("notification.disabled", "Disabled");
                case "Loaded config" -> ConfigKeyUtil.id_5778("notification.loaded_config", "Loaded config");
                default -> ConfigKeyUtil.id_5778("notification." + ConfigKeyUtil.id_5779(text), text);
            };
        } else {
            return "";
        }
    }
}
