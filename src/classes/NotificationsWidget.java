package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import net.minecraft.client.util.math.MatrixStack;

public class NotificationsWidget extends AbstractWidget {
    private final SliderWidgetSetting widgetSize;

    @Override
    public String getName() {
        return "Moondlc Notifications";
    }

    public NotificationsWidget() {
        super(78.0F, 158.0F);
        this.getDraggable().setWidth(130.0F);
        this.getDraggable().setHeight(95.0F);
        this.widgetSize = new SliderWidgetSetting("Widget Size", 0.6F, 1.5F, 0.05F, this.getDraggable().getScale(), "%.1f");
        this.widgetSize.onChange(v -> this.id_6148((Float)v));
        this.addSetting(this.widgetSize);
    }

    private void id_6148(Float v) {
        this.getDraggable().setScale(v);
        DraggableManager.getInstance().save();
    }

    @Override
    public void render(MatrixStack matrices) {
        if (IslandNotifications.islandNotifications.isEmpty()) {
            if (this.isChatOpen()) {
                this.drawNotificationKind(matrices);
            }
        } else {
            float x2 = this.roundToHalf(this.getDraggable().getX());
            float var3 = this.roundToHalf(this.getDraggable().getY());
            float previewWidth = this.getPreviewWidth();
            float scaledWidth = mc.getWindow().getScaledWidth();
            float var6 = x2 + previewWidth / 2.0F;
            byte var7 = 0;
            if (var6 < scaledWidth * 0.35F) {
                var7 = 0;
            } else if (var6 > scaledWidth * 0.65F) {
                var7 = 2;
            } else {
                var7 = 1;
            }

            float var8 = 0.0F;

            for (IslandNotification islandNotification : IslandNotifications.islandNotifications) {
                if (!islandNotification.isFinished()) {
                    var8 = Math.max(var8, this.getNotificationWidth(islandNotification));
                }
            }

            float width = Math.max(105.0F, var8);
            this.getDraggable().setWidth(width);
            float var23 = 0.0F;

            for (IslandNotification islandNotification : IslandNotifications.islandNotifications) {
                islandNotification.timedAnimation.computeTimedAnimation(1.0, 330L, EasingFunction.BACK_OUT, true);
                islandNotification.timedAnimation.update();
                if (islandNotification.isExpired()) {
                    islandNotification.timedAnimation2.computeTimedAnimation(1.0, 280L, EasingFunction.SINE_OUT, true);
                    islandNotification.timedAnimation2.update();
                }

                if (islandNotification.isFinished()) {
                    IslandNotifications.islandNotifications.remove(islandNotification);
                } else {
                    float var13 = 1.0F - (float)islandNotification.timedAnimation2.getValue();
                    float timedAnimation = (float)islandNotification.timedAnimation.getValue();
                    float scale = Math.max(0.0F, Math.min(1.0F, var13));
                    if (!(scale <= 0.01F)) {
                        float width2 = this.getNotificationWidth(islandNotification);
                        float x;
                        if (var7 == 1) {
                            x = x2 + (previewWidth - width2) / 2.0F;
                        } else if (var7 == 2) {
                            x = x2 + previewWidth - width2;
                        } else {
                            x = x2;
                        }

                        float var18 = 4.0F;
                        x = Math.max(var18, Math.min(x, scaledWidth - width2 - var18));
                        float targetValue = var3 + var23;
                        if (islandNotification.timedAnimation3.getValue() == -1.0) {
                            islandNotification.timedAnimation3.setValue(targetValue - 8.0F);
                        }

                        islandNotification.timedAnimation3.computeTimedAnimation(targetValue, 240L, EasingFunction.CUBIC_OUT, true);
                        islandNotification.timedAnimation3.update();
                        float y = (float)islandNotification.timedAnimation3.getValue() - (1.0F - timedAnimation) * 5.0F;
                        this.drawIslandNotification(matrices, islandNotification, x, y, width2, scale);
                        var23 += 21.0F;
                    }
                }
            }

            this.getDraggable().setHeight(Math.max(17.0F, Math.max(0.0F, var23 - 4.0F)));
        }
    }

    private float id_6153(float x) {
        return x + this.id_6154();
    }

    private void render(MatrixStack matrices, float x, float y, float width, float scale) {
        MaskStack.drawGlass(matrices, x, y, width, 17.0F, scale, 6.0F);
        MaskStack.drawRoundedRect(matrices, x, y, width, 17.0F, 6.0F, 0.32F, scale);
    }

    private void render(MatrixStack matrices, float x, float y2, String text2, String text, float alpha) {
        BasicFont sfMediumFont = this.getSfMediumFont();
        float y = y2 + 8.5F - 3.55F - 0.8F;
        Color color2 = MaskStack.whiteWithAlpha(alpha);
        Color color = ThemeColorUtil.getThemeColor(Math.round(255.0F * alpha));
        if (text2 == null || text2.isEmpty()) {
            sfMediumFont.draw(matrices, text, x, y, 7.1F, color2, 0.0F);
        } else if (text != null && !text.isEmpty()) {
            sfMediumFont.draw(matrices, text2, x, y, 7.1F, color2, 0.0F);
            float width = sfMediumFont.getWidth(text2, 7.1F);
            sfMediumFont.draw(matrices, text, x + width + 3.0F, y, 7.1F, color, 0.0F);
        } else {
            sfMediumFont.draw(matrices, text2, x, y, 7.1F, color2, 0.0F);
        }
    }

    private float id_6154() {
        return 31.6F;
    }

    private void drawIslandNotification(MatrixStack matrices, IslandNotification islandNotification, float x, float y, float width, float scale) {
        this.render(matrices, x, y, width, scale);
        this.drawNotificationKind(matrices, x, y, scale, islandNotification.notificationKind, islandNotification.closing);
        this.render(matrices, x, y, scale);
        this.render(matrices, this.id_6153(x), y, IslandNotifications.translateTitle(islandNotification.name), islandNotification.message, scale);
    }

    private void drawNotificationKind(MatrixStack matrices) {
        float x = this.roundToHalf(this.getDraggable().getX());
        float y = this.roundToHalf(this.getDraggable().getY());
        float width = this.getPreviewWidth();
        this.render(matrices, x, y, width, 1.0F);
        this.drawNotificationKind(matrices, x, y, 1.0F, NotificationKind.id_0861, true);
        this.render(matrices, x, y, 1.0F);
        float x2 = this.id_6153(x);
        this.render(matrices, x2, y, "Default", "notify", 1.0F);
        this.getDraggable().setWidth(width);
        this.getDraggable().setHeight(17.0F);
    }

    private float getNotificationWidth(IslandNotification islandNotification) {
        String text = IslandNotifications.translateTitle(islandNotification.name);
        String text2 = islandNotification.message;
        float var4 = 0.0F;
        if (text != null && !text.isEmpty()) {
            var4 += this.getSfMediumFont().getWidth(text, 7.1F);
            if (text2 != null && !text2.isEmpty()) {
                var4 += 3.0F + this.getSfMediumFont().getWidth(text2, 7.1F);
            }
        } else if (text2 != null && !text2.isEmpty()) {
            var4 += this.getSfMediumFont().getWidth(text2, 7.1F);
        }

        return this.id_6154() + var4 + 8.0F;
    }

    private void drawNotificationKind(MatrixStack matrices, float x2, float y2, float scale, NotificationKind notificationKind, boolean closing) {
        String text = notificationKind == NotificationKind.id_0861 ? "i" : "q";
        BasicFont iconDeshuxFont = this.getIconDeshuxFont();
        float width = iconDeshuxFont.getWidth(text, 8.1F);
        float x = x2 + 7.0F + 4.5F - width / 2.0F;
        float y = y2 + 8.5F - 4.05F + -0.3F;
        Color color = !closing && notificationKind != NotificationKind.id_0861 ? new Color(150, 150, 150, Math.round(255.0F * scale)) : ThemeColorUtil.getThemeColor(Math.round(255.0F * scale));
        iconDeshuxFont.draw(matrices, text, x, y, 8.1F, color, 0.0F);
    }

    private void render(MatrixStack matrices, float x2, float y2, float scale) {
        BasicFont iconDeshuxFont = this.getIconDeshuxFont();
        float x = x2 + 7.0F + 9.0F + 5.0F - 1.2F;
        float y = y2 + 8.5F - 4.3F + -0.2F;
        iconDeshuxFont.draw(matrices, "{", x, y, 8.6F, MaskStack.createColor(0.58F * scale), 0.0F);
    }

    private float getPreviewWidth() {
        return this.id_6154() + this.getSfMediumFont().getWidth("Default", 7.1F) + 3.0F + this.getSfMediumFont().getWidth("notify", 7.1F) + 8.0F;
    }
}
