package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.registry.Registries;

public class SettingsPanel extends UiBounds implements ScreenSizeAccess {
    public static final float id_8571 = 185.0F;
    public static final float id_8572 = 24.0F;
    public static final float id_4268 = 250.0F;
    public static final float id_8573 = 226.0F;
    private static ClientColor color = new ClientColor(255.0F, 255.0F, 255.0F, 255.0F);
    private static ClientColor color2 = new ClientColor(255.0F, 255.0F, 255.0F, 255.0F);
    private static ClientColor color3 = new ClientColor(255.0F, 255.0F, 255.0F, 255.0F);
    private static ClientColor color4 = new ClientColor(255.0F, 255.0F, 255.0F, 255.0F);
    private static ClientColor color5 = new ClientColor(255.0F, 255.0F, 255.0F, 255.0F);
    private static ClientColor color6 = new ClientColor(239.0F, 68.0F, 68.0F, 255.0F);
    private static ClientColor color7 = new ClientColor(245.0F, 158.0F, 11.0F, 255.0F);
    private static ClientColor color8 = new ClientColor(34.0F, 197.0F, 94.0F, 255.0F);
    private static Identifier closeTexture = Identifier.of("moondlc", "textures/iconpack/close.png");
    private static Identifier minimizeTexture = Identifier.of("moondlc", "textures/iconpack/minimize.png");
    private static Identifier icons8FullScreen48Texture = Identifier.of("moondlc", "textures/iconpack/icons8-full-screen-48.png");
    private final ModuleCard moduleCard;
    private final ClickGuiScreen clickGuiScreen;
    private final Animation animation2;
    private final Animation animation3;
    private final Animation animation4;
    private final ScrollHandler scrollHandler = new ScrollHandler();
    private final Map<BooleanSetting, Animation> animationMap = new HashMap<>();
    private final Map<SliderSetting, Animation> animationMap2 = new HashMap<>();
    private final Map<RangeSetting, Animation> animationMap3 = new HashMap<>();
    private final Map<RangeSetting, Animation> animationMap4 = new HashMap<>();
    private final Map<ModeSetting, Animation> animationMap5 = new HashMap<>();
    private final Map<ModeSetting, Animation> animationMap6 = new HashMap<>();
    private final Map<ModeSetting, Animation> animationMap7 = new HashMap<>();
    private final Map<ModeSetting, Animation> animationMap8 = new HashMap<>();
    private final Map<ColorSetting, Animation> animationMap9 = new HashMap<>();
    private boolean id_1130 = false;
    private SliderSetting slider = null;
    private RangeSetting rangeSetting = null;
    private int id_8590 = 0;
    private ModeSetting modeSetting = null;
    private ColorSetting colorSetting = null;
    private final float[] id_8592 = new float[3];
    private int id_8593 = -1;
    private KeyBindSetting keyBindSetting = null;
    private TextSetting textSetting = null;
    private BlockListSetting blockListSetting = null;
    private final Animation animation = new Animation(240L, 0.0F, Easing.QUART_OUT);
    private final MenuSearchBar menuSearchBar;
    private final ScrollHandler scrollHandler2 = new ScrollHandler();
    private static List list = new java.util.concurrent.CopyOnWriteArrayList<>();
    private boolean open = true;
    private boolean id_2702 = false;
    private boolean dragging = false;
    private float id_0950;
    private float id_3781;

    public SettingsPanel(ModuleCard moduleCard, ClickGuiScreen clickGuiScreen, float x, float y) {
        this.moduleCard = moduleCard;
        this.clickGuiScreen = clickGuiScreen;
        this.x = x;
        this.y = y;
        this.width = 185.0F;
        this.height = 24.0F;
        this.scrollHandler.setSpeed(14.0);
        this.scrollHandler2.setSpeed(14.0);
        this.animation2 = new Animation(240L, 0.0F, Easing.QUART_OUT);
        this.animation3 = new Animation(240L, 0.0F, Easing.QUART_OUT);
        this.animation4 = new Animation(200L, moduleCard.getModule().isEnabled() ? 1.0F : 0.0F, Easing.QUART_OUT);
        this.menuSearchBar = new MenuSearchBar(MsdfFonts.SEMIBOLD.withSize(7.5F));
        this.menuSearchBar.setText3("Search blocks...");
        this.menuSearchBar.setBlack(new ClientColor(30.0F, 30.0F, 35.0F, 255.0F));
    }

    private float Cls_213(UiDrawContext context, RangeSetting rangeSetting, float x5, float y3, float width5, float factor, ClientColor other, boolean darkMode) {
        float value = (rangeSetting.getLower() - rangeSetting.getMinValue()) / (rangeSetting.getMaxValue() - rangeSetting.getMinValue());
        float value2 = (rangeSetting.getUpper() - rangeSetting.getMinValue()) / (rangeSetting.getMaxValue() - rangeSetting.getMinValue());
        ClientColor color = darkMode ? ThemeColorSetting.textColor : new ClientColor(24.0F, 24.0F, 27.0F, 255.0F);
        ClientColor color2 = darkMode ? new ClientColor(20.0F, 20.0F, 20.0F, 255.0F) : new ClientColor(228.0F, 228.0F, 231.0F, 255.0F);
        ClientColor color3 = darkMode ? new ClientColor(35.0F, 35.0F, 35.0F, 255.0F) : new ClientColor(220.0F, 220.0F, 225.0F, 255.0F);
        Animation animation = this.animationMap3.computeIfAbsent(rangeSetting, k -> SettingsPanel.createAnimation(value, k));
        Animation animation2 = this.animationMap4.computeIfAbsent(rangeSetting, k -> SettingsPanel.computeAnimation(value2, k));
        if (this.rangeSetting == rangeSetting) {
            animation.setValue(value);
            animation2.setValue(value2);
        } else {
            animation.animateTo(value);
            animation2.animateTo(value2);
        }

        float animation3 = animation.getValue();
        float animation22 = animation2.getValue();
        context.drawText(MsdfFonts.SEMIBOLD.withSize(8.0F), translateOrPrettify(rangeSetting.getName()), x5, y3, color.multiplyAlpha(factor));
        String text = String.format(Locale.US, "%.1f-%.1f", rangeSetting.getLower(), rangeSetting.getUpper());
        float width = MsdfFonts.BOLD.withSize(7.5F).getWidth(text);
        context.drawText(MsdfFonts.BOLD.withSize(7.5F), text, x5 + width5 - width, y3 + 10.0F, color.multiplyAlpha(factor));
        float x = x5;
        float y = y3 + 11.0F;
        float width2 = width5 - 38.0F;
        context.drawRoundedRect(x, y, width2, 4.0F, BorderRadius.all(2.0F), color2.multiplyAlpha(factor));
        if (!darkMode) {
            context.drawRoundedBorder(x, y, width2, 4.0F, 0.18F, BorderRadius.all(2.0F), color3.multiplyAlpha(factor));
        }

        float x2 = x + width2 * animation3;
        float width3 = Math.max(0.0F, width2 * (animation22 - animation3));
        if (width3 > 0.0F) {
            context.drawRoundedRect(x2, y, width3, 4.0F, BorderRadius.all(2.0F), other.multiplyAlpha(factor));
        }

        float width4 = 8.0F;
        float x3 = x + width2 * animation3 - width4 / 2.0F;
        float x4 = x + width2 * animation22 - width4 / 2.0F;
        float y2 = y + 2.0F - width4 / 2.0F;
        context.drawShadow(x3, y2, width4, width4, 4.0F, BorderRadius.all(width4 / 2.0F), ThemeColorSetting.backgroundColor.multiplyAlpha(0.22F * factor));
        context.drawRoundedRect(x3, y2, width4, width4, BorderRadius.all(width4 / 2.0F), ThemeColorSetting.textColor.multiplyAlpha(factor));
        context.drawRoundedBorder(
            x3,
            y2,
            width4,
            width4,
            0.4F,
            BorderRadius.all(width4 / 2.0F),
            (darkMode ? new ClientColor(55.0F, 55.0F, 60.0F, 255.0F) : new ClientColor(200.0F, 200.0F, 205.0F, 255.0F)).multiplyAlpha(factor)
        );
        context.drawRoundedRect(x3 + 2.0F, y2 + 2.0F, width4 - 4.0F, width4 - 4.0F, BorderRadius.all((width4 - 4.0F) / 2.0F), other.multiplyAlpha(factor));
        context.drawShadow(x4, y2, width4, width4, 4.0F, BorderRadius.all(width4 / 2.0F), ThemeColorSetting.backgroundColor.multiplyAlpha(0.22F * factor));
        context.drawRoundedRect(x4, y2, width4, width4, BorderRadius.all(width4 / 2.0F), ThemeColorSetting.textColor.multiplyAlpha(factor));
        context.drawRoundedBorder(
            x4,
            y2,
            width4,
            width4,
            0.4F,
            BorderRadius.all(width4 / 2.0F),
            (darkMode ? new ClientColor(55.0F, 55.0F, 60.0F, 255.0F) : new ClientColor(200.0F, 200.0F, 205.0F, 255.0F)).multiplyAlpha(factor)
        );
        context.drawRoundedRect(x4 + 2.0F, y2 + 2.0F, width4 - 4.0F, width4 - 4.0F, BorderRadius.all((width4 - 4.0F) / 2.0F), other.multiplyAlpha(factor));
        if (MouseHoverUtil.isHovered(x, y - 5.0F, width2, 14.0, context)) {
            CursorManager.setCursor(CursorType.HAND);
        }

        return 19.0F;
    }

    public float id_8600() {
        if (this.id_2702) {
            return 24.0F;
        }

        float contentHeight = this.getContentHeight();
        float scaledHeight = SCREEN_SIZE.getScaledHeight();
        float var3 = Math.max(40.0F, scaledHeight - this.y - 24.0F - 12.0F);
        float var4 = Math.min(Math.min(226.0F, var3), contentHeight);
        return 24.0F + var4;
    }

    private static String translateOrPrettify(String key) {
        if (key != null && !key.isEmpty()) {
            String text = Localization.translate(key);
            if (text.equals(key) && (key.startsWith("setting.") || key.startsWith("module.") || key.startsWith("settings.") || key.startsWith("modules."))
                )
             {
                text = text.substring(text.lastIndexOf(46) + 1);
            }

            if (!text.matches(".*\\d+.*") || !text.contains(".") && !text.contains("+")) {
                text = text.replaceAll("([a-z])([A-Z])", "$1 $2");
                if (!text.isEmpty() && Character.isLowerCase(text.charAt(0))) {
                    text = Character.toUpperCase(text.charAt(0)) + text.substring(1);
                }

                return text;
            } else {
                return text;
            }
        } else {
            return "";
        }
    }

    public void updateDrag(double mouseX, double mouseY) {
        if (this.dragging) {
            float scaledWidth = SCREEN_SIZE.getScaledWidth();
            float scaledHeight = SCREEN_SIZE.getScaledHeight();
            this.x = MathHelper.clamp((float)(mouseX - this.id_0950), 0.0F, scaledWidth - 185.0F);
            this.y = MathHelper.clamp((float)(mouseY - this.id_3781), 0.0F, scaledHeight - 24.0F);
        }

        if (this.slider != null) {
            float var19 = this.x + 9.0F;
            float var22 = 167.0F;
            float var7 = var19;
            float var8 = var22 - 32.0F;
            float value2 = MathHelper.clamp((float)((mouseX - var7) / var8), 0.0F, 1.0F);
            float value = this.slider.getMin() + value2 * (this.slider.getMax() - this.slider.getMin());
            float step = this.slider.getStep();
            if (step > 0.0F) {
                value = this.slider.getMin() + Math.round((value - this.slider.getMin()) / step) * step;
            }

            this.slider.setValue(value);
            Animation animationMap2 = (Animation)this.animationMap2.get(this.slider);
            if (animationMap2 != null) {
                animationMap2.setValue(value2);
            }
        }

        if (this.rangeSetting != null) {
            float var20 = this.x + 9.0F;
            float var23 = 167.0F;
            float var25 = var20;
            float var27 = var23 - 38.0F;
            float var29 = MathHelper.clamp((float)((mouseX - var25) / var27), 0.0F, 1.0F);
            float var31 = this.rangeSetting.getMinValue() + var29 * (this.rangeSetting.getMaxValue() - this.rangeSetting.getMinValue());
            if (this.id_8590 == 1) {
                this.rangeSetting.id_5504(Math.min(var31, this.rangeSetting.getUpper()));
            } else if (this.id_8590 == 2) {
                this.rangeSetting.id_7622(Math.max(var31, this.rangeSetting.getLower()));
            }

            float value = (this.rangeSetting.getLower() - this.rangeSetting.getMinValue()) / (this.rangeSetting.getMaxValue() - this.rangeSetting.getMinValue());
            float value2 = (this.rangeSetting.getUpper() - this.rangeSetting.getMinValue()) / (this.rangeSetting.getMaxValue() - this.rangeSetting.getMinValue());
            Animation animationMap3 = (Animation)this.animationMap3.get(this.rangeSetting);
            Animation animationMap4 = (Animation)this.animationMap4.get(this.rangeSetting);
            if (animationMap3 != null) {
                animationMap3.setValue(value);
            }

            if (animationMap4 != null) {
                animationMap4.setValue(value2);
            }
        }

        if (this.colorSetting != null && this.id_8593 >= 0) {
            float var21 = (float)(-this.scrollHandler.getScroll());
            float var24 = this.y + 24.0F + 6.0F + var21;
            float var26 = this.x + 9.0F;
            float var28 = 167.0F;
            float var30 = var24;

            for (Setting setting : this.moduleCard.getModule().getSettings()) {
                if (setting.isVisible()) {
                    if (setting == this.colorSetting) {
                        float var36 = var30 + 16.0F;
                        float var37 = 42.0F;
                        if (this.id_8593 == 0) {
                            this.id_8592[1] = MathHelper.clamp(((float)mouseX - var26) / var28, 0.0F, 1.0F);
                            this.id_8592[2] = 1.0F - MathHelper.clamp(((float)mouseY - var36) / var37, 0.0F, 1.0F);
                            int var18 = Color.HSBtoRGB(this.id_8592[0], this.id_8592[1], this.id_8592[2]);
                            this.colorSetting.setColor(new ClientColor(var18 >> 16 & 0xFF, var18 >> 8 & 0xFF, var18 & 0xFF, this.colorSetting.getColor().getAlpha()));
                        } else if (this.id_8593 == 1) {
                            this.id_8592[0] = MathHelper.clamp(((float)mouseX - var26) / var28, 0.0F, 1.0F);
                            int var39 = Color.HSBtoRGB(this.id_8592[0], this.id_8592[1], this.id_8592[2]);
                            this.colorSetting.setColor(new ClientColor(var39 >> 16 & 0xFF, var39 >> 8 & 0xFF, var39 & 0xFF, this.colorSetting.getColor().getAlpha()));
                        } else if (this.id_8593 == 2 && this.colorSetting.isAlphaAllowed()) {
                            float var40 = MathHelper.clamp(((float)mouseX - var26) / var28, 0.0F, 1.0F);
                            this.colorSetting.setColor(new ClientColor(this.colorSetting.getColor().getRed(), this.colorSetting.getColor().getGreen(), this.colorSetting.getColor().getBlue(), var40 * 255.0F));
                        }
                        break;
                    }

                    var30 += this.getSettingHeight(setting) + 6.0F;
                }
            }
        }
    }

    private static Animation createAnimation(ColorSetting colorSetting) {
        return new Animation(220L, 0.0F, Easing.QUART_OUT);
    }

    public void id_1754(double mouseX, double mouseY) {
        this.updateDrag(mouseX, mouseY);
    }

    @Override
    public void onMouseClicked(double mouseX, double mouseY, MouseButton button) {
        float animation2 = this.animation2.getValue();
        if (!(animation2 < 0.01F)) {
            if (this.keyBindSetting != null && button != null) {
                this.keyBindSetting.updateKey(button.getButtonIndex());
                this.keyBindSetting = null;
            } else {
                float width4 = this.id_1130 ? this.width : 185.0F;
                float y = this.y;
                float y6 = y + 7.0F;
                float x4 = this.x + width4 - (this.id_1130 ? 4.0F : 9.0F) - 10.0F;
                float x5 = x4 - 10.0F - 3.0F;
                float x6 = this.id_1130 ? x4 - 10.0F - 4.0F : x5 - 10.0F - 3.0F;
                float scaledHeight = SCREEN_SIZE.getScaledHeight();
                float contentHeight = this.getContentHeight();
                float var15 = Math.max(40.0F, scaledHeight - this.y - 24.0F - 12.0F);
                float var16 = Math.min(Math.min(226.0F, var15), contentHeight);
                float var17 = 24.0F + (this.id_1130 ? Math.max(0.0F, this.height - 24.0F) : var16);
                if (this.blockListSetting != null && this.animation.getValue() > 0.05F) {
                    float width2 = width4;
                    float height4 = 118.0F;
                    float x = this.x;
                    float y5 = y + var17 + 5.0F;
                    if (y5 + height4 > scaledHeight - 5.0F) {
                        y5 = Math.max(5.0F, y - height4 - 5.0F);
                    }

                    float x2 = x + 6.0F;
                    float y2 = y5 + 6.0F;
                    float width = width2 - 12.0F;
                    float height = 14.0F;
                    if (MouseHoverUtil.isHovered(x2, y2, width, height, mouseX, mouseY)) {
                        this.menuSearchBar.setFocused(true);
                        this.menuSearchBar.onMouseClicked(mouseX, mouseY, button);
                        return;
                    }

                    this.menuSearchBar.setFocused(false);
                    float x3 = x + 6.0F;
                    float y3 = y5 + 26.0F;
                    float width3 = width2 - 12.0F;
                    float height2 = height4 - 30.0F;
                    if (MouseHoverUtil.isHovered(x, y3, width2, height2, mouseX, mouseY)) {
                        String menuSearchBar = this.menuSearchBar.getText().trim().toLowerCase();
                        List<Block> blocks = getBlocks().stream().filter(b -> SettingsPanel.id_1465(menuSearchBar, b)).toList();
                        float height3 = 14.0F;
                        float var33 = 2.0F;
                        float var34 = (float)(-this.scrollHandler2.getScroll());
                        float y4 = y3 + var34;

                        for (Block block : blocks) {
                            if (MouseHoverUtil.isHovered(x3, y4, width3, height3, mouseX, mouseY)) {
                                if (this.blockListSetting.contains(block)) {
                                    this.blockListSetting.remove(block);
                                    UiSounds.uiSoundInstance7.play(0.8F);
                                } else {
                                    this.blockListSetting.add(block);
                                    UiSounds.uiSoundInstance8.play(0.8F);
                                }

                                return;
                            }

                            y4 += height3 + var33;
                        }

                        return;
                    }

                    if (MouseHoverUtil.isHovered(x, y5, width2, height4, mouseX, mouseY)) {
                        return;
                    }
                }

                if (MouseHoverUtil.isHovered(x4, y6, 10.0, 10.0, mouseX, mouseY)) {
                    UiSounds.uiSoundInstance10.play(0.8F);
                    if (this.id_1130) {
                        this.clickGuiScreen.closeDockedSettings();
                    } else {
                        this.open = false;
                    }
                } else if (!this.id_1130 && MouseHoverUtil.isHovered(x5, y6, 10.0, 10.0, mouseX, mouseY)) {
                    this.id_2702 = !this.id_2702;
                } else if (MouseHoverUtil.isHovered(x6, y6, 10.0, 10.0, mouseX, mouseY)) {
                    if (this.id_1130) {
                        this.clickGuiScreen.undockSettingsTab(this);
                    } else {
                        this.clickGuiScreen.mergeSettingsTab(this);
                    }
                } else {
                    float width = 20.0F;
                    float height = 11.0F;
                    float x = x6 - 6.0F - width;
                    float y2 = y + (24.0F - height) / 2.0F;
                    if (MouseHoverUtil.isHovered(x, y2, width, height, mouseX, mouseY) && button == MouseButton.LEFT) {
                        this.moduleCard.getModule().toggle();
                        if (this.moduleCard.getModule().isEnabled()) {
                            UiSounds.uiSoundInstance8.play(0.8F);
                        } else {
                            UiSounds.uiSoundInstance7.play(0.8F);
                        }
                    } else if (!this.id_2702 && mouseY > y + 24.0F) {
                        this.id_8603(mouseX, mouseY, button);
                    } else {
                        if (!this.id_1130 && MouseHoverUtil.isHovered(this.x, y, 185.0, 24.0, mouseX, mouseY) && button == MouseButton.LEFT) {
                            this.dragging = true;
                            this.id_0950 = (float)(mouseX - this.x);
                            this.id_3781 = (float)(mouseY - y);
                        }

                        super.onMouseClicked(mouseX, mouseY, button);
                    }
                }
            }
        }
    }

    private float id_8604(UiDrawContext context, ColorSetting colorSetting, float x, float y, float width2, float factor, ClientColor other, boolean darkMode) {
        boolean var9 = this.colorSetting == colorSetting;
        ClientColor color4 = darkMode ? ThemeColorSetting.textColor : new ClientColor(24.0F, 24.0F, 27.0F, 255.0F);
        ClientColor color5 = darkMode ? new ClientColor(122.0F, 122.0F, 122.0F, 255.0F) : new ClientColor(161.0F, 161.0F, 170.0F, 255.0F);
        ClientColor color6 = darkMode ? new ClientColor(20.0F, 20.0F, 20.0F, 255.0F) : new ClientColor(244.0F, 244.0F, 245.0F, 255.0F);
        ClientColor color7 = darkMode ? new ClientColor(55.0F, 55.0F, 55.0F, 255.0F) : new ClientColor(228.0F, 228.0F, 231.0F, 255.0F);
        Animation animation = this.animationMap9.computeIfAbsent(colorSetting, SettingsPanel::createAnimation);
        animation.animateTo(var9 ? 1.0F : 0.0F);
        float animation2 = animation.getValue();
        context.drawText(MsdfFonts.SEMIBOLD.withSize(8.0F), translateOrPrettify(colorSetting.getName()), x, y + 2.0F, color4.multiplyAlpha(factor));
        ClientColor color = colorSetting.getColor();
        String text = String.format("#%02X%02X%02X", (int)color.getRed(), (int)color.getGreen(), (int)color.getBlue());
        float width = MsdfFonts.MEDIUM.withSize(7.5F).getWidth(text);
        float width3 = 12.0F;
        float x3 = x + width2 - width3;
        float y5 = y + 1.0F;
        float x4 = x3 - width - 6.0F;
        context.drawText(MsdfFonts.MEDIUM.withSize(7.5F), text, x4, y + 3.0F, color5.multiplyAlpha(factor));
        context.drawRoundedRect(x3, y5, width3, width3, BorderRadius.all(3.0F), color.multiplyAlpha(factor));
        context.drawRoundedBorder(x3, y5, width3, width3, 0.18F, BorderRadius.all(3.0F), color7.multiplyAlpha(factor));
        if (MouseHoverUtil.isHovered(x, y, width2, 15.0, context)) {
            CursorManager.setCursor(CursorType.HAND);
        }

        if (animation2 > 0.005F) {
            float y2 = y + 16.0F;
            float height2 = 42.0F;
            float height3 = 9.0F;
            float height4 = colorSetting.isAlphaAllowed() ? 9.0F : 0.0F;
            float var27 = height2 + 5.0F + height3 + (colorSetting.isAlphaAllowed() ? 4.0F + height4 : 0.0F);
            float height = var27 * animation2;
            float factor2 = factor * animation2;
            ScissorStack.push(context.getMatrices(), x, y2, width2, height);
            ClientColor color8 = ClientColor.create(this.id_8592[0], 1.0F, 1.0F);
            RenderUtil.drawGradientRoundedRect(context.getMatrices(), x, y2, width2, height2, BorderRadius.all(4.0F), ThemeColorSetting.textColor.multiplyAlpha(factor2), ThemeColorSetting.backgroundColor.multiplyAlpha(factor2), ThemeColorSetting.backgroundColor.multiplyAlpha(factor2), color8.multiplyAlpha(factor2));
            float var31 = x + this.id_8592[1] * width2;
            float var32 = y2 + (1.0F - this.id_8592[2]) * height2;
            context.drawRoundedRect(var31 - 3.0F, var32 - 3.0F, 6.0F, 6.0F, BorderRadius.all(3.0F), ThemeColorSetting.textColor.multiplyAlpha(factor2));
            context.drawRoundedRect(var31 - 1.5F, var32 - 1.5F, 3.0F, 3.0F, BorderRadius.all(1.5F), ThemeColorSetting.backgroundColor.multiplyAlpha(factor2));
            float y3 = y2 + height2 + 5.0F;
            float var34 = width2 / 6.0F;
            ClientColor[] colors = new ClientColor[]{
                new ClientColor(255.0F, 0.0F, 0.0F, 255.0F),
                new ClientColor(255.0F, 255.0F, 0.0F, 255.0F),
                new ClientColor(0.0F, 255.0F, 0.0F, 255.0F),
                new ClientColor(0.0F, 255.0F, 255.0F, 255.0F),
                new ClientColor(0.0F, 0.0F, 255.0F, 255.0F),
                new ClientColor(255.0F, 0.0F, 255.0F, 255.0F),
                new ClientColor(255.0F, 0.0F, 0.0F, 255.0F)
            };

            for (int i = 0; i < 6; i++) {
                float x2 = x + i * var34;
                BorderRadius borderRadius = i == 0 ? BorderRadius.left(3.0F, 3.0F) : (i == 5 ? BorderRadius.right(3.0F, 3.0F) : BorderRadius.BORDER_RADIUS);
                RenderUtil.drawGradientRoundedRect(
                    context.getMatrices(),
                    x2,
                    y3,
                    var34 + 0.5F,
                    height3,
                    borderRadius,
                    colors[i].multiplyAlpha(factor2),
                    colors[i].multiplyAlpha(factor2),
                    colors[i + 1].multiplyAlpha(factor2),
                    colors[i + 1].multiplyAlpha(factor2)
                );
            }

            float var42 = MathHelper.clamp(x + this.id_8592[0] * width2, x + 2.0F, x + width2 - 2.0F);
            context.drawRoundedRect(var42 - 2.0F, y3 - 1.5F, 4.0F, height3 + 3.0F, BorderRadius.all(2.0F), ThemeColorSetting.textColor.multiplyAlpha(factor2));
            if (colorSetting.isAlphaAllowed()) {
                float y4 = y3 + height3 + 4.0F;
                ClientColor color2 = new ClientColor(colorSetting.getColor().getRed(), colorSetting.getColor().getGreen(), colorSetting.getColor().getBlue(), 0.0F);
                ClientColor color3 = new ClientColor(colorSetting.getColor().getRed(), colorSetting.getColor().getGreen(), colorSetting.getColor().getBlue(), 255.0F);
                context.drawRoundedRect(x, y4, width2, height4, BorderRadius.all(3.0F), color6.multiplyAlpha(factor2));
                RenderUtil.drawGradientRoundedRect(context.getMatrices(), x, y4, width2, height4, BorderRadius.all(3.0F), color2.multiplyAlpha(factor2), color2.multiplyAlpha(factor2), color3.multiplyAlpha(factor2), color3.multiplyAlpha(factor2));
                float var40 = colorSetting.getColor().getAlpha() / 255.0F;
                float var41 = MathHelper.clamp(x + var40 * width2, x + 2.0F, x + width2 - 2.0F);
                context.drawRoundedRect(var41 - 2.0F, y4 - 1.5F, 4.0F, height4 + 3.0F, BorderRadius.all(2.0F), ThemeColorSetting.textColor.multiplyAlpha(factor2));
            }

            ScissorStack.pop();
            return 16.0F + height;
        } else {
            return 16.0F;
        }
    }

    public void onMouseDragged(double mouseX, double mouseY, MouseButton button, double var6, double var8) {
        this.updateDrag(mouseX, mouseY);
    }

    private float getContentHeight() {
        float var1 = 6.0F;

        for (Setting setting : this.moduleCard.getModule().getSettings()) {
            if (setting.isVisible()) {
                float settingHeight = this.getSettingHeight(setting);
                var1 += settingHeight + 6.0F;
            }
        }

        return var1 + 6.0F;
    }

    private static boolean id_8605(String menuSearchBar, Block b) {
        return menuSearchBar.isEmpty()
            || b.getName().getString().toLowerCase().contains(menuSearchBar)
            || Registries.BLOCK.getId(b).getPath().toLowerCase().contains(menuSearchBar);
    }

    private float computeHeight(UiDrawContext context, BooleanSetting booleanSetting, float x, float y, float width, float factor, ClientColor other, boolean darkMode) {
        float height = 16.0F;
        boolean hovered = MouseHoverUtil.isHovered(x, y, width, height, context);
        if (hovered) {
            CursorManager.setCursor(CursorType.HAND);
        }

        ClientColor color2 = darkMode ? ThemeColorSetting.textColor : new ClientColor(24.0F, 24.0F, 27.0F, 255.0F);
        ClientColor color3 = darkMode ? new ClientColor(28.0F, 28.0F, 32.0F, 255.0F) : new ClientColor(209.0F, 213.0F, 219.0F, 255.0F);
        Animation animation = this.animationMap.computeIfAbsent(booleanSetting, k -> SettingsPanel.createAnimation(booleanSetting, k));
        animation.animate(booleanSetting.isEnabled());
        float progress = animation.getValue();
        context.drawText(MsdfFonts.SEMIBOLD.withSize(8.0F), translateOrPrettify(booleanSetting.getName()), x, y + 3.5F, color2.multiplyAlpha(factor));
        float width2 = 20.0F;
        float height2 = 11.0F;
        float x2 = x + width - width2;
        float y2 = y + (height - height2) / 2.0F;
        ClientColor color = color3.interpolate(other, progress).multiplyAlpha(factor);
        context.drawRoundedRect(x2, y2, width2, height2, BorderRadius.all(5.5F), color);
        float width3 = 7.0F;
        float x3 = x2 + 2.0F + 9.0F * progress;
        ClientColor color4 = darkMode ? (progress > 0.5F ? ThemeColorSetting.textColor : new ClientColor(12.0F, 12.0F, 12.0F, 255.0F)) : ThemeColorSetting.textColor;
        context.drawRoundedRect(x3, y2 + 2.0F, width3, width3, BorderRadius.all(3.5F), color4.multiplyAlpha(factor));
        return height;
    }

    private static Animation createAnimation(BooleanSetting booleanSetting, BooleanSetting k) {
        return new Animation(200L, booleanSetting.isEnabled() ? 1.0F : 0.0F, Easing.QUART_OUT);
    }

    private float computeHeight(UiDrawContext context, ButtonSetting buttonSetting, float x, float y, float width, float factor, ClientColor other, boolean darkMode) {
        float height = 16.0F;
        boolean hovered = MouseHoverUtil.isHovered(x, y, width, height, context);
        if (hovered) {
            CursorManager.setCursor(CursorType.HAND);
        }

        ClientColor color2 = darkMode ? ThemeColorSetting.textColor : new ClientColor(24.0F, 24.0F, 27.0F, 255.0F);
        ClientColor color3 = darkMode ? new ClientColor(20.0F, 20.0F, 20.0F, 255.0F) : new ClientColor(244.0F, 244.0F, 245.0F, 255.0F);
        ClientColor color4 = darkMode ? new ClientColor(32.0F, 32.0F, 32.0F, 255.0F) : new ClientColor(235.0F, 235.0F, 238.0F, 255.0F);
        ClientColor color = hovered ? color4.multiplyAlpha(factor) : color3.multiplyAlpha(factor);
        context.drawRoundedRect(x, y, width, height, BorderRadius.all(4.0F), color);
        if (!darkMode) {
            context.drawRoundedBorder(x, y, width, height, 0.18F, BorderRadius.all(4.0F), new ClientColor(228.0F, 228.0F, 231.0F, 255.0F).multiplyAlpha(factor));
        }

        context.drawCenteredText(MsdfFonts.BOLD.withSize(8.0F), translateOrPrettify(buttonSetting.getName()), x + width / 2.0F, y + 4.0F, color2.multiplyAlpha(factor));
        return height;
    }

    @Override
    protected void draw(UiDrawContext context) {
        boolean var2 = ClickGuiScreen.getCurrentScreen() != null;
        ThemeSettings themeSettings = ThemeSettings.getInstance();
        this.animation2.setDuration((long)themeSettings.getAnimationSpeedMs());
        this.animation2.animate(this.open && var2);
        this.animation3.animateTo(this.id_2702 ? 1.0F : 0.0F);
        this.animation4.animate(this.moduleCard.getModule().isEnabled());
        this.scrollHandler.update();
        this.updateDrag(context.getMouseX(), context.getMouseY());
        float factor = this.animation2.getValue() * Math.min(1.0F, Math.max(0.0F, this.clickGuiScreen.getMenuAnimation().getValue()));
        if (this.id_1130) {
            factor *= this.clickGuiScreen.getDockedSplitProgress();
        }

        if (!(factor < 0.005F)) {
            boolean darkMode = themeSettings.isDarkMode();
            ClientColor other = themeSettings.computeColor(this.x);
            ClientColor color = darkMode ? new ClientColor(9.0F, 9.0F, 9.0F, 255.0F) : ThemeColorSetting.textColor;
            ClientColor color2 = darkMode ? new ClientColor(24.0F, 24.0F, 24.0F, 255.0F) : new ClientColor(228.0F, 228.0F, 231.0F, 255.0F);
            float width2 = this.id_1130 ? this.width : 185.0F;
            float height;
            float height2;
            if (this.id_1130) {
                height = Math.max(0.0F, this.height - 24.0F);
                height2 = height;
            } else {
                float contentHeight = this.getContentHeight();
                float scaledHeight = SCREEN_SIZE.getScaledHeight();
                float var14 = Math.max(40.0F, scaledHeight - this.y - 24.0F - 12.0F);
                height2 = Math.min(226.0F, var14);
                float from = Math.min(height2, contentHeight);
                height = MathUtil.lerp(from, 0.0, this.animation3.getValue());
                this.height = 24.0F + height;
            }

            float height3 = 24.0F + height;
            float x = this.x;
            float y = this.y;
            context.pushMatrix();
            if (!this.id_1130) {
                float scale = 0.85F + 0.15F * factor;
                MenuAnimationType menuAnimationType = themeSettings.getMenuAnimationType();
                if (menuAnimationType == MenuAnimationType.MultiTaskModule) {
                    float deg = (1.0F - factor) * -18.0F;
                    float deg2 = (1.0F - factor) * 10.0F;
                    context.getMatrices().translate(x + width2 / 2.0F, y + height3 / 2.0F, 0.0F);
                    context.getMatrices().multiply(RotationAxis.POSITIVE_Y.rotationDegrees(deg));
                    context.getMatrices().multiply(RotationAxis.POSITIVE_X.rotationDegrees(deg2));
                    context.getMatrices().scale(scale, scale, 1.0F);
                    context.getMatrices().translate(-(x + width2 / 2.0F), -(y + height3 / 2.0F), 0.0F);
                } else {
                    WorldRenderUtil.pushScaled(context.getMatrices(), x + width2 / 2.0F, y + height3 / 2.0F, scale);
                }
            }

            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, factor);
            if (!this.id_1130) {
                context.drawShadow(x - 4.0F, y - 4.0F, width2 + 8.0F, height3 + 8.0F, 16.0F, BorderRadius.all(8.0F), ThemeColorSetting.backgroundColor.multiplyAlpha((darkMode ? 0.35F : 0.15F) * factor));
                context.drawRoundedRect(x, y, width2, height3, BorderRadius.all(8.0F), color.multiplyAlpha(factor));
                if (!darkMode) {
                    context.drawRoundedBorder(x, y, width2, height3, 0.18F, BorderRadius.all(8.0F), color2.multiplyAlpha(factor));
                }
            }

            this.render(context, x, y, factor, other, darkMode);
            if (height > 2.0F) {
                float x2 = x;
                float y2 = y + 24.0F;
                float width = width2;
                ScissorStack.push(context.getMatrices(), x2, y2, width, height);
                if (!this.id_1130) {
                    context.drawRect(x, y + 24.0F, width2, 0.5F, color2.multiplyAlpha(factor));
                }

                float var26 = this.id_1130 ? 0.0F : 9.0F;
                this.id_8610(context, x + var26, y + 24.0F + 6.0F, factor, other, darkMode, y2, y2 + height, height2);
                ScissorStack.pop();
            }

            context.popMatrix();
            this.render(context, x, y, width2, height3, factor, other, darkMode);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        }
    }

    private void id_8610(UiDrawContext context, float x, float var3, float factor, ClientColor other, boolean darkMode, float y2, float var8, float height2) {
        float var10 = this.id_1130 ? this.width : 185.0F;
        float width = var10 - (this.id_1130 ? 4.0F : 18.0F);
        float var12 = (float)(-this.scrollHandler.getScroll());
        float y = var3 + var12;
        float var14 = 0.0F;

        for (Setting setting : this.moduleCard.getModule().getSettings()) {
            if (setting.isVisible()) {
                float var17 = this.id_6782(context, setting, x, y, width, factor, other, darkMode, y2, var8);
                y += var17 + 6.0F;
                var14 += var17 + 6.0F;
            }
        }

        float var18 = Math.max(0.0F, var14 - height2);
        this.scrollHandler.setMinScroll(-var18);
    }

    private void render(UiDrawContext context, float x6, float y3, float factor, ClientColor other, boolean darkMode) {
        float var7 = this.id_1130 ? this.width : 185.0F;
        ClientColor color2 = darkMode ? ThemeColorSetting.textColor : new ClientColor(24.0F, 24.0F, 27.0F, 255.0F);
        float size = this.id_1130 ? 11.5F : 9.0F;
        context.drawText(MsdfFonts.BOLD.withSize(size), this.moduleCard.getModule().getName(), x6 + (this.id_1130 ? 0.0F : 10.0F), y3 + (24.0F - size) / 2.0F + 0.5F, color2.multiplyAlpha(factor));
        float y = y3 + 7.0F;
        float x = x6 + var7 - (this.id_1130 ? 4.0F : 9.0F) - 10.0F;
        float x2 = x - 10.0F - 3.0F;
        float x3 = this.id_1130 ? x - 10.0F - 4.0F : x2 - 10.0F - 3.0F;
        context.drawRoundedRect(x, y, 10.0F, 10.0F, BorderRadius.all(5.0F), color6.multiplyAlpha(factor));
        context.drawTexture(closeTexture, x + 2.0F, y + 2.0F, 6.0F, 6.0F, ThemeColorSetting.textColor.multiplyAlpha(factor));
        if (!this.id_1130) {
            context.drawRoundedRect(x2, y, 10.0F, 10.0F, BorderRadius.all(5.0F), color7.multiplyAlpha(factor));
            context.drawTexture(minimizeTexture, x2 + 2.0F, y + 2.0F, 6.0F, 6.0F, ThemeColorSetting.textColor.multiplyAlpha(factor));
        }

        context.drawRoundedRect(x3, y, 10.0F, 10.0F, BorderRadius.all(5.0F), color8.multiplyAlpha(factor));
        context.drawTexture(icons8FullScreen48Texture, x3 + 2.0F, y + 2.0F, 6.0F, 6.0F, ThemeColorSetting.textColor.multiplyAlpha(factor));
        float progress = this.animation4.getValue();
        float width = 20.0F;
        float height = 11.0F;
        float x4 = x3 - 6.0F - width;
        float y2 = y3 + (24.0F - height) / 2.0F;
        ClientColor color3 = darkMode ? new ClientColor(28.0F, 28.0F, 32.0F, 255.0F) : new ClientColor(209.0F, 213.0F, 219.0F, 255.0F);
        ClientColor color = color3.interpolate(other, progress).multiplyAlpha(factor);
        context.drawRoundedRect(x4, y2, width, height, BorderRadius.all(5.5F), color);
        float width2 = 7.0F;
        float x5 = x4 + 2.0F + 9.0F * progress;
        ClientColor color4 = darkMode ? (progress > 0.5F ? ThemeColorSetting.textColor : new ClientColor(12.0F, 12.0F, 12.0F, 255.0F)) : ThemeColorSetting.textColor;
        context.drawRoundedRect(x5, y2 + 2.0F, width2, width2, BorderRadius.all(3.5F), color4.multiplyAlpha(factor));
        if (MouseHoverUtil.isHovered(x, y, 10.0, 10.0, context)
            || !this.id_1130 && MouseHoverUtil.isHovered(x2, y, 10.0, 10.0, context)
            || MouseHoverUtil.isHovered(x3, y, 10.0, 10.0, context)
            || MouseHoverUtil.isHovered(x4, y2, width, height, context)) {
            CursorManager.setCursor(CursorType.HAND);
        }
    }

    private float id_8611(UiDrawContext context, ModeSetting modeSetting, float x, float y4, float width, float factor, ClientColor other, boolean darkMode) {
        int optionCount = modeSetting.getOptions().size();
        ClientColor color = darkMode ? ThemeColorSetting.textColor : new ClientColor(24.0F, 24.0F, 27.0F, 255.0F);
        ClientColor color2 = darkMode ? new ClientColor(122.0F, 122.0F, 122.0F, 255.0F) : new ClientColor(161.0F, 161.0F, 170.0F, 255.0F);
        ClientColor color3 = darkMode ? new ClientColor(20.0F, 20.0F, 20.0F, 255.0F) : new ClientColor(244.0F, 244.0F, 245.0F, 255.0F);
        ClientColor color4 = darkMode ? new ClientColor(32.0F, 32.0F, 32.0F, 255.0F) : new ClientColor(235.0F, 235.0F, 238.0F, 255.0F);
        ClientColor color5 = darkMode ? new ClientColor(35.0F, 35.0F, 35.0F, 255.0F) : new ClientColor(228.0F, 228.0F, 231.0F, 255.0F);
        if (optionCount <= 4 && !modeSetting.id_3453()) {
            context.drawText(MsdfFonts.SEMIBOLD.withSize(7.5F), translateOrPrettify(modeSetting.getName()), x, y4, color.multiplyAlpha(factor));
            float x2 = x;
            float var40 = y4 + 10.5F;
            float height = 14.0F;
            float var42 = 3.5F;
            float var43 = x + width;
            float[] values = new float[optionCount];
            float[] values2 = new float[optionCount];
            float[] values3 = new float[optionCount];
            float x22 = x2;
            float var48 = var40;
            float target4 = 20.0F;

            for (int i = 0; i < optionCount; i++) {
                ModeOption options = (ModeOption)modeSetting.getOptions().get(i);
                String text = translateOrPrettify(options.getName());
                float target = MsdfFonts.MEDIUM.withSize(7.0F).getWidth(text) + 12.0F;
                if (x2 + target > var43 && x2 > x) {
                    x2 = x;
                    var40 += height + var42;
                }

                values[i] = x2;
                values2[i] = var40;
                values3[i] = target;
                if (options.isSelected()) {
                    x22 = x2;
                    var48 = var40;
                    target4 = target;
                }

                x2 += target + var42;
            }

            float target = x22 - x;
            float target2 = var48 - y4;
            float target3 = target4;
            Animation animation = this.animationMap6.computeIfAbsent(modeSetting, k -> SettingsPanel.id_1764(target, k));
            Animation animation2 = this.animationMap7.computeIfAbsent(modeSetting, k -> SettingsPanel.createAnimation(target2, k));
            Animation animation3 = this.animationMap8.computeIfAbsent(modeSetting, k -> SettingsPanel.computeAnimation(target3, k));
            animation.animateTo(target);
            animation2.animateTo(target2);
            animation3.animateTo(target3);
            float x3 = x + animation.getValue();
            float y = y4 + animation2.getValue();
            float width2 = animation3.getValue();

            for (int i = 0; i < optionCount; i++) {
                boolean options = ((ModeOption)modeSetting.getOptions().get(i)).isSelected();
                boolean hovered = MouseHoverUtil.isHovered(values[i], values2[i], values3[i], height, context);
                if (hovered) {
                    CursorManager.setCursor(CursorType.HAND);
                }

                ClientColor color6 = hovered ? color4 : color3;
                context.drawRoundedRect(values[i], values2[i], values3[i], height, BorderRadius.all(3.5F), color6.multiplyAlpha(factor));
                if (!darkMode && !options) {
                    context.drawRoundedBorder(values[i], values2[i], values3[i], height, 0.18F, BorderRadius.all(3.5F), color5.multiplyAlpha(factor));
                }
            }

            context.drawRoundedRect(x3, y, width2, height, BorderRadius.all(3.5F), other.multiplyAlpha(factor));

            for (int i = 0; i < optionCount; i++) {
                ModeOption options = (ModeOption)modeSetting.getOptions().get(i);
                String text = translateOrPrettify(options.getName());
                ClientColor color6 = options.isSelected() ? ThemeColorSetting.textColor : color;
                context.drawCenteredText(MsdfFonts.MEDIUM.withSize(7.0F), text, values[i] + values3[i] / 2.0F, values2[i] + 3.5F, color6.multiplyAlpha(factor));
            }

            return var40 - y4 + height;
        } else {
            context.drawText(MsdfFonts.SEMIBOLD.withSize(7.5F), translateOrPrettify(modeSetting.getName()), x, y4, color.multiplyAlpha(factor));
            float y = y4 + 12.0F;
            float height = 15.0F;
            boolean var17 = this.modeSetting == modeSetting;
            boolean hovered = MouseHoverUtil.isHovered(x, y, width, height, context);
            if (hovered) {
                CursorManager.setCursor(CursorType.HAND);
            }

            Animation animation = this.animationMap5.computeIfAbsent(modeSetting, SettingsPanel::createAnimation);
            animation.animateTo(var17 ? 1.0F : 0.0F);
            float animation2 = animation.getValue();
            String text = modeSetting.getSelected() != null ? translateOrPrettify(modeSetting.getSelected().getName()) : "None";
            ClientColor color6 = hovered ? color4 : color3;
            BorderRadius borderRadius = animation2 > 0.05F ? BorderRadius.top(4.0F, 4.0F) : BorderRadius.all(4.0F);
            context.drawRoundedRect(x, y, width, height, borderRadius, color6.multiplyAlpha(factor));
            if (!darkMode) {
                context.drawRoundedBorder(x, y, width, height, 0.18F, borderRadius, color5.multiplyAlpha(factor));
            }

            context.drawText(MsdfFonts.BOLD.withSize(8.0F), text, x + 6.0F, y + 3.5F, color.multiplyAlpha(factor));
            context.drawText(MsdfFonts.REGULAR.withSize(6.5F), var17 ? "▲" : "▼", x + width - 10.0F, y + 4.5F, color2.multiplyAlpha(factor));
            if (animation2 > 0.01F) {
                float y2 = y + height;
                float height3 = modeSetting.getOptions().size() * 15.0F + 4.0F;
                float height2 = height3 * animation2;
                ScissorStack.push(context.getMatrices(), x, y2, width, height2);
                context.drawRoundedRect(x, y2, width, height3, BorderRadius.bottom(4.0F, 4.0F), color3.multiplyAlpha(factor));
                if (!darkMode) {
                    context.drawRoundedBorder(x, y2, width, height3, 0.18F, BorderRadius.bottom(4.0F, 4.0F), color5.multiplyAlpha(factor));
                }

                context.drawRect(x + 4.0F, y2, width - 8.0F, 0.5F, color5.multiplyAlpha(factor));
                float y3 = y2 + 2.0F;

                for (ModeOption modeOption : modeSetting.getOptions()) {
                    if (!modeOption.isHidden()) {
                        boolean hovered2 = MouseHoverUtil.isHovered(x + 2.0F, y3, width - 4.0F, 15.0, context);
                        if (hovered2) {
                            context.drawRoundedRect(x + 2.0F, y3, width - 4.0F, 15.0F, BorderRadius.all(3.0F), color4.multiplyAlpha(factor));
                            CursorManager.setCursor(CursorType.HAND);
                        }

                        boolean modeOption2 = modeOption.isSelected();
                        ClientColor color7 = modeOption2 ? other : color;
                        context.drawText(MsdfFonts.BOLD.withSize(8.0F), translateOrPrettify(modeOption.getName()), x + 6.0F, y3 + 3.5F, color7.multiplyAlpha(factor));
                        if (modeOption2) {
                            context.drawText(MsdfFonts.BOLD.withSize(8.0F), "✓", x + width - 12.0F, y3 + 3.5F, other.multiplyAlpha(factor));
                        }

                        y3 += 15.0F;
                    }
                }

                ScissorStack.pop();
                return 12.0F + height + height2;
            } else {
                return 12.0F + height;
            }
        }
    }

    private static Animation createAnimation(float initialValue, ModeSetting k) {
        return new Animation(180L, initialValue, Easing.QUART_OUT);
    }

    private float id_8614(UiDrawContext context, MultiSelectSetting multiSelectSetting, float x2, float y2, float width2, float factor, ClientColor other, boolean darkMode) {
        ClientColor color = darkMode ? ThemeColorSetting.textColor : new ClientColor(24.0F, 24.0F, 27.0F, 255.0F);
        ClientColor color2 = darkMode ? new ClientColor(20.0F, 20.0F, 20.0F, 255.0F) : new ClientColor(244.0F, 244.0F, 245.0F, 255.0F);
        ClientColor color3 = darkMode ? new ClientColor(32.0F, 32.0F, 32.0F, 255.0F) : new ClientColor(235.0F, 235.0F, 238.0F, 255.0F);
        ClientColor color4 = darkMode ? new ClientColor(35.0F, 35.0F, 35.0F, 255.0F) : new ClientColor(228.0F, 228.0F, 231.0F, 255.0F);
        context.drawText(MsdfFonts.SEMIBOLD.withSize(7.5F), translateOrPrettify(multiSelectSetting.getName()), x2, y2, color.multiplyAlpha(factor));
        float x = x2;
        float y = y2 + 10.5F;
        float height = 13.0F;
        float var16 = 3.5F;
        float var17 = x2 + width2;

        for (MultiSelectOption multiSelectOption : multiSelectSetting.getOptions()) {
            if (!multiSelectOption.isHidden()) {
                String text = translateOrPrettify(multiSelectOption.getName());
                float width = MsdfFonts.SEMIBOLD.withSize(7.0F).getWidth(text) + 10.0F;
                if (x + width > var17 && x > x2) {
                    x = x2;
                    y += height + var16;
                }

                boolean multiSelectOption2 = multiSelectOption.isSelected();
                boolean hovered = MouseHoverUtil.isHovered(x, y, width, height, context);
                if (hovered) {
                    CursorManager.setCursor(CursorType.HAND);
                }

                ClientColor color5 = multiSelectOption2 ? other : (hovered ? color3 : color2);
                context.drawRoundedRect(x, y, width, height, BorderRadius.all(3.5F), color5.multiplyAlpha(factor));
                if (!darkMode && !multiSelectOption2) {
                    context.drawRoundedBorder(x, y, width, height, 0.18F, BorderRadius.all(3.5F), color4.multiplyAlpha(factor));
                }

                ClientColor color6 = multiSelectOption2 ? ThemeColorSetting.textColor : color;
                context.drawCenteredText(MsdfFonts.SEMIBOLD.withSize(7.0F), text, x + width / 2.0F, y + 3.2F, color6.multiplyAlpha(factor));
                x += width + var16;
            }
        }

        return y - y2 + height;
    }

    private static Animation createAnimation(float initialValue, SliderSetting k) {
        return new Animation(120L, initialValue, Easing.QUART_OUT);
    }

    private float id_8616(UiDrawContext context, SliderSetting slider, float x3, float y3, float width5, float factor, ClientColor other, boolean darkMode) {
        float slider2 = slider.getValue();
        float value = (slider2 - slider.getMin()) / (slider.getMax() - slider.getMin());
        ClientColor color = darkMode ? ThemeColorSetting.textColor : new ClientColor(24.0F, 24.0F, 27.0F, 255.0F);
        ClientColor color2 = darkMode ? new ClientColor(20.0F, 20.0F, 20.0F, 255.0F) : new ClientColor(228.0F, 228.0F, 231.0F, 255.0F);
        ClientColor color3 = darkMode ? new ClientColor(35.0F, 35.0F, 35.0F, 255.0F) : new ClientColor(220.0F, 220.0F, 225.0F, 255.0F);
        Animation animation = this.animationMap2.computeIfAbsent(slider, k -> SettingsPanel.createAnimation(value, k));
        if (this.slider == slider) {
            animation.setValue(value);
        } else {
            animation.animateTo(value);
        }

        float animation2 = animation.getValue();
        context.drawText(MsdfFonts.SEMIBOLD.withSize(8.0F), translateOrPrettify(slider.getName()), x3, y3, color.multiplyAlpha(factor));
        String text = String.format(Locale.US, "%.1f%s", slider2, slider.getFormattedSuffix());
        float width = MsdfFonts.BOLD.withSize(7.5F).getWidth(text);
        context.drawText(MsdfFonts.BOLD.withSize(7.5F), text, x3 + width5 - width, y3 + 10.0F, color.multiplyAlpha(factor));
        float x = x3;
        float y = y3 + 11.0F;
        float width2 = width5 - 32.0F;
        context.drawRoundedRect(x, y, width2, 4.0F, BorderRadius.all(2.0F), color2.multiplyAlpha(factor));
        if (!darkMode) {
            context.drawRoundedBorder(x, y, width2, 4.0F, 0.18F, BorderRadius.all(2.0F), color3.multiplyAlpha(factor));
        }

        float width3 = Math.max(0.0F, width2 * animation2);
        if (width3 > 0.0F) {
            context.drawRoundedRect(x, y, width3, 4.0F, BorderRadius.all(2.0F), other.multiplyAlpha(factor));
        }

        float width4 = 8.0F;
        float x2 = x + width2 * animation2 - width4 / 2.0F;
        float y2 = y + 2.0F - width4 / 2.0F;
        context.drawShadow(x2, y2, width4, width4, 4.0F, BorderRadius.all(width4 / 2.0F), ThemeColorSetting.backgroundColor.multiplyAlpha(0.22F * factor));
        context.drawRoundedRect(x2, y2, width4, width4, BorderRadius.all(width4 / 2.0F), ThemeColorSetting.textColor.multiplyAlpha(factor));
        context.drawRoundedBorder(
            x2,
            y2,
            width4,
            width4,
            0.4F,
            BorderRadius.all(width4 / 2.0F),
            (darkMode ? new ClientColor(55.0F, 55.0F, 60.0F, 255.0F) : new ClientColor(200.0F, 200.0F, 205.0F, 255.0F)).multiplyAlpha(factor)
        );
        context.drawRoundedRect(x2 + 2.0F, y2 + 2.0F, width4 - 4.0F, width4 - 4.0F, BorderRadius.all((width4 - 4.0F) / 2.0F), other.multiplyAlpha(factor));
        if (MouseHoverUtil.isHovered(x, y - 5.0F, width2, 14.0, context)) {
            CursorManager.setCursor(CursorType.HAND);
        }

        return 19.0F;
    }

    private static Animation createAnimation(float initialValue, RangeSetting k) {
        return new Animation(120L, initialValue, Easing.QUART_OUT);
    }

    private void render(UiDrawContext context, float x6, float y6, float width7, float height32, float factor2, ClientColor other, boolean darkMode) {
        boolean var9 = ClickGuiScreen.getCurrentScreen() != null;
        ThemeSettings themeSettings = ThemeSettings.getInstance();
        this.animation.setDuration((long)themeSettings.getAnimationSpeedMs());
        this.animation.animate(this.blockListSetting != null && this.open && var9);
        float factor = this.animation.getValue() * factor2;
        if (!(factor < 0.005F)) {
            float width2 = width7;
            float height4 = 118.0F;
            float x = x6;
            float scaledHeight = SCREEN_SIZE.getScaledHeight();
            float y4 = y6 + height32 + 5.0F;
            if (y4 + height4 > scaledHeight - 5.0F) {
                y4 = Math.max(5.0F, y6 - height4 - 5.0F);
            }

            context.pushMatrix();
            float scale = 0.88F + 0.12F * this.animation.getValue();
            WorldRenderUtil.pushScaled(context.getMatrices(), x + width2 / 2.0F, y4 + height4 / 2.0F, scale);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, factor);
            ClientColor color = darkMode ? new ClientColor(9.0F, 9.0F, 9.0F, 255.0F) : ThemeColorSetting.textColor;
            ClientColor color2 = darkMode ? new ClientColor(24.0F, 24.0F, 24.0F, 255.0F) : new ClientColor(228.0F, 228.0F, 231.0F, 255.0F);
            ClientColor black = darkMode ? ThemeColorSetting.textColor : new ClientColor(24.0F, 24.0F, 27.0F, 255.0F);
            context.drawShadow(x - 4.0F, y4 - 4.0F, width2 + 8.0F, height4 + 8.0F, 16.0F, BorderRadius.all(8.0F), ThemeColorSetting.backgroundColor.multiplyAlpha((darkMode ? 0.35F : 0.15F) * factor));
            context.drawRoundedRect(x, y4, width2, height4, BorderRadius.all(8.0F), color.multiplyAlpha(factor));
            if (!darkMode) {
                context.drawRoundedBorder(x, y4, width2, height4, 0.18F, BorderRadius.all(8.0F), color2.multiplyAlpha(factor));
            }

            float x3 = x + 6.0F;
            float y = y4 + 6.0F;
            float width4 = width2 - 12.0F;
            float height = 14.0F;
            ClientColor color3 = darkMode ? new ClientColor(18.0F, 18.0F, 21.0F, 255.0F) : new ClientColor(240.0F, 240.0F, 243.0F, 255.0F);
            context.drawRoundedRect(x3, y, width4, height, BorderRadius.all(3.0F), color3.multiplyAlpha(factor));
            if (this.menuSearchBar.isFocused()) {
                context.drawRoundedBorder(x3, y, width4, height, 0.18F, BorderRadius.all(3.0F), other.multiplyAlpha(factor));
            }

            this.menuSearchBar.setAlpha(factor);
            this.menuSearchBar.setBounds(x3 + 5.0F, y, width4 - 10.0F, height);
            this.menuSearchBar.setBlack(black);
            this.menuSearchBar.render(context);
            context.drawRect(x, y4 + 23.0F, width2, 0.5F, color2.multiplyAlpha(factor));
            float x2 = x + 6.0F;
            float y2 = y4 + 26.0F;
            float width3 = width2 - 12.0F;
            float height2 = height4 - 30.0F;
            ScissorStack.push(context.getMatrices(), x, y2, width2, height2);
            this.scrollHandler2.update();
            String menuSearchBar = this.menuSearchBar.getText().trim().toLowerCase();
            List<Block> blocks = getBlocks().stream().filter(b -> SettingsPanel.id_8605(menuSearchBar, b)).toList();
            float height3 = 14.0F;
            float var33 = 2.0F;
            float var34 = (float)(-this.scrollHandler2.getScroll());
            float y3 = y2 + var34;

            for (Block block : blocks) {
                if (y3 + height3 > y2 && y3 < y2 + height2) {
                    boolean hovered = MouseHoverUtil.isHovered(x2, y3, width3, height3, context);
                    if (hovered) {
                        CursorManager.setCursor(CursorType.HAND);
                        context.drawRoundedRect(
                            x2 - 2.0F,
                            y3,
                            width3 + 4.0F,
                            height3,
                            BorderRadius.all(3.0F),
                            (darkMode ? new ClientColor(255.0F, 255.0F, 255.0F, 10.0F) : new ClientColor(0.0F, 0.0F, 0.0F, 10.0F)).multiplyAlpha(factor)
                        );
                    }

                    try {
                        context.pushMatrix();
                        context.getMatrices().translate(x2, y3 + 1.0F, 0.0F);
                        context.getMatrices().scale(0.65F, 0.65F, 1.0F);
                        context.drawItem(block.asItem().getDefaultStack(), 0, 0);
                        context.popMatrix();
                    } catch (Exception exception) {
                    }

                    String text = block.getName().getString();
                    float var40 = width3 - 40.0F;
                    float width = MsdfFonts.SEMIBOLD.withSize(7.5F).getWidth(text);
                    if (width > var40) {
                        while (text.length() > 3 && MsdfFonts.SEMIBOLD.withSize(7.5F).getWidth(text + "...") > var40) {
                            text = text.substring(0, text.length() - 1);
                        }

                        text = text + "...";
                    }

                    context.drawText(MsdfFonts.SEMIBOLD.withSize(7.5F), text, x2 + 15.0F, y3 + 3.0F, black.multiplyAlpha(factor));
                    boolean var42 = this.blockListSetting != null && this.blockListSetting.contains(block);
                    float width5 = 16.0F;
                    float height5 = 9.0F;
                    float x4 = x2 + width3 - width5;
                    float y5 = y3 + 2.5F;
                    ClientColor color4 = darkMode ? new ClientColor(28.0F, 28.0F, 32.0F, 255.0F) : new ClientColor(209.0F, 213.0F, 219.0F, 255.0F);
                    ClientColor other2 = other;
                    ClientColor color5 = var42 ? other2 : color4;
                    context.drawRoundedRect(x4, y5, width5, height5, BorderRadius.all(height5 / 2.0F), color5.multiplyAlpha(factor));
                    float width6 = height5 - 2.0F;
                    float x5 = var42 ? x4 + width5 - 1.0F - width6 : x4 + 1.0F;
                    context.drawRoundedRect(x5, y5 + 1.0F, width6, width6, BorderRadius.all(width6 / 2.0F), ThemeColorSetting.textColor.multiplyAlpha(factor));
                }

                y3 += height3 + var33;
            }

            float var53 = blocks.size() * (height3 + var33);
            this.scrollHandler2.setMinScroll(-Math.max(0.0F, var53 - height2 + 4.0F));
            ScissorStack.pop();
            context.popMatrix();
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        }
    }

    public ModuleCard getModuleCard() {
        return this.moduleCard;
    }

    private static Animation computeAnimation(float initialValue, RangeSetting k) {
        return new Animation(120L, initialValue, Easing.QUART_OUT);
    }

    @Override
    public boolean onCharTyped(char character, int modifiers) {
        if (this.menuSearchBar.isFocused()) {
            this.menuSearchBar.onCharTyped(character, modifiers);
            UiSounds.uiSoundInstance5.play(0.7F);
            return true;
        } else if (this.textSetting != null && character >= ' ' && character != 127) {
            String text = this.textSetting.getText() != null ? this.textSetting.getText() : "";
            this.textSetting.setText(text + character);
            return true;
        } else {
            return super.onCharTyped(character, modifiers);
        }
    }

    private float id_6923(UiDrawContext context, BlockListSetting blockListSetting, float x2, float y2, float width3, float factor, ClientColor other, boolean darkMode) {
        float height2 = 16.0F;
        boolean var10 = this.blockListSetting == blockListSetting;
        ClientColor color = darkMode ? ThemeColorSetting.textColor : new ClientColor(24.0F, 24.0F, 27.0F, 255.0F);
        context.drawText(MsdfFonts.SEMIBOLD.withSize(8.0F), translateOrPrettify(blockListSetting.getName()), x2, y2 + 3.5F, color.multiplyAlpha(factor));
        int blockCount = blockListSetting.getBlocks().size();
        String text = blockCount > 0 ? "Blocks (" + blockCount + ")" : "Select";
        float width = MsdfFonts.SEMIBOLD.withSize(6.5F).getWidth(text);
        float width2 = width + 12.0F;
        float height = 12.0F;
        float x = x2 + width3 - width2;
        float y = y2 + 2.0F;
        boolean var19 = MouseHoverUtil.isHovered(x, y, width2, height, context) || MouseHoverUtil.isHovered(x2, y2, width3, height2, context);
        if (var19) {
            CursorManager.setCursor(CursorType.HAND);
        }

        ClientColor color2 = var10 ? other : (darkMode ? new ClientColor(24.0F, 24.0F, 28.0F, 255.0F) : new ClientColor(230.0F, 230.0F, 235.0F, 255.0F));
        context.drawRoundedRect(x, y, width2, height, BorderRadius.all(3.0F), color2.multiplyAlpha(factor));
        ClientColor color3 = var10 ? ThemeColorSetting.textColor : (darkMode ? new ClientColor(180.0F, 180.0F, 190.0F, 255.0F) : new ClientColor(60.0F, 60.0F, 70.0F, 255.0F));
        context.drawCenteredText(MsdfFonts.SEMIBOLD.withSize(6.5F), text, x + width2 / 2.0F, y + 2.5F, color3.multiplyAlpha(factor));
        return height2;
    }

    private float id_8617(UiDrawContext context, TextSetting textSetting, float x, float y2, float width, float factor, ClientColor other, boolean darkMode) {
        ClientColor color = darkMode ? ThemeColorSetting.textColor : new ClientColor(24.0F, 24.0F, 27.0F, 255.0F);
        ClientColor color2 = darkMode ? new ClientColor(122.0F, 122.0F, 122.0F, 255.0F) : new ClientColor(161.0F, 161.0F, 170.0F, 255.0F);
        ClientColor color3 = darkMode ? new ClientColor(20.0F, 20.0F, 20.0F, 255.0F) : new ClientColor(244.0F, 244.0F, 245.0F, 255.0F);
        ClientColor color4 = darkMode ? new ClientColor(35.0F, 35.0F, 35.0F, 255.0F) : new ClientColor(228.0F, 228.0F, 231.0F, 255.0F);
        context.drawText(MsdfFonts.SEMIBOLD.withSize(8.0F), translateOrPrettify(textSetting.getName()), x, y2, color.multiplyAlpha(factor));
        float y = y2 + 12.0F;
        float height = 15.0F;
        boolean var15 = this.textSetting == textSetting;
        context.drawRoundedRect(x, y, width, height, BorderRadius.all(4.0F), color3.multiplyAlpha(factor));
        if (var15) {
            context.drawRoundedBorder(x, y, width, height, 0.2F, BorderRadius.all(4.0F), other.multiplyAlpha(factor));
        } else if (!darkMode) {
            context.drawRoundedBorder(x, y, width, height, 0.18F, BorderRadius.all(4.0F), color4.multiplyAlpha(factor));
        }

        String text2 = textSetting.getText() != null ? textSetting.getText() : "";
        if (text2.isEmpty() && !var15) {
            context.drawText(MsdfFonts.REGULAR.withSize(8.0F), "Enter text here...", x + 6.0F, y + 3.5F, color2.multiplyAlpha(factor));
        } else {
            String text = text2;
            if (var15 && System.currentTimeMillis() / 400L % 2L == 0L) {
                text = text + "|";
            }

            context.drawText(MsdfFonts.REGULAR.withSize(8.0F), text, x + 6.0F, y + 3.5F, color.multiplyAlpha(factor));
        }

        if (MouseHoverUtil.isHovered(x, y, width, height, context)) {
            CursorManager.setCursor(CursorType.TEXT);
        }

        return 12.0F + height;
    }

    @Override
    public float getX() {
        return this.x;
    }

    private float id_0385(UiDrawContext context, KeyBindSetting keyBindSetting, float x2, float y2, float width2, float factor, ClientColor other, boolean darkMode) {
        float height2 = 14.0F;
        boolean var10 = this.keyBindSetting == keyBindSetting;
        ClientColor color = darkMode ? ThemeColorSetting.textColor : new ClientColor(24.0F, 24.0F, 27.0F, 255.0F);
        context.drawText(MsdfFonts.SEMIBOLD.withSize(8.0F), translateOrPrettify(keyBindSetting.getName()), x2, y2 + 2.5F, color.multiplyAlpha(factor));
        String text = var10 ? "..." : (keyBindSetting.getKey() > 0 && keyBindSetting.getKey() != -1 ? KeyUtil.computeKey(keyBindSetting.getKey()) : "n/a");
        if (text.equalsIgnoreCase("key.none") || text.equalsIgnoreCase("none")) {
            text = "n/a";
        }

        float width = MsdfFonts.BOLD.withSize(7.5F).getWidth(text) + 12.0F;
        float height = 12.0F;
        float x = x2 + width2 - width;
        float y = y2 + 1.0F;
        ClientColor color2 = var10 ? new ClientColor(245.0F, 158.0F, 11.0F, 255.0F) : (keyBindSetting.getKey() == 0 ? other : other);
        context.drawRoundedRect(x, y, width, height, BorderRadius.all(3.0F), color2.multiplyAlpha(factor));
        context.drawCenteredText(MsdfFonts.BOLD.withSize(7.5F), text, x + width / 2.0F, y + 2.5F, ThemeColorSetting.textColor.multiplyAlpha(factor));
        if (MouseHoverUtil.isHovered(x, y, width, height, context) || MouseHoverUtil.isHovered(x2, y2, width2, height2, context)) {
            CursorManager.setCursor(CursorType.HAND);
        }

        return height2;
    }

    private static boolean id_1465(String menuSearchBar, Block b) {
        return menuSearchBar.isEmpty()
            || b.getName().getString().toLowerCase().contains(menuSearchBar)
            || Registries.BLOCK.getId(b).getPath().toLowerCase().contains(menuSearchBar);
    }

    private static Animation computeAnimation(float initialValue, ModeSetting k) {
        return new Animation(180L, initialValue, Easing.QUART_OUT);
    }

    private float id_6782(UiDrawContext context, Setting setting, float x, float y, float width, float factor, ClientColor other, boolean darkMode, float y2, float var10) {
        float settingHeight = this.getSettingHeight(setting);
        if (y + settingHeight < y2 || y > var10) {
            return settingHeight;
        } else if (setting instanceof TextSetting textSetting) {
            return this.id_8617(context, textSetting, x, y, width, factor, other, darkMode);
        } else if (setting instanceof ModeSetting modeSetting) {
            return this.id_8611(context, modeSetting, x, y, width, factor, other, darkMode);
        } else if (setting instanceof MultiSelectSetting multiSelectSetting) {
            return this.id_8614(context, multiSelectSetting, x, y, width, factor, other, darkMode);
        } else if (setting instanceof SliderSetting slider) {
            return this.id_8616(context, slider, x, y, width, factor, other, darkMode);
        } else if (setting instanceof RangeSetting rangeSetting) {
            return this.Cls_213(context, rangeSetting, x, y, width, factor, other, darkMode);
        } else if (setting instanceof ColorSetting colorSetting) {
            return this.id_8604(context, colorSetting, x, y, width, factor, other, darkMode);
        } else if (setting instanceof KeyBindSetting keyBindSetting) {
            return this.id_0385(context, keyBindSetting, x, y, width, factor, other, darkMode);
        } else if (setting instanceof BooleanSetting booleanSetting) {
            return this.computeHeight(context, booleanSetting, x, y, width, factor, other, darkMode);
        } else if (setting instanceof ButtonSetting buttonSetting) {
            return this.computeHeight(context, buttonSetting, x, y, width, factor, other, darkMode);
        } else if (setting instanceof BlockListSetting blockListSetting) {
            return this.id_6923(context, blockListSetting, x, y, width, factor, other, darkMode);
        } else {
            ClientColor color = darkMode ? ThemeColorSetting.textColor : new ClientColor(24.0F, 24.0F, 27.0F, 255.0F);
            context.drawText(MsdfFonts.SEMIBOLD.withSize(8.0F), translateOrPrettify(setting.getName()), x, y + 2.0F, color.multiplyAlpha(factor));
            return 16.0F;
        }
    }

    private static Animation createAnimation(ModeSetting modeSetting) {
        return new Animation(200L, 0.0F, Easing.QUART_OUT);
    }

    @Override
    public void setX(float x) {
        this.x = x;
    }

    public boolean isDragging() {
        return this.dragging;
    }

    private static Animation id_1764(float initialValue, ModeSetting k) {
        return new Animation(180L, initialValue, Easing.QUART_OUT);
    }

    public void id_7618(boolean var1) {
        this.id_1130 = var1;
    }

    private static List<Block> getBlocks() {
        if (list == null) {
            list = new ArrayList();

            for (Block block : Registries.BLOCK) {
                if (block != null && block != Blocks.AIR) {
                    list.add(block);
                }
            }
        }

        return list;
    }

    @Override
    public void setY(float y) {
        this.y = y;
    }

    @Override
    public float getY() {
        return this.y;
    }

    @Override
    public float getWidth() {
        return this.width;
    }

    @Override
    public float getHeight() {
        return this.height;
    }

    @Override
    public void onMouseScrolled(double mouseX, double mouseY, double horizontal, double vertical) {
        float width2 = this.id_1130 ? this.width : 185.0F;
        float scaledHeight = SCREEN_SIZE.getScaledHeight();
        float contentHeight = this.getContentHeight();
        float var12 = Math.max(40.0F, scaledHeight - this.y - 24.0F - 12.0F);
        float from = Math.min(Math.min(226.0F, var12), contentHeight);
        float var14 = 24.0F + (this.id_1130 ? Math.max(0.0F, this.height - 24.0F) : from);
        if (this.blockListSetting != null && this.animation.getValue() > 0.05F) {
            float width = width2;
            float height = 118.0F;
            float x = this.x;
            float y = this.y + var14 + 5.0F;
            if (y + height > scaledHeight - 5.0F) {
                y = Math.max(5.0F, this.y - height - 5.0F);
            }

            if (MouseHoverUtil.isHovered(x, y, width, height, mouseX, mouseY)) {
                this.scrollHandler2.scrollBy(vertical);
                return;
            }
        }

        float height;
        if (this.id_1130) {
            height = Math.max(0.0F, this.height - 24.0F);
        } else {
            height = MathUtil.lerp(from, 0.0, this.animation3.getValue());
        }

        if (MouseHoverUtil.isHovered(this.x, this.y + 24.0F, width2, height, mouseX, mouseY)) {
            this.scrollHandler.scrollBy(vertical);
        }
    }

    @Override
    public void onKeyPressed(int keyCode, int scanCode, int modifiers) {
        if (this.keyBindSetting != null) {
            if (keyCode != 256 && keyCode != 259) {
                this.keyBindSetting.updateKey(keyCode);
            } else {
                this.keyBindSetting.updateKey(0);
            }

            this.keyBindSetting = null;
        } else if (this.menuSearchBar.isFocused()) {
            if (keyCode == 256) {
                this.menuSearchBar.setFocused(false);
            } else {
                this.menuSearchBar.onKeyPressed(keyCode, scanCode, modifiers);
                UiSounds.uiSoundInstance5.play(0.7F);
            }
        } else {
            if (this.textSetting != null) {
                if (keyCode == 256 || keyCode == 257) {
                    this.textSetting = null;
                } else if (keyCode == 259) {
                    String text = this.textSetting.getText() != null ? this.textSetting.getText() : "";
                    if (!text.isEmpty()) {
                        this.textSetting.setText(text.substring(0, text.length() - 1));
                    }
                }
            }

            super.onKeyPressed(keyCode, scanCode, modifiers);
        }
    }

    @Override
    public void onMouseReleased(double mouseX, double mouseY, MouseButton button) {
        this.dragging = false;
        this.slider = null;
        this.rangeSetting = null;
        this.id_8593 = -1;
        super.onMouseReleased(mouseX, mouseY, button);
    }

    public boolean isOpen() {
        return this.open;
    }

    public Animation getAnimation2() {
        return this.animation2;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }

    public boolean Cls_697() {
        return this.id_1130;
    }

    private float getSettingHeight(Setting setting) {
        if (setting instanceof TextSetting) {
            return 27.0F;
        } else if (setting instanceof SliderSetting) {
            return 19.0F;
        } else if (setting instanceof RangeSetting) {
            return 19.0F;
        } else if (setting instanceof BooleanSetting) {
            return 16.0F;
        } else if (setting instanceof KeyBindSetting) {
            return 14.0F;
        } else if (setting instanceof ButtonSetting) {
            return 16.0F;
        } else if (setting instanceof BlockListSetting) {
            return 16.0F;
        } else if (setting instanceof ColorSetting colorSetting) {
            Animation animationMap9 = (Animation)this.animationMap9.get(colorSetting);
            float var18 = animationMap9 != null ? animationMap9.getValue() : (this.colorSetting == colorSetting ? 1.0F : 0.0F);
            float var21 = colorSetting.isAlphaAllowed() ? 85.0F : 72.0F;
            return 16.0F + (var21 - 16.0F) * var18;
        } else if (setting instanceof ModeSetting modeSetting) {
            int optionCount = modeSetting.getOptions().size();
            if (optionCount <= 4 && !modeSetting.id_3453()) {
                float var17 = 0.0F;
                float var20 = 10.5F;
                float var22 = 14.0F;
                float var23 = 3.5F;
                float var24 = 167.0F;

                for (int i = 0; i < optionCount; i++) {
                    ModeOption options = (ModeOption)modeSetting.getOptions().get(i);
                    float var11 = MsdfFonts.MEDIUM.withSize(7.0F).getWidth(translateOrPrettify(options.getName())) + 12.0F;
                    if (var17 + var11 > var24 && var17 > 0.0F) {
                        var17 = 0.0F;
                        var20 += var22 + var23;
                    }

                    var17 += var11 + var23;
                }

                return var20 + var22;
            } else {
                Animation animationMap5 = (Animation)this.animationMap5.get(modeSetting);
                float var19 = animationMap5 != null ? animationMap5.getValue() : (this.modeSetting == modeSetting ? 1.0F : 0.0F);
                return 27.0F + (optionCount * 15.0F + 4.0F) * var19;
            }
        } else if (setting instanceof MultiSelectSetting multiSelectSetting) {
            float var3 = 0.0F;
            float var4 = 10.5F;
            float var5 = 13.0F;
            float var6 = 3.5F;
            float var7 = 167.0F;

            for (MultiSelectOption multiSelectOption : multiSelectSetting.getOptions()) {
                if (!multiSelectOption.isHidden()) {
                    float var10 = MsdfFonts.SEMIBOLD.withSize(7.0F).getWidth(translateOrPrettify(multiSelectOption.getName())) + 10.0F;
                    if (var3 + var10 > var7 && var3 > 0.0F) {
                        var3 = 0.0F;
                        var4 += var5 + var6;
                    }

                    var3 += var10 + var6;
                }
            }

            return var4 + var5;
        } else {
            return 16.0F;
        }
    }

    private void id_8603(double mouseX, double mouseY, MouseButton button) {
        float var6 = this.id_1130 ? this.width : 185.0F;
        float var7 = (float)(-this.scrollHandler.getScroll());
        float y4 = this.y + 24.0F + 6.0F + var7;
        float x = this.x + (this.id_1130 ? 0.0F : 9.0F);
        float width = var6 - (this.id_1130 ? 4.0F : 18.0F);
        float y3 = y4;

        for (Setting setting : this.moduleCard.getModule().getSettings()) {
            if (setting.isVisible()) {
                float settingHeight = this.getSettingHeight(setting);
                if (setting instanceof TextSetting textSetting && button == MouseButton.LEFT) {
                    if (MouseHoverUtil.isHovered(x, y3 + 12.0F, width, 15.0, mouseX, mouseY)) {
                        this.textSetting = this.textSetting == textSetting ? null : textSetting;
                        return;
                    }
                } else if (setting instanceof ModeSetting modeSetting && button == MouseButton.LEFT) {
                    int optionCount = modeSetting.getOptions().size();
                    if (optionCount <= 4 && !modeSetting.id_3453()) {
                        float x2 = x;
                        float y = y3 + 10.5F;
                        float height = 14.0F;
                        float var59 = 3.5F;
                        float var64 = x + width;

                        for (int i = 0; i < optionCount; i++) {
                            ModeOption options = (ModeOption)modeSetting.getOptions().get(i);
                            String text = translateOrPrettify(options.getName());
                            float width2 = MsdfFonts.MEDIUM.withSize(7.0F).getWidth(text) + 12.0F;
                            if (x2 + width2 > var64 && x2 > x) {
                                x2 = x;
                                y += height + var59;
                            }

                            if (MouseHoverUtil.isHovered(x2, y, width2, height, mouseX, mouseY)) {
                                options.select();
                                return;
                            }

                            x2 += width2 + var59;
                        }
                    } else {
                        float y = y3 + 12.0F;
                        if (this.modeSetting != modeSetting) {
                            if (MouseHoverUtil.isHovered(x, y, width, 15.0, mouseX, mouseY)) {
                                this.modeSetting = modeSetting;
                                return;
                            }
                        } else {
                            float var48 = y + 15.0F;
                            float y2 = var48 + 2.0F;

                            for (ModeOption modeOption : modeSetting.getOptions()) {
                                if (!modeOption.isHidden()) {
                                    if (MouseHoverUtil.isHovered(x + 2.0F, y2, width - 4.0F, 15.0, mouseX, mouseY)) {
                                        modeOption.select();
                                        this.modeSetting = null;
                                        return;
                                    }

                                    y2 += 15.0F;
                                }
                            }

                            if (MouseHoverUtil.isHovered(x, y, width, 15.0, mouseX, mouseY)) {
                                this.modeSetting = null;
                                return;
                            }
                        }
                    }
                } else if (setting instanceof MultiSelectSetting multiSelectSetting && button == MouseButton.LEFT) {
                    float x2 = x;
                    float y = y3 + 10.5F;
                    float height = 13.0F;
                    float var52 = 3.5F;
                    float var57 = x + width;

                    for (MultiSelectOption multiSelectOption : multiSelectSetting.getOptions()) {
                        if (!multiSelectOption.isHidden()) {
                            String text = translateOrPrettify(multiSelectOption.getName());
                            float width2 = MsdfFonts.SEMIBOLD.withSize(7.0F).getWidth(text) + 10.0F;
                            if (x2 + width2 > var57 && x2 > x) {
                                x2 = x;
                                y += height + var52;
                            }

                            if (MouseHoverUtil.isHovered(x2, y, width2, height, mouseX, mouseY)) {
                                multiSelectOption.getMultiSelectOption();
                                return;
                            }

                            x2 += width2 + var52;
                        }
                    }
                } else if (setting instanceof SliderSetting slider && button == MouseButton.LEFT) {
                    float x2 = x;
                    float var41 = y3 + 11.0F;
                    float width2 = width - 32.0F;
                    if (MouseHoverUtil.isHovered(x2, var41 - 5.0, width2, 14.0, mouseX, mouseY)) {
                        float value2 = MathHelper.clamp((float)((mouseX - x2) / width2), 0.0F, 1.0F);
                        float value = slider.getMin() + value2 * (slider.getMax() - slider.getMin());
                        float step = slider.getStep();
                        if (step > 0.0F) {
                            value = slider.getMin() + Math.round((value - slider.getMin()) / step) * step;
                        }

                        slider.setValue(value);
                        Animation animationMap2 = (Animation)this.animationMap2.get(slider);
                        if (animationMap2 != null) {
                            animationMap2.setValue(value2);
                        }

                        this.slider = slider;
                        UiSounds.uiSoundInstance4.play(0.35F);
                        return;
                    }
                } else if (setting instanceof RangeSetting rangeSetting && button == MouseButton.LEFT) {
                    float x2 = x;
                    float var40 = y3 + 11.0F;
                    float width2 = width - 38.0F;
                    if (MouseHoverUtil.isHovered(x2, var40 - 5.0, width2, 14.0, mouseX, mouseY)) {
                        float var50 = MathHelper.clamp((float)((mouseX - x2) / width2), 0.0F, 1.0F);
                        float var55 = (rangeSetting.getLower() - rangeSetting.getMinValue()) / (rangeSetting.getMaxValue() - rangeSetting.getMinValue());
                        float var60 = (rangeSetting.getUpper() - rangeSetting.getMinValue()) / (rangeSetting.getMaxValue() - rangeSetting.getMinValue());
                        if (Math.abs(var50 - var55) <= Math.abs(var50 - var60)) {
                            this.rangeSetting = rangeSetting;
                            this.id_8590 = 1;
                            float var31 = rangeSetting.getMinValue() + var50 * (rangeSetting.getMaxValue() - rangeSetting.getMinValue());
                            rangeSetting.id_5504(Math.min(var31, rangeSetting.getUpper()));
                        } else {
                            this.rangeSetting = rangeSetting;
                            this.id_8590 = 2;
                            float var65 = rangeSetting.getMinValue() + var50 * (rangeSetting.getMaxValue() - rangeSetting.getMinValue());
                            rangeSetting.id_7622(Math.max(var65, rangeSetting.getLower()));
                        }

                        UiSounds.uiSoundInstance4.play(0.35F);
                        return;
                    }
                } else if (setting instanceof ColorSetting colorSetting && button == MouseButton.LEFT) {
                    if (MouseHoverUtil.isHovered(x, y3, width, 15.0, mouseX, mouseY)) {
                        if (this.colorSetting == colorSetting) {
                            this.colorSetting = null;
                        } else {
                            this.colorSetting = colorSetting;
                            ClientColor color = colorSetting.getColor();
                            Color.RGBtoHSB((int)color.getRed(), (int)color.getGreen(), (int)color.getBlue(), this.id_8592);
                        }

                        return;
                    }

                    if (this.colorSetting == colorSetting) {
                        float y = y3 + 16.0F;
                        float height = 42.0F;
                        float var27 = 9.0F;
                        float var28 = y + height + 5.0F;
                        float var29 = 9.0F;
                        float var30 = var28 + var27 + 4.0F;
                        if (MouseHoverUtil.isHovered(x, y, width, height, mouseX, mouseY)) {
                            this.id_8593 = 0;
                            this.updateDrag(mouseX, mouseY);
                            return;
                        }

                        if (MouseHoverUtil.isHovered(x, var28 - 2.0F, width, var27 + 4.0F, mouseX, mouseY)) {
                            this.id_8593 = 1;
                            this.updateDrag(mouseX, mouseY);
                            return;
                        }

                        if (colorSetting.isAlphaAllowed() && MouseHoverUtil.isHovered(x, var30 - 2.0F, width, var29 + 4.0F, mouseX, mouseY)) {
                            this.id_8593 = 2;
                            this.updateDrag(mouseX, mouseY);
                            return;
                        }
                    }
                } else if (setting instanceof KeyBindSetting keyBindSetting && button == MouseButton.LEFT) {
                    if (MouseHoverUtil.isHovered(x, y3, width, 14.0, mouseX, mouseY)) {
                        this.keyBindSetting = this.keyBindSetting == keyBindSetting ? null : keyBindSetting;
                        return;
                    }
                } else if (setting instanceof BooleanSetting booleanSetting && button == MouseButton.LEFT) {
                    if (MouseHoverUtil.isHovered(x, y3, width, 16.0, mouseX, mouseY)) {
                        booleanSetting.toggle();
                        if (booleanSetting.isEnabled()) {
                            UiSounds.uiSoundInstance8.play(0.8F);
                        } else {
                            UiSounds.uiSoundInstance7.play(0.8F);
                        }

                        return;
                    }
                } else if (setting instanceof ButtonSetting buttonSetting && button == MouseButton.LEFT) {
                    if (MouseHoverUtil.isHovered(x, y3, width, 16.0, mouseX, mouseY)) {
                        UiSounds.uiSoundInstance3.play(0.8F);
                        if (buttonSetting.getAction() != null) {
                            buttonSetting.getAction().run();
                        }

                        return;
                    }
                } else if (setting instanceof BlockListSetting blockListSetting && button == MouseButton.LEFT && MouseHoverUtil.isHovered(x, y3, width, 16.0, mouseX, mouseY)) {
                    this.blockListSetting = this.blockListSetting == blockListSetting ? null : blockListSetting;
                    if (this.blockListSetting != null) {
                        UiSounds.uiSoundInstance9.play(0.8F);
                    } else {
                        UiSounds.uiSoundInstance10.play(0.8F);
                    }

                    return;
                }

                y3 += settingHeight + 6.0F;
            }
        }
    }

    public void close() {
        this.open = false;
    }
}
