package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;

public final class WidgetSettingsPopup implements ClientHolder {
    private static WidgetSettingsPopup widgetSettingsPopup = new WidgetSettingsPopup();
    private final GuiAnimation guiAnimation = new GuiAnimation(280L, 0.0F, GuiEasing.OVERSHOOT_STRONG);
    private final Map<Object, Float> map = new HashMap<>();
    private Widget widget;
    private float mouseX;
    private float mouseY;
    private float id_0991;
    private float id_1860;
    private float height;
    private boolean booleanSetting;
    private boolean id_2559 = true;
    private boolean id_2256;
    private SliderWidgetSetting sliderWidgetSetting;
    private boolean id_6893;
    private float id_0795;
    private float id_5081;
    private long lastTime = System.currentTimeMillis();

    private WidgetSettingsPopup() {
    }

    private void id_2930() {
        if (this.sliderWidgetSetting != null) {
            float mouseX = this.getMouseX();
            float var2 = this.mouseX + 6.0F;
            String text = this.sliderWidgetSetting.getFormattedValue();
            float width = Fonts.SF_REGULAR.getWidth(text, 5.8F);
            float var5 = 114.0F - width - 5.0F;
            float value = (mouseX - var2) / var5;
            this.sliderWidgetSetting.setProgress(value);
        }
    }

    private float getMouseY() {
        return (float)(mc.mouse.getY() / mc.getWindow().getScaleFactor());
    }

    public void close() {
        if (this.booleanSetting) {
            this.booleanSetting = false;
            this.sliderWidgetSetting = null;
            this.id_6893 = false;
            this.guiAnimation.setGuiEasing(GuiEasing.ANTICIPATE);
            this.guiAnimation.setDuration(200L);
            this.guiAnimation.animate(false);
        }
    }

    public boolean id_6896() {
        return !this.id_2559 && this.booleanSetting && this.widget != null;
    }

    private boolean isAvailable() {
        return mc.player != null && mc.world != null && mc.currentScreen instanceof ChatScreen && HUDModule.getInstance().isEnabled();
    }

    public void open(Widget widget, float mouseX, float mouseY) {
        if (widget != null) {
            HudElementsPopup.getInstance().close();
            this.widget = widget;
            this.booleanSetting = true;
            this.id_2559 = false;
            this.sliderWidgetSetting = null;
            this.id_6893 = false;
            this.guiAnimation.setGuiEasing(GuiEasing.OVERSHOOT_STRONG);
            this.guiAnimation.setDuration(280L);
            this.guiAnimation.animate(true);
            this.updateHeight();
            float scaledWidth = mc.getWindow().getScaledWidth();
            float scaledHeight = mc.getWindow().getScaledHeight();
            this.id_0991 = MathHelper.clamp(mouseX - 8.0F, 4.0F, Math.max(4.0F, scaledWidth - 126.0F - 4.0F));
            this.id_1860 = MathHelper.clamp(mouseY - 8.0F, 4.0F, Math.max(4.0F, scaledHeight - this.height - 4.0F));
            if (this.id_2559 || !this.id_2256) {
                this.mouseX = this.id_0991;
                this.mouseY = this.id_1860;
                this.id_2256 = true;
            }
        }
    }

    private Widget getWidget() {
        for (Widget widget : WidgetManager.getInstance().getWidgets()) {
            if (widget.isWidgetEnabled() && widget.getDraggable() != null && widget.getDraggable().isHovering()) {
                return widget;
            }
        }

        return null;
    }

    private void drawRoundedRect(MatrixStack matrices, ModeWidgetSetting modeWidgetSetting, float y4, float value2) {
        float x = this.mouseX + 6.0F;
        float y = y4;
        Color color = new Color(255, 255, 255, Math.round(235.0F * value2));
        Fonts.SF_REGULAR.draw(matrices, modeWidgetSetting.getName(), x, y, 6.4F, color, 0.0F);
        float y2 = y4 + 8.5F;
        float var9 = 114.0F;
        List strings = modeWidgetSetting.getStrings();
        int stringCount = strings.size();
        float var12 = 3.0F;
        float width2 = (var9 - (stringCount - 1) * var12) / stringCount;
        float height = 11.8F;
        float radius = 2.5F;
        float mouseX = this.getMouseX();
        float mouseY = this.getMouseY();

        for (int i = 0; i < stringCount; i++) {
            String text = (String)strings.get(i);
            float x2 = x + i * (width2 + var12);
            boolean modeWidgetSetting2 = modeWidgetSetting.isSelected(text);
            boolean hovered = MouseSensitivityUtil.isHovered(mouseX, mouseY, x2, y2, width2, height);
            String text2 = modeWidgetSetting.getName() + "_" + text;
            float var24 = this.map.getOrDefault(text2, 0.0F);
            var24 += (hovered ? 1.0F : 0.0F - var24) * 0.3F;
            this.map.put(text2, var24);
            Color color2;
            Color color3;
            if (modeWidgetSetting2) {
                Color themeColor = ThemeColorUtil.getThemeColor();
                color2 = new Color(themeColor.getRed(), themeColor.getGreen(), themeColor.getBlue(), Math.round(255.0F * value2));
                color3 = new Color(255, 255, 255, Math.round(255.0F * value2));
            } else {
                int var31 = Math.min(42, 20 + Math.round(16.0F * var24));
                color2 = new Color(var31, var31, var31, Math.round(255.0F * value2));
                color3 = new Color(185, 185, 185, Math.round(230.0F * value2));
            }

            RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x2, y2, width2, height, radius, color2);
            float width = Fonts.SF_REGULAR.getWidth(text, 6.4F);
            float x3 = x2 + (width2 - width) / 2.0F;
            float y3 = y2 + (height - 6.4F) / 2.0F - 0.2F;
            Fonts.SF_REGULAR.draw(matrices, text, x3, y3, 6.4F, color3, 0.0F);
        }
    }

    private void drawRoundedRect(MatrixStack matrices, float value2) {
        Color themeColor = ThemeColorUtil.getThemeColor();
        Color color = new Color(themeColor.getRed(), themeColor.getGreen(), themeColor.getBlue(), Math.round(255.0F * value2));
        Color color2 = new Color(255, 255, 255, Math.round(255.0F * value2));
        Color color3 = new Color(117, 117, 117, Math.round(220.0F * value2));
        Color color4 = new Color(28, 28, 28, Math.round(255.0F * value2));
        float size = 9.5F;
        float x4 = this.mouseX + 6.0F + 1.0F;
        float y2 = this.mouseY + (19.0F - size) / 2.0F;
        if (this.widget.id_6905()) {
            BasicFont basicFont = this.widget.getBasicFont();
            String text = this.widget.id_6907();
            float width = basicFont.getWidth(text, size);
            basicFont.draw(matrices, text, x4 + (size - width) / 2.0F, y2 + 0.6F, size, color, 0.0F);
        } else {
            Identifier id = this.widget.getIdentifier();
            this.addQuad(matrices, id, x4, y2, size, size, color);
        }

        String text = this.widget.getDisplayName();
        float x = x4 + size + 4.0F;
        float y = this.mouseY + 6.5F;
        float size2 = 7.2F;
        Fonts.SF_REGULAR.draw(matrices, text, x, y, size2, color2, 0.0F);
        float width = Fonts.SF_REGULAR.getWidth(text, size2);
        float x2 = x + width + 3.0F;
        Fonts.SF_REGULAR.draw(matrices, "•", x2, y - 0.2F, size2, color3, 0.0F);
        float x3 = x2 + Fonts.SF_REGULAR.getWidth("•", size2) + 3.0F;
        Fonts.SF_REGULAR.draw(matrices, "Settings", x3, y, size2, color2, 0.0F);
        RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, this.mouseX + 6.0F, this.mouseY + 19.0F - 0.5F, 114.0F, 0.8F, 0.0F, color4);
    }

    private void drawRoundedRect(MatrixStack matrices, SliderWidgetSetting sliderWidgetSetting, float y4, float value2, float var5) {
        float x = this.mouseX + 6.0F;
        float y = y4;
        Color color = new Color(255, 255, 255, Math.round(235.0F * value2));
        Fonts.SF_REGULAR.draw(matrices, sliderWidgetSetting.getName(), x, y, 6.4F, color, 0.0F);
        String text = sliderWidgetSetting.getFormattedValue();
        float width = Fonts.SF_REGULAR.getWidth(text, 5.8F);
        float x2 = this.mouseX + 126.0F - 6.0F - width;
        float var12 = y4 + 8.5F;
        Fonts.SF_REGULAR.draw(matrices, text, x2, var12 - 0.5F, 5.8F, color, 0.0F);
        float x3 = x;
        float y2 = y4 + 9.0F;
        float width2 = 114.0F - width - 5.0F;
        float height = 3.0F;
        float radius = 1.5F;
        RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x3, y2, width2, height, radius, new Color(20, 20, 20, Math.round(255.0F * value2)));
        float progress = sliderWidgetSetting.computeProgress(var5);
        float width3 = Math.max(height, width2 * progress);
        Color themeColor = ThemeColorUtil.getThemeColor();
        Color color2 = new Color(themeColor.getRed(), themeColor.getGreen(), themeColor.getBlue(), Math.round(255.0F * value2));
        RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x3, y2, width3, height, radius, color2);
        float width4 = 5.6F;
        float topLeftRadius = width4 / 2.0F;
        float x4 = x3 + width2 * progress - topLeftRadius;
        float y3 = y2 + height / 2.0F - topLeftRadius;
        GuiRenderUtil.drawRoundedRect(matrices, x4, y3, width4, width4, GuiBorderRadius.all(topLeftRadius), new GuiColor(225, 225, 225, (int)(255.0F * value2)));
    }

    private void updateHeight() {
        if (this.widget == null) {
            this.height = 70.0F;
        } else {
            float height = 21.5F;

            for (WidgetSetting widgetSetting : this.widget.getWidgetSettings()) {
                if (widgetSetting instanceof ModeWidgetSetting || widgetSetting instanceof ToggleWidgetSetting) {
                    height += 26.0F;
                } else if (widgetSetting instanceof TextWidgetSetting textWidgetSetting) {
                    int var5 = (textWidgetSetting.getList().size() + 1) / 2;
                    height += 10.0F + var5 * 14.5F;
                } else if (widgetSetting instanceof SliderWidgetSetting) {
                    height += 21.0F;
                }
            }

            height += 4.0F;
            this.height = height;
        }
    }

    private void updateSliderWidgetSetting(float mouseX, float mouseY, int var3) {
        if (this.widget != null && var3 == 0) {
            float var4 = this.mouseY + 19.0F + 2.5F;

            for (WidgetSetting widgetSetting : this.widget.getWidgetSettings()) {
                if (widgetSetting instanceof ModeWidgetSetting modeWidgetSetting) {
                    float y = var4 + 8.5F;
                    float var28 = 114.0F;
                    List strings = modeWidgetSetting.getStrings();
                    int stringCount = strings.size();
                    float var37 = 3.0F;
                    float width = (var28 - (stringCount - 1) * var37) / stringCount;
                    float height = 11.8F;

                    for (int i = 0; i < stringCount; i++) {
                        float x = this.mouseX + 6.0F + i * (width + var37);
                        if (MouseSensitivityUtil.isHovered(mouseX, mouseY, x, y, width, height)) {
                            modeWidgetSetting.setValue((String)strings.get(i));
                            return;
                        }
                    }

                    var4 += 26.0F;
                } else if (!(widgetSetting instanceof TextWidgetSetting textWidgetSetting)) {
                    if (widgetSetting instanceof SliderWidgetSetting sliderWidgetSetting) {
                        float var23 = this.mouseX + 6.0F;
                        float var26 = var4 + 9.0F;
                        String text = sliderWidgetSetting.getFormattedValue();
                        float width = Fonts.SF_REGULAR.getWidth(text, 5.8F);
                        float var35 = 114.0F - width - 5.0F;
                        float var39 = 7.0F;
                        if (MouseSensitivityUtil.isHovered(mouseX, mouseY, var23 - 2.0F, var26 - 2.5F, var35 + 4.0F, var39 + 5.0F)) {
                            this.sliderWidgetSetting = sliderWidgetSetting;
                            float value = (mouseX - var23) / var35;
                            sliderWidgetSetting.setProgress(value);
                            return;
                        }

                        var4 += 21.0F;
                    } else if (widgetSetting instanceof ToggleWidgetSetting toggleWidgetSetting) {
                        float y = var4 + 8.5F;
                        float var27 = 114.0F;
                        float var30 = 3.0F;
                        float width = (var27 - var30) / 2.0F;
                        float height = 11.8F;
                        if (MouseSensitivityUtil.isHovered(mouseX, mouseY, this.mouseX + 6.0F, y, width, height)) {
                            toggleWidgetSetting.setEnabled(true);
                            return;
                        }

                        if (MouseSensitivityUtil.isHovered(mouseX, mouseY, this.mouseX + 6.0F + width + var30, y, width, height)) {
                            toggleWidgetSetting.setEnabled(false);
                            return;
                        }

                        var4 += 26.0F;
                    }
                } else {
                    float var12 = 114.0F;
                    List list = textWidgetSetting.getList();
                    float var14 = 3.0F;
                    float width = (var12 - var14) / 2.0F;
                    float height = 11.5F;

                    for (int i = 0; i < list.size(); i++) {
                        int var18 = i % 2;
                        int var19 = i / 2;
                        String list2 = (String)list.get(i);
                        float x = this.mouseX + 6.0F + var18 * (width + var14);
                        float y = var4 + 8.5F + var19 * (height + var14);
                        if (MouseSensitivityUtil.isHovered(mouseX, mouseY, x, y, width, height)) {
                            textWidgetSetting.id_5709(list2);
                            return;
                        }
                    }

                    int var38 = (list.size() + 1) / 2;
                    var4 += 10.0F + var38 * 14.5F;
                }
            }
        }
    }

    private void drawRoundedRect(MatrixStack matrices, ToggleWidgetSetting toggleWidgetSetting, float y4, float value2) {
        float x = this.mouseX + 6.0F;
        float y = y4;
        Color color = new Color(255, 255, 255, Math.round(235.0F * value2));
        Fonts.SF_REGULAR.draw(matrices, toggleWidgetSetting.getName(), x, y, 6.4F, color, 0.0F);
        float y2 = y4 + 8.5F;
        float var9 = 114.0F;
        float var10 = 3.0F;
        float width2 = (var9 - var10) / 2.0F;
        float height = 11.8F;
        float radius = 2.5F;
        String[] parts = new String[]{"Enabled", "Disabled"};
        boolean[] var15 = new boolean[]{toggleWidgetSetting.isEnabled(), !toggleWidgetSetting.isEnabled()};
        float mouseX = this.getMouseX();
        float mouseY = this.getMouseY();

        for (int i = 0; i < 2; i++) {
            String text = parts[i];
            boolean var20 = var15[i];
            float x2 = x + i * (width2 + var10);
            boolean hovered = MouseSensitivityUtil.isHovered(mouseX, mouseY, x2, y2, width2, height);
            Color color2;
            Color color3;
            if (var20) {
                Color themeColor = ThemeColorUtil.getThemeColor();
                color2 = new Color(themeColor.getRed(), themeColor.getGreen(), themeColor.getBlue(), Math.round(255.0F * value2));
                color3 = new Color(255, 255, 255, Math.round(255.0F * value2));
            } else {
                int var28 = hovered ? 34 : 20;
                color2 = new Color(var28, var28, var28, Math.round(255.0F * value2));
                color3 = new Color(185, 185, 185, Math.round(230.0F * value2));
            }

            RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x2, y2, width2, height, radius, color2);
            float width = Fonts.SF_REGULAR.getWidth(text, 6.4F);
            float x3 = x2 + (width2 - width) / 2.0F;
            float y3 = y2 + (height - 6.4F) / 2.0F - 0.2F;
            Fonts.SF_REGULAR.draw(matrices, text, x3, y3, 6.4F, color3, 0.0F);
        }
    }

    private void drawRoundedRect(MatrixStack matrices, float value2, float var3) {
        Color color = new Color(9, 9, 9, Math.round(245.0F * value2));
        float radius = 6.0F;
        RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, this.mouseX - 1.5F, this.mouseY - 1.5F, 129.0F, this.height + 3.0F, radius + 1.5F, new Color(0, 0, 0, Math.round(95.0F * value2)));
        RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, this.mouseX, this.mouseY, 126.0F, this.height, radius, color);
        this.drawRoundedRect(matrices, value2);
        float y = this.mouseY + 19.0F + 2.5F;

        for (WidgetSetting widgetSetting : this.widget.getWidgetSettings()) {
            if (widgetSetting instanceof ModeWidgetSetting modeWidgetSetting) {
                this.drawRoundedRect(matrices, modeWidgetSetting, y, value2);
                y += 26.0F;
            } else if (widgetSetting instanceof TextWidgetSetting textWidgetSetting) {
                this.drawRoundedRect(matrices, textWidgetSetting, y, value2);
                int var14 = (textWidgetSetting.getList().size() + 1) / 2;
                y += 10.0F + var14 * 14.5F;
            } else if (widgetSetting instanceof SliderWidgetSetting sliderWidgetSetting) {
                this.drawRoundedRect(matrices, sliderWidgetSetting, y, value2, var3);
                y += 21.0F;
            } else if (widgetSetting instanceof ToggleWidgetSetting toggleWidgetSetting) {
                this.drawRoundedRect(matrices, toggleWidgetSetting, y, value2);
                y += 26.0F;
            }
        }
    }

    private float getMouseX() {
        return (float)(mc.mouse.getX() / mc.getWindow().getScaleFactor());
    }

    public void drawRoundedRect(MatrixStack matrices) {
        if (!this.id_2559) {
            if (!this.isAvailable() || this.widget == null) {
                this.close();
            }

            long now = System.currentTimeMillis();
            float var4 = MathHelper.clamp((float)(now - this.lastTime) / 1000.0F, 0.001F, 0.1F);
            this.lastTime = now;
            this.guiAnimation.animate(this.booleanSetting);
            float value = this.guiAnimation.getCategoryIndex();
            float value2 = MathHelper.clamp(value, 0.0F, 1.0F);
            if (!this.booleanSetting && value2 <= 0.02F && this.guiAnimation.id_5858()) {
                this.id_2559 = true;
                this.id_2256 = false;
                this.widget = null;
                this.sliderWidgetSetting = null;
                this.id_6893 = false;
            } else if (!(value2 <= 0.001F) && this.widget != null) {
                this.updateHeight();
                float scaledWidth = mc.getWindow().getScaledWidth();
                float scaledHeight = mc.getWindow().getScaledHeight();
                if (this.id_6893) {
                    this.id_0991 = MathHelper.clamp(this.getMouseX() - this.id_0795, 4.0F, Math.max(4.0F, scaledWidth - 126.0F - 4.0F));
                    this.id_1860 = MathHelper.clamp(this.getMouseY() - this.id_5081, 4.0F, Math.max(4.0F, scaledHeight - this.height - 4.0F));
                    this.mouseX = MathHelper.lerp(var4 * 24.0F, this.mouseX, this.id_0991);
                    this.mouseY = MathHelper.lerp(var4 * 24.0F, this.mouseY, this.id_1860);
                } else {
                    this.id_0991 = MathHelper.clamp(this.id_0991, 4.0F, Math.max(4.0F, scaledWidth - 126.0F - 4.0F));
                    this.id_1860 = MathHelper.clamp(this.id_1860, 4.0F, Math.max(4.0F, scaledHeight - this.height - 4.0F));
                    this.mouseX = MathHelper.lerp(var4 * 18.0F, this.mouseX, this.id_0991);
                    this.mouseY = MathHelper.lerp(var4 * 18.0F, this.mouseY, this.id_1860);
                    if (Math.abs(this.id_0991 - this.mouseX) < 0.05F) {
                        this.mouseX = this.id_0991;
                    }

                    if (Math.abs(this.id_1860 - this.mouseY) < 0.05F) {
                        this.mouseY = this.id_1860;
                    }
                }

                this.id_2930();
                float x2 = MathHelper.clamp(value, 0.0F, 1.15F);
                float x = this.mouseX + 63.0F;
                float y = this.mouseY + this.height / 2.0F;
                matrices.push();
                matrices.translate(0.0F, 0.0F, 2500.0F);
                matrices.translate(x, y, 0.0F);
                matrices.scale(x2, x2, 1.0F);
                matrices.translate(-x, -y, 0.0F);

                try {
                    this.drawRoundedRect(matrices, value2, var4);
                } finally {
                    matrices.pop();
                }
            }
        }
    }

    private void drawRoundedRect(MatrixStack matrices, TextWidgetSetting textWidgetSetting, float y4, float value2) {
        float x = this.mouseX + 6.0F;
        float y = y4;
        Color color = new Color(255, 255, 255, Math.round(235.0F * value2));
        Fonts.SF_REGULAR.draw(matrices, textWidgetSetting.getName(), x, y, 6.4F, color, 0.0F);
        float var8 = 114.0F;
        List list = textWidgetSetting.getList();
        float var10 = 3.0F;
        float width2 = (var8 - var10) / 2.0F;
        float height = 11.5F;
        float radius = 2.5F;
        float mouseX = this.getMouseX();
        float mouseY = this.getMouseY();

        for (int i = 0; i < list.size(); i++) {
            int var17 = i % 2;
            int var18 = i / 2;
            String text = (String)list.get(i);
            float x2 = x + var17 * (width2 + var10);
            float y2 = y4 + 8.5F + var18 * (height + var10);
            boolean var22 = textWidgetSetting.contains(text);
            boolean hovered = MouseSensitivityUtil.isHovered(mouseX, mouseY, x2, y2, width2, height);
            Color color2;
            Color color3;
            if (var22) {
                Color themeColor = ThemeColorUtil.getThemeColor();
                color2 = new Color(themeColor.getRed(), themeColor.getGreen(), themeColor.getBlue(), Math.round(255.0F * value2));
                color3 = new Color(255, 255, 255, Math.round(255.0F * value2));
            } else {
                int var29 = hovered ? 34 : 20;
                color2 = new Color(var29, var29, var29, Math.round(255.0F * value2));
                color3 = new Color(185, 185, 185, Math.round(230.0F * value2));
            }

            RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x2, y2, width2, height, radius, color2);
            float width = Fonts.SF_REGULAR.getWidth(text, 6.4F);
            float x3 = x2 + (width2 - width) / 2.0F;
            float y3 = y2 + (height - 6.4F) / 2.0F - 0.2F;
            Fonts.SF_REGULAR.draw(matrices, text, x3, y3, 6.4F, color3, 0.0F);
        }
    }

    public boolean id_6916(int var1, int var2) {
        if (!this.isAvailable()) {
            this.close();
            return false;
        }

        float mouseX = this.getMouseX();
        float mouseY = this.getMouseY();
        if (var2 == 0) {
            if (this.id_6893) {
                this.id_6893 = false;
                return true;
            }

            if (this.sliderWidgetSetting != null) {
                this.sliderWidgetSetting = null;
                WidgetSettingsStorage.getInstance().save();
                return true;
            }
        }

        if (var2 == 1) {
            if (!this.id_2559 && this.booleanSetting && this.widget != null) {
                if (this.isMouseOver(mouseX, mouseY)) {
                    if (var1 == 0 && mouseY >= this.mouseY && mouseY <= this.mouseY + 19.0F) {
                        this.id_6893 = true;
                        this.id_0795 = mouseX - this.mouseX;
                        this.id_5081 = mouseY - this.mouseY;
                        return true;
                    }

                    this.updateSliderWidgetSetting(mouseX, mouseY, var1);
                    return true;
                }

                if (var1 == 1) {
                    Widget widget = this.getWidget();
                    if (widget != null) {
                        this.open(widget, mouseX, mouseY);
                        return true;
                    }
                }

                if (var1 == 0) {
                    this.close();
                    return false;
                }
            } else if (var1 == 1) {
                Widget widget = this.getWidget();
                if (widget != null) {
                    this.open(widget, mouseX, mouseY);
                    return true;
                }
            }
        }

        return false;
    }

    public boolean id_6918(double var1, double var3) {
        return !this.id_2559 && this.booleanSetting && this.isAvailable() && this.isMouseOver(this.getMouseX(), this.getMouseY());
    }

    public static WidgetSettingsPopup getInstance() {
        return widgetSettingsPopup;
    }

    private boolean isMouseOver(float mouseX, float mouseY) {
        return MouseSensitivityUtil.isInsideRounded(mouseX, mouseY, this.mouseX, this.mouseY, 126.0F, this.height, 6.0F);
    }

    private void addQuad(MatrixStack matrices, Identifier id, float x, float y, float size, float size2, Color color) {
        if (id != null) {
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            RenderSystem.setShaderTexture(0, id);
            Matrix4f matrix = matrices.peek().getPositionMatrix();
            BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            int argb = color.getRGB();
            buffer.vertex(matrix, x, y, 0.0F).texture(0.0F, 0.0F).color(argb);
            buffer.vertex(matrix, x, y + size2, 0.0F).texture(0.0F, 1.0F).color(argb);
            buffer.vertex(matrix, x + size, y + size2, 0.0F).texture(1.0F, 1.0F).color(argb);
            buffer.vertex(matrix, x + size, y, 0.0F).texture(1.0F, 0.0F).color(argb);
            BufferRenderer.drawWithGlobalProgram(buffer.end());
            RenderSystem.disableBlend();
        }
    }
}
