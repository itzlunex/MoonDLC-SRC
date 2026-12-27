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

public class Cls_089 implements Cls_595 {
    private static final Cls_089 id_1863 = null;
    private float id_1864 = 20.0F;
    private float id_0418 = 0.0F;
    private float id_1865 = 0.0F;
    private float id_1866 = 20.0F;
    private float id_1867 = 300.0F;
    private float id_1868 = 0.0F;
    private float id_1472;
    private boolean id_1869;

    private void id_1870(DrawContext var1, int var2, float var3, float var4) {
        if (mc.options.hotbarKeys != null && mc.options.hotbarKeys.length > var2) {
            KeyBinding var5 = mc.options.hotbarKeys[var2];
            String var6 = this.id_1871(var5);
            if (var6 != null && !var6.isEmpty() && !var6.equalsIgnoreCase("NONE")) {
                MatrixStack var7 = var1.getMatrices();
                var7.push();
                float var8 = 4.5F;

                while (Cls_121.Cls_028.id_1795(var6, var8) > 16.0F && var6.length() > 1) {
                    var6 = var6.substring(0, var6.length() - 1);
                }

                float var9 = var3 + 2.0F;
                float var10 = var4 + 2.0F;
                var7.translate(var9, var10, 250.0F);
                Cls_121.Cls_028.id_1789(var7, var6, 0.0F, 0.0F, var8, Cls_217.id_1872(), 0.0F);
                var7.pop();
            }
        }
    }

    private void id_1873(DrawContext var1, int var2, int var3, int var4, int var5, int var6, float var7, float var8) {
        float var9 = Math.min(var7 / var8, 1.0F);
        int var10 = (int)(var4 * var9);
        MatrixStack var11 = var1.getMatrices();
        HUDModule var12 = HUDModule.id_1874();
        this.id_1875(var11, var2, var3, var4, var5, var6, 179);
        if (var10 > 0) {
            Color var13 = new Color(30, 122, 153, 255);
            Color var14 = new Color(51, 204, 255, 255);
            float var15 = var2 + var4 - var10;
            if (var12.id_1876.id_0195()) {
                Cls_058.id_1192.id_1790(var11, var15, var3, var10, var5, var6, new Color(var14.getRed(), var14.getGreen(), var14.getBlue(), 51));
            }

            Cls_058.id_1195.id_1877(var11, var15 + 1.0F, var3 + 1, var10 - 2, var5 - 2, var6 - 0.5F, var14, var13, var13, var14);
        }

        if (var12.id_1878.id_0195()) {
            String var16 = String.format(Locale.US, "%.0f", var7);
            float var17 = 5.0F;
            float var18 = var3 + (var5 - var17) / 2.0F - 1.0F;
            Cls_121.id_1879.id_1792(var11, var16, var2 + var4 / 2.0F, var18, var17, Cls_217.id_1880(), 0.0F);
        }
    }

    private void Cls_133(DrawContext var1, int var2, int var3, int var4, int var5, int var6, float var7, int var8) {
        float var9 = MathHelper.clamp(var7, 0.0F, 1.0F);
        int var10 = (int)(var4 * var9);
        MatrixStack var11 = var1.getMatrices();
        HUDModule var12 = HUDModule.id_1874();
        this.id_1875(var11, var2, var3, var4, var5, var6, 179);
        if (var10 > 0) {
            Color var13 = new Color(0, 153, 0, 255);
            Color var14 = new Color(85, 255, 85, 255);
            if (var12.id_1876.id_0195()) {
                Cls_058.id_1192.id_1790(var11, var2, var3, var10, var5, var6, new Color(var14.getRed(), var14.getGreen(), var14.getBlue(), 51));
            }

            if (var10 > 2) {
                Cls_058.id_1195.id_1877(var11, var2 + 1, var3 + 1, var10 - 2, var5 - 2, Math.max(0.0F, var6 - 0.5F), var13, var14, var14, var13);
            } else {
                Cls_058.id_1192.id_1790(var11, var2, var3, var10, var5, Math.min(var6, var10 / 2.0F), var14);
            }
        }
    }

    private String id_1871(KeyBinding var1) {
        String var2 = var1.getBoundKeyTranslationKey();
        if (var2 != null && !var2.isEmpty()) {
            String var7 = var2.toLowerCase(Locale.ROOT);
            if (var7.startsWith("key.keyboard.")) {
                var7 = var7.substring("key.keyboard.".length());
            } else if (var7.startsWith("key.mouse.")) {
                var7 = var7.substring("key.mouse.".length());
            } else if (var7.startsWith("key.hotbar.")) {
                var7 = var7.substring("key.hotbar.".length());
            }
            return switch (var7) {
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
                    if (var7.startsWith("keypad.")) {
                        String var6 = var7.substring("keypad.".length()).toUpperCase(Locale.ROOT).replace(".", "");
                        yield "KP" + var6;
                    } else {
                        yield var7.toUpperCase(Locale.ROOT).replace(".", "");
                    }
                }
            };
        } else {
            String var3 = var1.getBoundKeyLocalizedText().getString();
            return var3 == null ? "" : this.id_1881(var3).toUpperCase(Locale.ROOT).replace(" ", "");
        }
    }

    private boolean id_1882() {
        return HUDModule.id_1874().id_1662() && mc.player != null && !mc.options.hudHidden;
    }

    private void id_1883(DrawContext var1, ItemStack var2, float var3, float var4, float var5) {
        if (!var2.isEmpty()) {
            MatrixStack var6 = var1.getMatrices();
            var6.push();
            var6.translate(var3 + (var5 - 16.0F) / 2.0F, var4 + (var5 - 16.0F) / 2.0F, 0.0F);
            var1.drawItem(var2, 0, 0);
            ((IDrawContextAccessor)var1).callDrawItemBar(var2, 0, 0);
            ((IDrawContextAccessor)var1).callDrawCooldownProgress(var2, 0, 0);
            var1.drawStackOverlay(mc.textRenderer, var2, 0, 0);
            var6.pop();
        }
    }

    private void id_1875(MatrixStack var1, float var2, float var3, float var4, float var5, float var6, int var7) {
        int var8 = MathHelper.clamp(var7, 0, 255);
        if (HUDModule.id_1884()) {
            Color var9 = new Color(12, 12, 18, var8);
            Cls_058.id_1193.id_1885(var1, var2, var3, var4, var5, var6, var9);
            Cls_058.id_1194.id_1886(var1, var2, var3, var4, var5, var6, var9);
        } else if (HUDModule.id_1887()) {
            Cls_058.id_1192.id_1790(var1, var2, var3, var4, var5, var6, new Color(9, 10, 13, 255));
        } else {
            Cls_058.id_1193.id_1885(var1, var2, var3, var4, var5, var6, new Color(12, 12, 18, var8));
        }

        Color var10 = HUDModule.id_1887() ? new Color(45, 47, 54, 255) : new Color(60, 60, 60, 140);
        Cls_058.id_0474.id_1888(var1, var2, var3, var4, var5, var6, 0.55F, var10);
    }

    private void id_1889(MatrixStack var1, String var2, float var3, float var4, float var5, float var6, int var7, boolean var8) {
        if (var2 != null && !var2.isEmpty()) {
            Cls_148 var9 = var8 ? Cls_121.id_1879 : Cls_121.id_1890;
            int var10 = MathHelper.clamp(var7, 0, 255);
            float var11 = var10 / 255.0F;
            float var12 = (float)((Math.sin(System.currentTimeMillis() / 260.0) + 1.0) * 0.5);
            float var13 = var4 + (1.0F - var11) * 5.0F - var12 * 0.65F;
            float var14 = var9.id_1795(var2, var6);
            float var15 = Math.min(var5, var14);
            float var16 = var3 - var15 / 2.0F;
            Color var17 = new Color(0, 0, 0, Math.max(1, (int)(var10 * 0.66F)));
            Color var18 = Cls_217.id_1891(Math.max(1, (int)(var10 * 0.96F)));
            Color var19 = Cls_217.id_1787(Math.max(1, (int)(var10 * (0.7F + var12 * 0.22F))));
            Color var20 = Cls_217.id_1892(Math.max(1, (int)(var10 * (0.66F + var12 * 0.2F))));
            if (var14 <= var5) {
                float var21 = var3 - var14 / 2.0F;
                var9.id_1789(var1, var2, var21 + 0.75F, var13 + 0.85F, var6, var17, 0.0F);
                var9.id_1893(var1, var2, var21, var13, var6, var18, var19, 1.8F, 0.015F);
            } else {
                var9.Cls_708(var1, var2, var16 + 0.75F, var13 + 0.85F, var15, var6, var17, 14.0F, Duration.ofMillis(3600L), Duration.ofMillis(500L));
                var9.Cls_708(var1, var2, var16, var13, var15, var6, var18, 14.0F, Duration.ofMillis(3600L), Duration.ofMillis(500L));
            }

            float var22 = Math.min(var15, 68.0F) * (0.6F + var12 * 0.28F) * var11;
            if (var22 > 2.0F) {
                Cls_058.id_1195.id_1877(var1, var3 - var22 / 2.0F, var13 + var6 + 3.0F, var22, 0.8F, 0.4F, var19, var20, var20, var19);
            }
        }
    }

    private void id_1894(DrawContext var1, PlayerEntity var2) {
        MatrixStack var3 = var1.getMatrices();
        int var4 = var1.getScaledWindowWidth();
        int var5 = var1.getScaledWindowHeight();
        byte var6 = 12;
        byte var7 = 81;
        byte var8 = 9;
        byte var9 = 2;
        int var10 = var4 / 2;
        byte var11 = 91;
        int var12 = var10 - var11;
        int var13 = var5 - 55;
        float var14 = var2.getMaxHealth();
        float var15 = var2.getAbsorptionAmount();
        float var16 = var2.getArmor();
        float var17 = var2.getHungerManager().getSaturationLevel();
        int var18 = var2.getMaxAir();
        int var19 = var2.getAir();
        this.id_1225(var1, var12, var13 + var6, var7, var8, var9, this.id_1864, var14, this.id_0418);
        if (var16 > 0.0F) {
            int var20 = var13 - 15;
            this.Cls_540(var1, var12, var20 + var6, var7, var8, var9, this.id_1865);
        }

        int var28 = var10 + var11 - var7;
        int var21 = var5 - 55;
        this.id_1895(var1, var28, var21 + var6, var7, var8, var9, this.id_1866, var17);
        if (var19 < var18) {
            int var22 = var21 - 15;
            this.id_1873(var1, var28, var22 + var6, var7, var8, var9, this.id_1867, var18);
        }

        HUDModule var29 = HUDModule.id_1874();
        if (var29.id_1896.id_0195()) {
            int var23 = var2.experienceLevel;
            short var24 = 182;
            byte var25 = 4;
            int var26 = var10 - var24 / 2;
            int var27 = var5 - 33;
            this.Cls_133(var1, var26, var27, var24, var25, var9, this.id_1868, var23);
        }
    }

    private String id_1881(String var1) {
        if (var1 != null && !var1.isEmpty()) {
            String var2 = "йцукенгшщзхъфывапролджэячсмитьбю.ЙЦУКЕНГШЩЗХЪФЫВАПРОЛДЖЭЯЧСMITЬБЮ,";
            String var3 = "qwertyuiop[]asdfghjkl;'zxcvbnm,./QWERTYUIOP{}ASDFGHJKL:\"ZXCVBNM<>?";
            StringBuilder var4 = new StringBuilder();

            for (char var8 : var1.toCharArray()) {
                int var9 = var2.indexOf(var8);
                if (var9 != -1) {
                    var4.append(var3.charAt(var9));
                } else {
                    var4.append(var8);
                }
            }

            return var4.toString();
        } else {
            return var1;
        }
    }

    public static Cls_089 id_1897() {
        return id_1863;
    }

    public void id_1898(DrawContext var1, RenderTickCounter var2) {
        if (this.id_1882()) {
            ClientPlayerEntity var3 = mc.player;
            if (var3 != null) {
                MatrixStack var4 = var1.getMatrices();
                Cls_631 var5 = this.id_1899(var1);
                float var6 = var5.id_1900;
                float var7 = var5.id_1901 + 27.0F;
                float var8 = var5.id_1902;
                float var10 = var3.getHealth();
                float var11 = var3.getMaxHealth();
                float var12 = var3.getAbsorptionAmount();
                float var13 = var3.getArmor();
                float var14 = var3.getHungerManager().getFoodLevel();
                float var15 = var3.getHungerManager().getSaturationLevel();
                int var16 = var3.getMaxAir();
                int var17 = var3.getAir();
                this.id_1864 = this.id_1864 + (var10 - this.id_1864) * 0.2F;
                this.id_0418 = this.id_0418 + (var12 - this.id_0418) * 0.2F;
                this.id_1865 = this.id_1865 + (var13 - this.id_1865) * 0.2F;
                this.id_1866 = this.id_1866 + (var14 - this.id_1866) * 0.2F;
                this.id_1867 = this.id_1867 + (var17 - this.id_1867) * 0.2F;
                float var18 = MathHelper.clamp(var3.experienceProgress, 0.0F, 1.0F);
                this.id_1868 = Cls_798.id_1903(this.id_1868, var18, 0.15F);
                float var19 = var3.getInventory().selectedSlot * 20.0F;
                if (!this.id_1869) {
                    this.id_1472 = var19;
                    this.id_1869 = true;
                } else {
                    this.id_1472 = Cls_798.id_1904(7.0F, this.id_1472, var19);
                }

                float var20 = var6 - 0.5F;
                float var21 = var7 - 0.5F;
                float var22 = var8 + 1.0F;
                float var23 = 23.0F;
                this.id_1875(var4, var20, var21, var22, var23, 3.0F, 176);
                float var24 = var6 + this.id_1472 + 1.0F;
                float var25 = var7 + 1.0F;
                Cls_058.id_0474.id_1888(var4, var24, var25, 20.0F, 20.0F, 2.25F, 1.15F, Cls_217.id_1905());

                for (int var26 = 0; var26 < 9; var26++) {
                    float var27 = var6 + var26 * 20.0F + 2.0F;
                    float var28 = var7 + 2.0F;
                    this.id_1883(var1, var3.getInventory().getStack(var26), var27, var28, 18.0F);
                    if (HUDModule.id_1874().id_1695.id_0195()) {
                        this.id_1870(var1, var26, var27, var28);
                    }
                }

                ItemStack var29 = var3.getOffHandStack();
                if (!var29.isEmpty()) {
                    boolean var30 = var3.getMainArm().getOpposite() == Arm.LEFT;
                    float var32 = var30 ? var6 - 26.0F : var6 + 186.0F;
                    this.id_1875(var4, var32, var7, 22.0F, 22.0F, 3.0F, 176);
                    this.id_1883(var1, var29, var32, var7, 22.0F);
                }

                if (HUDModule.id_1874().id_1906.id_1907("Bars") && !var3.isCreative() && !var3.isSpectator()) {
                    this.id_1894(var1, var3);
                }

                if (!var3.isCreative() && !var3.isSpectator() && HUDModule.id_1874().id_1906.id_1907("Bars") && HUDModule.id_1874().id_1896.id_0195()) {
                    String var31 = String.valueOf(var3.experienceLevel);
                    float var33 = 7.0F;
                    Cls_121.id_1879.id_1792(var4, var31, var6 + var8 / 2.0F, var7 - 14.0F, var33, new Color(90, 240, 90), 0.0F);
                }
            }
        }
    }

    public void id_1908(DrawContext var1, ItemStack var2, int var3) {
        if (this.id_1882() && var3 > 0 && !var2.isEmpty()) {
            int var4 = MathHelper.clamp((int)(var3 * 256.0F / 10.0F), 0, 255);
            if (var4 > 8) {
                MatrixStack var5 = var1.getMatrices();
                Cls_631 var6 = this.id_1899(var1);
                String var7 = var2.getName().getString();
                String var8 = var2.getCount() > 1 ? "x" + var2.getCount() : "";
                String var9 = var8.isEmpty() ? var7 : var7 + " " + var8;
                this.id_1889(var5, var9, var6.centerX(), var6.id_1901 - 21.5F, var1.getScaledWindowWidth() - 32.0F, 6.1F, var4, true);
            }
        }
    }

    public void id_1909(DrawContext var1, RenderTickCounter var2, Text var3, int var4, boolean var5) {
        if (this.id_1882() && var3 != null && var4 > 0) {
            float var6 = var4 - var2.getTickDelta(false);
            int var7 = MathHelper.clamp((int)(var6 * 255.0F / 20.0F), 0, 255);
            if (var7 > 8) {
                MatrixStack var8 = var1.getMatrices();
                Cls_631 var9 = this.id_1899(var1);
                String var10 = var3.getString();
                this.id_1889(var8, var10, var9.centerX(), var9.id_1901 - 39.0F, var1.getScaledWindowWidth() - 32.0F, var5 ? 6.2F : 5.9F, var7, false);
            }
        }
    }

    private void id_1895(DrawContext var1, int var2, int var3, int var4, int var5, int var6, float var7, float var8) {
        float var9 = var7 + var8;
        float var10 = Math.min(var9 / 40.0F, 1.0F);
        int var11 = (int)(var4 * var10);
        MatrixStack var12 = var1.getMatrices();
        HUDModule var13 = HUDModule.id_1874();
        this.id_1875(var12, var2, var3, var4, var5, var6, 179);
        if (var11 > 0) {
            Color var14 = new Color(153, 102, 30, 255);
            Color var15 = new Color(255, 170, 51, 255);
            float var16 = var2 + var4 - var11;
            if (var13.id_1876.id_0195()) {
                Cls_058.id_1192.id_1790(var12, var16, var3, var11, var5, var6, new Color(var15.getRed(), var15.getGreen(), var15.getBlue(), 51));
            }

            Cls_058.id_1195.id_1877(var12, var16 + 1.0F, var3 + 1, var11 - 2, var5 - 2, var6 - 0.5F, var15, var14, var14, var15);
        }

        if (var13.id_1878.id_0195()) {
            String var17 = String.format(Locale.US, "%.0f", var9);
            float var18 = 5.0F;
            float var19 = var3 + (var5 - var18) / 2.0F - 1.0F;
            Cls_121.id_1879.id_1792(var12, var17, var2 + var4 / 2.0F, var19, var18, Cls_217.id_1880(), 0.0F);
        }
    }

    private Cls_631 id_1899(DrawContext var1) {
        float var2 = 182.0F;
        float var3 = 51.0F;
        float var4 = var1.getScaledWindowWidth() / 2.0F - var2 / 2.0F;
        float var5 = var1.getScaledWindowHeight() - 54.0F;
        return new Cls_631(var4, var5, var2, var3);
    }

    private void Cls_540(DrawContext var1, int var2, int var3, int var4, int var5, int var6, float var7) {
        float var8 = Math.min(var7 / 20.0F, 1.0F);
        int var9 = (int)(var4 * var8);
        MatrixStack var10 = var1.getMatrices();
        HUDModule var11 = HUDModule.id_1874();
        this.id_1875(var10, var2, var3, var4, var5, var6, 179);
        if (var9 > 0) {
            Color var12 = new Color(61, 91, 153, 255);
            Color var13 = new Color(102, 153, 255, 255);
            if (var11.id_1876.id_0195()) {
                Cls_058.id_1192.id_1790(var10, var2, var3, var9, var5, var6, new Color(var13.getRed(), var13.getGreen(), var13.getBlue(), 51));
            }

            Cls_058.id_1195.id_1877(var10, var2 + 1, var3 + 1, var9 - 2, var5 - 2, var6 - 0.5F, var12, var13, var13, var12);
        }

        if (var11.id_1878.id_0195()) {
            String var15 = String.format(Locale.US, "%.0f", var7);
            float var16 = 5.0F;
            float var14 = var3 + (var5 - var16) / 2.0F - 1.0F;
            Cls_121.id_1879.id_1792(var10, var15, var2 + var4 / 2.0F, var14, var16, Cls_217.id_1880(), 0.0F);
        }
    }

    private void id_1225(DrawContext var1, int var2, int var3, int var4, int var5, int var6, float var7, float var8, float var9) {
        float var10 = Math.min(var7 / var8, 1.0F);
        int var11 = (int)(var4 * var10);
        MatrixStack var12 = var1.getMatrices();
        HUDModule var13 = HUDModule.id_1874();
        this.id_1875(var12, var2, var3, var4, var5, var6, 179);
        if (var11 > 0) {
            Color var14 = new Color(153, 30, 30, 255);
            Color var15 = new Color(255, 85, 85, 255);
            if (var13.id_1876.id_0195()) {
                Cls_058.id_1192.id_1790(var12, var2, var3, var11, var5, var6, new Color(var15.getRed(), var15.getGreen(), var15.getBlue(), 51));
            }

            Cls_058.id_1195.id_1877(var12, var2 + 1, var3 + 1, var11 - 2, var5 - 2, var6 - 0.5F, var14, var15, var15, var14);
        }

        if (var9 > 0.0F) {
            float var19 = mc.player != null ? mc.player.getAbsorptionAmount() : 20.0F;
            float var21 = var19 > 0.0F ? Math.min(var9 / var19, 1.0F) : 0.0F;
            int var16 = (int)(var4 * var21);
            if (var16 > 0) {
                Color var17 = new Color(153, 132, 30, 255);
                Color var18 = new Color(255, 221, 51, 255);
                if (var13.id_1876.id_0195()) {
                    Cls_058.id_1192.id_1790(var12, var2, var3, var16, var5, var6, new Color(var18.getRed(), var18.getGreen(), var18.getBlue(), 51));
                }

                Cls_058.id_1195.id_1877(var12, var2 + 1, var3 + 1, var16 - 2, var5 - 2, var6 - 0.5F, var17, var18, var18, var17);
            }
        }

        if (var13.id_1878.id_0195()) {
            float var20 = var7 + var9;
            String var22 = String.format(Locale.US, "%.1f", var20);
            float var23 = 5.0F;
            float var24 = var3 + (var5 - var23) / 2.0F - 1.0F;
            Cls_121.id_1879.id_1792(var12, var22, var2 + var4 / 2.0F, var24, var23, Cls_217.id_1880(), 0.0F);
        }
    }
}
