package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.time.Duration;
import java.util.Locale;
import net.minecraft.util.Arm;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.RenderTickCounter;
import us.movy.moondlc.mixin.client.accessor.IDrawContextAccessor;

public class HudTextRenderer implements ClientHolder {
    private static final HudTextRenderer INSTANCE = null;
    private float id_1864 = 20.0F;
    private float id_0418 = 0.0F;
    private float id_1865 = 0.0F;
    private float id_1866 = 20.0F;
    private float id_1867 = 300.0F;
    private float id_1868 = 0.0F;
    private float id_1472;
    private boolean id_1869;

    private void render(DrawContext context, int i, float x3, float y4) {
        if (mc.options.hotbarKeys != null && mc.options.hotbarKeys.length > i) {
            KeyBinding hotbarKey = mc.options.hotbarKeys[i];
            String text = this.id_1871(hotbarKey);
            if (text != null && !text.isEmpty() && !text.equalsIgnoreCase("NONE")) {
                MatrixStack matrices = context.getMatrices();
                matrices.push();
                float size = 4.5F;

                while (Fonts.SF_REGULAR.getWidth(text, size) > 16.0F && text.length() > 1) {
                    text = text.substring(0, text.length() - 1);
                }

                float x = x3 + 2.0F;
                float y = y4 + 2.0F;
                matrices.translate(x, y, 250.0F);
                Fonts.SF_REGULAR.draw(matrices, text, 0.0F, 0.0F, size, ThemeColorUtil.getColor(), 0.0F);
                matrices.pop();
            }
        }
    }

    private void render(DrawContext context, int x2, int y, int width2, int height, int radius, float var7, float maxAir) {
        float var9 = Math.min(var7 / maxAir, 1.0F);
        int width = (int)(width2 * var9);
        MatrixStack matrices = context.getMatrices();
        HUDModule hudModule = HUDModule.getInstance();
        this.drawRoundedRect(matrices, x2, y, width2, height, radius, 179);
        if (width > 0) {
            Color color = new Color(30, 122, 153, 255);
            Color color2 = new Color(51, 204, 255, 255);
            float x = x2 + width2 - width;
            if (hudModule.barsGlow.getValue()) {
                RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x, y, width, height, radius, new Color(color2.getRed(), color2.getGreen(), color2.getBlue(), 51));
            }

            RenderHelpers.gradientOutlineRenderer.addQuad(matrices, x + 1.0F, y + 1, width - 2, height - 2, radius - 0.5F, color2, color, color, color2);
        }

        if (hudModule.barsText.getValue()) {
            String text = String.format(Locale.US, "%.0f", var7);
            float size = 5.0F;
            float y2 = y + (height - size) / 2.0F - 1.0F;
            Fonts.PRODUCT_SANS_BOLD.render(matrices, text, x2 + width2 / 2.0F, y2, size, ThemeColorUtil.getSecondaryColor(), 0.0F);
        }
    }

    private void Cls_133(DrawContext context, int x, int y, int width2, int height, int radius, float value, int experienceLevel) {
        float value2 = MathHelper.clamp(value, 0.0F, 1.0F);
        int width = (int)(width2 * value2);
        MatrixStack matrices = context.getMatrices();
        HUDModule hudModule = HUDModule.getInstance();
        this.drawRoundedRect(matrices, x, y, width2, height, radius, 179);
        if (width > 0) {
            Color color = new Color(0, 153, 0, 255);
            Color color2 = new Color(85, 255, 85, 255);
            if (hudModule.barsGlow.getValue()) {
                RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x, y, width, height, radius, new Color(color2.getRed(), color2.getGreen(), color2.getBlue(), 51));
            }

            if (width > 2) {
                RenderHelpers.gradientOutlineRenderer.addQuad(matrices, x + 1, y + 1, width - 2, height - 2, Math.max(0.0F, radius - 0.5F), color, color2, color2, color);
            } else {
                RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x, y, width, height, Math.min(radius, width / 2.0F), color2);
            }
        }
    }

    private String id_1871(KeyBinding hotbarKey) {
        String boundKeyTranslationKey = hotbarKey.getBoundKeyTranslationKey();
        if (boundKeyTranslationKey != null && !boundKeyTranslationKey.isEmpty()) {
            String boundKeyTranslationKey2 = boundKeyTranslationKey.toLowerCase(Locale.ROOT);
            if (boundKeyTranslationKey2.startsWith("key.keyboard.")) {
                boundKeyTranslationKey2 = boundKeyTranslationKey2.substring("key.keyboard.".length());
            } else if (boundKeyTranslationKey2.startsWith("key.mouse.")) {
                boundKeyTranslationKey2 = boundKeyTranslationKey2.substring("key.mouse.".length());
            } else if (boundKeyTranslationKey2.startsWith("key.hotbar.")) {
                boundKeyTranslationKey2 = boundKeyTranslationKey2.substring("key.hotbar.".length());
            }
            return switch (boundKeyTranslationKey2) {
                case "page.up" -> "PGUP";
                case "page.down" -> "PGDN";
                case "home" -> "HOME";
                case "end" -> "END";
                case "pause" -> "PAUSE";
                case "insert" -> "INS";
                case "delete" -> "DEL";
                case "print.screen" -> "PRTSC";
                case "scroll.lock" -> "SCRLK";
                case "caps.lock" -> "CAPS";
                case "left.shift" -> "LSH";
                case "right.shift" -> "RSH";
                case "left.control" -> "LCTL";
                case "right.control" -> "RCTL";
                case "left.alt" -> "LALT";
                case "right.alt" -> "RALT";
                case "space" -> "SPC";
                case "escape" -> "ESC";
                case "enter" -> "ENT";
                case "backspace" -> "BKSP";
                case "tab" -> "TAB";
                case "apostrophe" -> "'";
                case "semicolon" -> ";";
                case "comma" -> ",";
                case "period" -> ".";
                case "slash" -> "/";
                case "backslash" -> "\\";
                case "left.bracket" -> "[";
                case "right.bracket" -> "]";
                case "grave.accent" -> "`";
                case "minus" -> "-";
                case "equal" -> "=";
                default -> {
                    if (boundKeyTranslationKey2.startsWith("keypad.")) {
                        String text = boundKeyTranslationKey2.substring("keypad.".length()).toUpperCase(Locale.ROOT).replace(".", "");
                        yield "KP" + text;
                    } else {
                        yield boundKeyTranslationKey2.toUpperCase(Locale.ROOT).replace(".", "");
                    }
                }
            };
        } else {
            String text = hotbarKey.getBoundKeyLocalizedText().getString();
            return text == null ? "" : this.id_1881(text).toUpperCase(Locale.ROOT).replace(" ", "");
        }
    }

    private boolean shouldRender() {
        return HUDModule.getInstance().id_1662() && mc.player != null && !mc.options.hudHidden;
    }

    private void drawStack(DrawContext context, ItemStack item, float x3, float y2, float var5) {
        if (!item.isEmpty()) {
            MatrixStack matrices = context.getMatrices();
            matrices.push();
            matrices.translate(x3 + (var5 - 16.0F) / 2.0F, y2 + (var5 - 16.0F) / 2.0F, 0.0F);
            context.drawItem(item, 0, 0);
            ((IDrawContextAccessor)context).callDrawItemBar(item, 0, 0);
            ((IDrawContextAccessor)context).callDrawCooldownProgress(item, 0, 0);
            context.drawStackOverlay(mc.textRenderer, item, 0, 0);
            matrices.pop();
        }
    }

    private void drawRoundedRect(MatrixStack matrices, float x, float y, float width, float height, float radius, int value) {
        int value2 = MathHelper.clamp(value, 0, 255);
        if (HUDModule.isLiquidGlassEnabled()) {
            Color color = new Color(12, 12, 18, value2);
            RenderHelpers.blurRectRenderer.addQuad(matrices, x, y, width, height, radius, color);
            RenderHelpers.liquidGlassRenderer.addQuad(matrices, x, y, width, height, radius, color);
        } else if (HUDModule.isClassicStyle()) {
            RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x, y, width, height, radius, new Color(9, 10, 13, 255));
        } else {
            RenderHelpers.blurRectRenderer.addQuad(matrices, x, y, width, height, radius, new Color(12, 12, 18, value2));
        }

        Color themeColor = HUDModule.isClassicStyle() ? new Color(45, 47, 54, 255) : new Color(60, 60, 60, 140);
        RenderHelpers.outlineRenderer.drawRoundedBorder(matrices, x, y, width, height, radius, 0.55F, themeColor);
    }

    private void render(MatrixStack matrices, String text, float centerX, float var4, float var5, float size, int value, boolean var8) {
        if (text != null && !text.isEmpty()) {
            BasicFont basicFont = var8 ? Fonts.PRODUCT_SANS_BOLD : Fonts.PRODUCT_SANS_MEDIUM;
            int value2 = MathHelper.clamp(value, 0, 255);
            float var11 = value2 / 255.0F;
            float var12 = (float)((Math.sin(System.currentTimeMillis() / 260.0) + 1.0) * 0.5);
            float y = var4 + (1.0F - var11) * 5.0F - var12 * 0.65F;
            float width = basicFont.getWidth(text, size);
            float w2 = Math.min(var5, width);
            float x = centerX - w2 / 2.0F;
            Color color = new Color(0, 0, 0, Math.max(1, (int)(value2 * 0.66F)));
            Color secondaryColor = ThemeColorUtil.getSecondaryColor(Math.max(1, (int)(value2 * 0.96F)));
            Color themeColor = ThemeColorUtil.getThemeColor(Math.max(1, (int)(value2 * (0.7F + var12 * 0.22F))));
            Color color2 = ThemeColorUtil.getSecondaryAccentColor(Math.max(1, (int)(value2 * (0.66F + var12 * 0.2F))));
            if (width <= var5) {
                float x2 = centerX - width / 2.0F;
                basicFont.draw(matrices, text, x2 + 0.75F, y + 0.85F, size, color, 0.0F);
                basicFont.render(matrices, text, x2, y, size, secondaryColor, themeColor, 1.8F, 0.015F);
            } else {
                basicFont.drawDuration(matrices, text, x + 0.75F, y + 0.85F, w2, size, color, 14.0F, Duration.ofMillis(3600L), Duration.ofMillis(500L));
                basicFont.drawDuration(matrices, text, x, y, w2, size, secondaryColor, 14.0F, Duration.ofMillis(3600L), Duration.ofMillis(500L));
            }

            float w = Math.min(w2, 68.0F) * (0.6F + var12 * 0.28F) * var11;
            if (w > 2.0F) {
                RenderHelpers.gradientOutlineRenderer.addQuad(matrices, centerX - w / 2.0F, y + size + 3.0F, w, 0.8F, 0.4F, themeColor, color2, color2, themeColor);
            }
        }
    }

    private void drawPlayer(DrawContext context, PlayerEntity player) {
        MatrixStack matrices = context.getMatrices();
        int scaledWindowWidth = context.getScaledWindowWidth();
        int scaledWindowHeight = context.getScaledWindowHeight();
        byte var6 = 12;
        byte width = 81;
        byte height = 9;
        byte radius = 2;
        int var10 = scaledWindowWidth / 2;
        byte var11 = 91;
        int x = var10 - var11;
        int var13 = scaledWindowHeight - 55;
        float maxHealth = player.getMaxHealth();
        float absorptionAmount = player.getAbsorptionAmount();
        float armor = player.getArmor();
        float saturationLevel = player.getHungerManager().getSaturationLevel();
        int maxAir = player.getMaxAir();
        int air = player.getAir();
        this.render(context, x, var13 + var6, width, height, radius, this.id_1864, maxHealth, this.id_0418);
        if (armor > 0.0F) {
            int var20 = var13 - 15;
            this.render(context, x, var20 + var6, width, height, radius, this.id_1865);
        }

        int x3 = var10 + var11 - width;
        int var21 = scaledWindowHeight - 55;
        this.id_1895(context, x3, var21 + var6, width, height, radius, this.id_1866, saturationLevel);
        if (air < maxAir) {
            int var22 = var21 - 15;
            this.render(context, x3, var22 + var6, width, height, radius, this.id_1867, maxAir);
        }

        HUDModule hudModule = HUDModule.getInstance();
        if (hudModule.customXpBar.getValue()) {
            int experienceLevel = player.experienceLevel;
            short width2 = 182;
            byte height2 = 4;
            int x2 = var10 - width2 / 2;
            int y = scaledWindowHeight - 33;
            this.Cls_133(context, x2, y, width2, height2, radius, this.id_1868, experienceLevel);
        }
    }

    private String id_1881(String text) {
        if (text != null && !text.isEmpty()) {
            String text2 = "йцукенгшщзхъфывапролджэячсмитьбю.ЙЦУКЕНГШЩЗХЪФЫВАПРОЛДЖЭЯЧСMITЬБЮ,";
            String text3 = "qwertyuiop[]asdfghjkl;'zxcvbnm,./QWERTYUIOP{}ASDFGHJKL:\"ZXCVBNM<>?";
            StringBuilder builder = new StringBuilder();

            for (char var8 : text.toCharArray()) {
                int var9 = text2.indexOf(var8);
                if (var9 != -1) {
                    builder.append(text3.charAt(var9));
                } else {
                    builder.append(var8);
                }
            }

            return builder.toString();
        } else {
            return text;
        }
    }

    public static HudTextRenderer getInstance() {
        return INSTANCE;
    }

    public void drawRenderTickCounter(DrawContext context, RenderTickCounter renderTickCounter) {
        if (this.shouldRender()) {
            ClientPlayerEntity player = mc.player;
            if (player != null) {
                MatrixStack matrices = context.getMatrices();
                HudTextBounds hudTextBounds = this.computeHudTextBounds(context);
                float x = hudTextBounds.x;
                float y2 = hudTextBounds.y + 27.0F;
                float width = hudTextBounds.width;
                float health = player.getHealth();
                float maxHealth = player.getMaxHealth();
                float absorptionAmount = player.getAbsorptionAmount();
                float armor = player.getArmor();
                float foodLevel = player.getHungerManager().getFoodLevel();
                float saturationLevel = player.getHungerManager().getSaturationLevel();
                int maxAir = player.getMaxAir();
                int air = player.getAir();
                this.id_1864 = this.id_1864 + (health - this.id_1864) * 0.2F;
                this.id_0418 = this.id_0418 + (absorptionAmount - this.id_0418) * 0.2F;
                this.id_1865 = this.id_1865 + (armor - this.id_1865) * 0.2F;
                this.id_1866 = this.id_1866 + (foodLevel - this.id_1866) * 0.2F;
                this.id_1867 = this.id_1867 + (air - this.id_1867) * 0.2F;
                float experienceProgress = MathHelper.clamp(player.experienceProgress, 0.0F, 1.0F);
                this.id_1868 = RandomMath.id_1903(this.id_1868, experienceProgress, 0.15F);
                float var19 = player.getInventory().selectedSlot * 20.0F;
                if (!this.id_1869) {
                    this.id_1472 = var19;
                    this.id_1869 = true;
                } else {
                    this.id_1472 = RandomMath.id_1904(7.0F, this.id_1472, var19);
                }

                float x2 = x - 0.5F;
                float y = y2 - 0.5F;
                float width2 = width + 1.0F;
                float height = 23.0F;
                this.drawRoundedRect(matrices, x2, y, width2, height, 3.0F, 176);
                float x4 = x + this.id_1472 + 1.0F;
                float y3 = y2 + 1.0F;
                RenderHelpers.outlineRenderer.drawRoundedBorder(matrices, x4, y3, 20.0F, 20.0F, 2.25F, 1.15F, ThemeColorUtil.getThemeColor());

                for (int i = 0; i < 9; i++) {
                    float x3 = x + i * 20.0F + 2.0F;
                    float y4 = y2 + 2.0F;
                    this.drawStack(context, player.getInventory().getStack(i), x3, y4, 18.0F);
                    if (HUDModule.getInstance().showBinds.getValue()) {
                        this.render(context, i, x3, y4);
                    }
                }

                ItemStack offHandStack = player.getOffHandStack();
                if (!offHandStack.isEmpty()) {
                    boolean var30 = player.getMainArm().getOpposite() == Arm.LEFT;
                    float x3 = var30 ? x - 26.0F : x + 186.0F;
                    this.drawRoundedRect(matrices, x3, y2, 22.0F, 22.0F, 3.0F, 176);
                    this.drawStack(context, offHandStack, x3, y2, 22.0F);
                }

                if (HUDModule.getInstance().statusBarsMode.isSelected("Bars") && !player.isCreative() && !player.isSpectator()) {
                    this.drawPlayer(context, player);
                }

                if (!player.isCreative() && !player.isSpectator() && HUDModule.getInstance().statusBarsMode.isSelected("Bars") && HUDModule.getInstance().customXpBar.getValue()) {
                    String experienceLevel = String.valueOf(player.experienceLevel);
                    float size = 7.0F;
                    Fonts.PRODUCT_SANS_BOLD.render(matrices, experienceLevel, x + width / 2.0F, y2 - 14.0F, size, new Color(90, 240, 90), 0.0F);
                }
            }
        }
    }

    public void drawStack(DrawContext context, ItemStack stack, int var3) {
        if (this.shouldRender() && var3 > 0 && !stack.isEmpty()) {
            int value = MathHelper.clamp((int)(var3 * 256.0F / 10.0F), 0, 255);
            if (value > 8) {
                MatrixStack matrices = context.getMatrices();
                HudTextBounds hudTextBounds = this.computeHudTextBounds(context);
                String text2 = stack.getName().getString();
                String text3 = stack.getCount() > 1 ? "x" + stack.getCount() : "";
                String text = text3.isEmpty() ? text2 : text2 + " " + text3;
                this.render(matrices, text, hudTextBounds.centerX(), hudTextBounds.y - 21.5F, context.getScaledWindowWidth() - 32.0F, 6.1F, value, true);
            }
        }
    }

    public void drawRenderTickCounter(DrawContext context, RenderTickCounter renderTickCounter, Text text2, int var4, boolean var5) {
        if (this.shouldRender() && text2 != null && var4 > 0) {
            float var6 = var4 - renderTickCounter.getTickDelta(false);
            int value = MathHelper.clamp((int)(var6 * 255.0F / 20.0F), 0, 255);
            if (value > 8) {
                MatrixStack matrices = context.getMatrices();
                HudTextBounds hudTextBounds = this.computeHudTextBounds(context);
                String text = text2.getString();
                this.render(matrices, text, hudTextBounds.centerX(), hudTextBounds.y - 39.0F, context.getScaledWindowWidth() - 32.0F, var5 ? 6.2F : 5.9F, value, false);
            }
        }
    }

    private void id_1895(DrawContext context, int x2, int y, int width2, int height, int radius, float var7, float saturationLevel) {
        float var9 = var7 + saturationLevel;
        float var10 = Math.min(var9 / 40.0F, 1.0F);
        int width = (int)(width2 * var10);
        MatrixStack matrices = context.getMatrices();
        HUDModule hudModule = HUDModule.getInstance();
        this.drawRoundedRect(matrices, x2, y, width2, height, radius, 179);
        if (width > 0) {
            Color color = new Color(153, 102, 30, 255);
            Color color2 = new Color(255, 170, 51, 255);
            float x = x2 + width2 - width;
            if (hudModule.barsGlow.getValue()) {
                RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x, y, width, height, radius, new Color(color2.getRed(), color2.getGreen(), color2.getBlue(), 51));
            }

            RenderHelpers.gradientOutlineRenderer.addQuad(matrices, x + 1.0F, y + 1, width - 2, height - 2, radius - 0.5F, color2, color, color, color2);
        }

        if (hudModule.barsText.getValue()) {
            String text = String.format(Locale.US, "%.0f", var9);
            float size = 5.0F;
            float y2 = y + (height - size) / 2.0F - 1.0F;
            Fonts.PRODUCT_SANS_BOLD.render(matrices, text, x2 + width2 / 2.0F, y2, size, ThemeColorUtil.getSecondaryColor(), 0.0F);
        }
    }

    private HudTextBounds computeHudTextBounds(DrawContext context) {
        float width = 182.0F;
        float height = 51.0F;
        float x = context.getScaledWindowWidth() / 2.0F - width / 2.0F;
        float y = context.getScaledWindowHeight() - 54.0F;
        return new HudTextBounds(x, y, width, height);
    }

    private void render(DrawContext context, int x, int y, int width2, int height, int radius, float var7) {
        float var8 = Math.min(var7 / 20.0F, 1.0F);
        int width = (int)(width2 * var8);
        MatrixStack matrices = context.getMatrices();
        HUDModule hudModule = HUDModule.getInstance();
        this.drawRoundedRect(matrices, x, y, width2, height, radius, 179);
        if (width > 0) {
            Color color = new Color(61, 91, 153, 255);
            Color color2 = new Color(102, 153, 255, 255);
            if (hudModule.barsGlow.getValue()) {
                RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x, y, width, height, radius, new Color(color2.getRed(), color2.getGreen(), color2.getBlue(), 51));
            }

            RenderHelpers.gradientOutlineRenderer.addQuad(matrices, x + 1, y + 1, width - 2, height - 2, radius - 0.5F, color, color2, color2, color);
        }

        if (hudModule.barsText.getValue()) {
            String text = String.format(Locale.US, "%.0f", var7);
            float size = 5.0F;
            float y2 = y + (height - size) / 2.0F - 1.0F;
            Fonts.PRODUCT_SANS_BOLD.render(matrices, text, x + width2 / 2.0F, y2, size, ThemeColorUtil.getSecondaryColor(), 0.0F);
        }
    }

    private void render(DrawContext context, int x, int y, int width3, int height, int radius, float var7, float maxHealth, float var9) {
        float var10 = Math.min(var7 / maxHealth, 1.0F);
        int width = (int)(width3 * var10);
        MatrixStack matrices = context.getMatrices();
        HUDModule hudModule = HUDModule.getInstance();
        this.drawRoundedRect(matrices, x, y, width3, height, radius, 179);
        if (width > 0) {
            Color color = new Color(153, 30, 30, 255);
            Color color2 = new Color(255, 85, 85, 255);
            if (hudModule.barsGlow.getValue()) {
                RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x, y, width, height, radius, new Color(color2.getRed(), color2.getGreen(), color2.getBlue(), 51));
            }

            RenderHelpers.gradientOutlineRenderer.addQuad(matrices, x + 1, y + 1, width - 2, height - 2, radius - 0.5F, color, color2, color2, color);
        }

        if (var9 > 0.0F) {
            float var19 = mc.player != null ? mc.player.getAbsorptionAmount() : 20.0F;
            float var21 = var19 > 0.0F ? Math.min(var9 / var19, 1.0F) : 0.0F;
            int width2 = (int)(width3 * var21);
            if (width2 > 0) {
                Color color = new Color(153, 132, 30, 255);
                Color color2 = new Color(255, 221, 51, 255);
                if (hudModule.barsGlow.getValue()) {
                    RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x, y, width2, height, radius, new Color(color2.getRed(), color2.getGreen(), color2.getBlue(), 51));
                }

                RenderHelpers.gradientOutlineRenderer.addQuad(matrices, x + 1, y + 1, width2 - 2, height - 2, radius - 0.5F, color, color2, color2, color);
            }
        }

        if (hudModule.barsText.getValue()) {
            float var20 = var7 + var9;
            String text = String.format(Locale.US, "%.1f", var20);
            float size = 5.0F;
            float y2 = y + (height - size) / 2.0F - 1.0F;
            Fonts.PRODUCT_SANS_BOLD.render(matrices, text, x + width3 / 2.0F, y2, size, ThemeColorUtil.getSecondaryColor(), 0.0F);
        }
    }
}
