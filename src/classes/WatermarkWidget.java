package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Set;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4f;
import us.movy.moondlc.Moondlc;

public class WatermarkWidget extends AbstractWidget {
    private static DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm");
    private final AnimatedNumber fpsNumber = new AnimatedNumber(Fonts.SF_MEDIUM_FONT, " fps", 7.5F, 200L, MenuEasing.CUBIC_OUT);
    private float id_2186 = 0.0F;
    private float current2 = 0.0F;
    private float id_4751 = 0.0F;
    private float current4 = 0.0F;
    private float current3 = 1.0F;
    private String text4 = "";
    private final TextWidgetSetting elements = new TextWidgetSetting("Elements", List.of("User", "IP", "FPS", "Time"), Set.of("User", "IP", "FPS", "Time"));
    private final ModeWidgetSetting lyricsBar = new ModeWidgetSetting("Lyrics Bar", List.of("Enabled", "Disabled"), "Enabled");
    private final ToggleWidgetSetting hideOnLyrics = new ToggleWidgetSetting("Hide on Lyrics", false);
    private final ModeWidgetSetting logoSide = new ModeWidgetSetting("Logo Side", List.of("Left", "Right"), "Left");
    private final SliderWidgetSetting widgetSize = new SliderWidgetSetting("Widget Size", 0.6F, 1.5F, 0.05F, this.getDraggable().getScale(), "%.1f");

    @Override
    public String getName() {
        return "Moondlc Watermark";
    }

    public WatermarkWidget() {
        super(8.0F, 8.0F);
        this.widgetSize.onChange(v -> this.id_4755((Float)v));
        this.addSetting(this.elements);
        this.addSetting(this.lyricsBar);
        this.addSetting(this.hideOnLyrics);
        this.addSetting(this.logoSide);
        this.addSetting(this.widgetSize);
    }

    private void drawMusicTracker(
        MatrixStack matrices,
        float x,
        float y,
        float width2,
        float height,
        float var6,
        float size,
        float width3,
        float height2,
        float var10,
        Color white,
        MusicTracker musicTracker,
        LyricsParser lyricsParser,
        boolean var14,
        float scale
    ) {
        if (!(width2 <= 1.0F)) {
            MenuScissor.push(matrices, x, y, width2, height);

            try {
                MaskStack.drawGlass(matrices, x, y, width2, height, scale, 5.0F);
                MaskStack.drawRoundedRect(matrices, x, y, width2, height, 5.0F, 0.18F, scale);
                float var16 = 6.2F;
                float var17 = x + var6;
                this.drawRoundedRect(matrices, var17, y, height, var14, scale);
                float x4 = var17 + var16 + var10;
                this.drawRoundedRect(matrices, x4, y, width3, height2, height, scale);
                float x5 = x4 + width3 + var10;
                float w = width2 - (x5 - x) - var6;
                if (w > 5.0F && lyricsParser != null) {
                    long time = musicTracker != null ? musicTracker.id_4758() : 0L;
                    LyricLine lyricLine = lyricsParser.findLyricLine(time);
                    MenuScissor.push(matrices, x5, y, w, height);

                    try {
                        float y2 = y + height / 2.0F - this.getSfMediumFont().id_2731(size) / 2.0F - 0.4F;
                        if (lyricLine != null && !lyricLine.getWords().isEmpty()) {
                            float var53 = 0.0F;
                            float var54 = this.getSfMediumFont().getWidth(" ", size) + 1.2F;

                            for (LyricWord lyricWord : lyricLine.getWords()) {
                                var53 += this.getSfMediumFont().getWidth(lyricWord.getText(), size) + var54;
                            }

                            int wordIndexAt = lyricLine.getWordIndexAt(time);
                            float var58 = 0.0F;

                            for (int i = 0; i < wordIndexAt; i++) {
                                var58 += this.getSfMediumFont().getWidth(((LyricWord)lyricLine.getWords().get(i)).getText(), size) + var54;
                            }

                            LyricWord lyricWord = lyricLine.computeLyricWord(time);
                            float var30 = lyricWord != null ? this.getSfMediumFont().getWidth(lyricWord.getText(), size) : 0.0F;
                            float var31 = var58 + var30 / 2.0F;
                            float value = var53 > w ? var31 - w / 2.0F : 0.0F;
                            value = MathHelper.clamp(value, 0.0F, Math.max(0.0F, var53 - w));
                            this.id_4751 = MathHelper.lerp(0.12F, this.id_4751, value);
                            float x3 = x5 - this.id_4751;

                            for (int i = 0; i < lyricLine.getWords().size(); i++) {
                                LyricWord words = (LyricWord)lyricLine.getWords().get(i);
                                String text = words.getText();
                                float width = this.getSfMediumFont().getWidth(text, size);
                                boolean var38 = time > words.getEndTime();
                                boolean var39 = time >= words.getStartTime() && time <= words.getEndTime();
                                boolean var40 = time < words.getStartTime();
                                float x2 = 1.0F;
                                if (var39) {
                                    float var42 = words.Cls_456(time);
                                    x2 = 1.0F + 0.11F * (float)Math.sin(var42 * 3.141592653589793);
                                }

                                float var62 = var39 ? width * x2 : width;
                                if (var39) {
                                    matrices.push();
                                    matrices.translate(x3 + width / 2.0F, y2 + this.getSfMediumFont().id_2731(size) / 2.0F, 0.0F);
                                    matrices.scale(x2, x2, 1.0F);
                                    matrices.translate(-(x3 + width / 2.0F), -(y2 + this.getSfMediumFont().id_2731(size) / 2.0F), 0.0F);
                                    Color themeColor = ThemeColorUtil.getThemeColor(Math.round(255.0F * scale));
                                    Color themeColor2 = ThemeColorUtil.getSecondaryAccentColor(Math.round(255.0F * scale));
                                    this.getSfMediumFont().render(matrices, text, x3, y2, size, themeColor, themeColor2, 1.2F, Fonts.id_2598() * 0.85F);
                                    matrices.pop();
                                } else if (var38) {
                                    Color color = new Color(255, 255, 255, Math.round(240.0F * scale));
                                    this.getSfMediumFont().draw(matrices, text, x3, y2, size, color, 0.0F);
                                } else {
                                    Color color = new Color(175, 175, 185, Math.round(130.0F * scale));
                                    this.getSfMediumFont().draw(matrices, text, x3, y2, size, color, 0.0F);
                                }

                                x3 += Math.max(width, var62) + var54;
                            }
                        } else {
                            String text = "♪ " + (lyricsParser.getText2().isEmpty() ? "Playing..." : lyricsParser.getText2()) + " ♪";
                            float width = this.getSfMediumFont().getWidth(text, size);
                            float x2 = x5 + Math.max(0.0F, (w - width) / 2.0F);
                            Color themeColor = ThemeColorUtil.getThemeColor(Math.round(255.0F * scale));
                            Color themeColor2 = ThemeColorUtil.getSecondaryAccentColor(Math.round(255.0F * scale));
                            this.getSfMediumFont().render(matrices, text, x2, y2, size, themeColor, themeColor2, 1.2F, 0.05F);
                        }
                    } finally {
                        MenuScissor.pop(matrices);
                    }
                }
            } finally {
                MenuScissor.pop(matrices);
            }
        }
    }

    @Override
    public void render(MatrixStack matrices) {
        if (mc.player != null) {
            float deltaTime = this.getDeltaTime();
            float var12 = this.roundToHalf(this.getDraggable().getX());
            float y = this.roundToHalf(this.getDraggable().getY());
            this.id_2186 = MathHelper.lerp(0.1F, this.id_2186, mc.getCurrentFps());
            this.fpsNumber.id_2736(Math.round(this.id_2186));
            String text2 = mc.getCurrentServerEntry() != null ? mc.getCurrentServerEntry().address : "singleplayer";
            String text = LauncherSession.getInstance().getUsername().isEmpty() ? System.getProperty("user.name") : LauncherSession.getInstance().getUsername();
            String text3 = LocalTime.now().format(dateTimeFormatter);
            boolean var17 = this.elements.contains("User");
            boolean var18 = this.elements.contains("IP");
            boolean var19 = this.elements.contains("FPS");
            boolean var20 = this.elements.contains("Time");
            boolean enabled = this.lyricsBar.isSelected("Enabled");
            MusicTracker musicTracker = Moondlc.getInstance().getMusicTracker();
            boolean var23 = musicTracker != null && musicTracker.hasSession() && musicTracker.getFirst() != null;
            boolean var24 = var23 && musicTracker.id_4771();
            LyricsParser lyricsParser = var23 ? musicTracker.getLyricsParser() : null;
            boolean var26 = lyricsParser != null && lyricsParser.getList() != null && !lyricsParser.getList().isEmpty();
            String text4 = var23 && musicTracker.getFirst().getMedia() != null ? musicTracker.getFirst().getMedia().getTitle() + " - " + musicTracker.getFirst().getMedia().getArtist() : "";
            if (enabled && var23 && var24 && !text4.isEmpty() && !text4.equals(this.text4)) {
                this.text4 = text4;
                if (!var26) {
                    IslandNotifications.id_4774("", "Doesn't have available lyrics", 5000L);
                }
            }

            float target = enabled && var23 && var24 && var26 ? 1.0F : 0.0F;
            this.current2 = this.smoothTo(this.current2, target, deltaTime, var24 ? 8.0F : 16.0F);
            boolean var29 = this.hideOnLyrics.isEnabled() && this.current2 > 0.02F;
            this.current3 = this.smoothTo(this.current3, var29 ? 0.0F : 1.0F, deltaTime, 12.0F);
            boolean var30 = (var17 || var18 || var19 || var20) && this.current3 > 0.02F;
            Color white = Color.WHITE;
            float width2 = 15.0F;
            float w = 12.0F;
            float var34 = 5.0F;
            int var35 = 0;
            if (var17) {
                Identifier identifier = UserAvatar.getIdentifier();
                float var37 = identifier != null ? 9.0F : Fonts.ICOMOON.getWidth("U", 7.5F);
                var34 += var37 + 2.5F + this.getSfMediumFont().getWidth(text, 6.5F);
                var35++;
            }

            if (var18) {
                if (var35++ > 0) {
                    var34 += 11.0F;
                }

                var34 += Fonts.ICOMOON.getWidth("W", 7.5F) + 2.5F + this.getSfMediumFont().getWidth(text2, 6.5F);
            }

            if (var19) {
                if (var35++ > 0) {
                    var34 += 11.0F;
                }

                var34 += Fonts.ICOMOON.getWidth("y", 7.5F) + 2.5F + this.fpsNumber.id_2738(6.5F);
            }

            if (var20) {
                if (var35 > 0) {
                    var34 += 11.0F;
                }

                var34 += Fonts.ICON_DESHUX_FONT.getWidth("i", 7.5F) + 2.5F + this.getSfMediumFont().getWidth(text3, 6.5F);
            }

            var34 += (var35 > 0 ? 5.0F : 0.0F) + 2.0F;
            float width = var34 * this.current3;
            this.current4 = this.smoothTo(this.current4, this.logoSide.isSelected("Right") ? 1.0F : 0.0F, deltaTime, 12.0F);
            float var54 = var12;
            float var38 = var30 ? var12 + width + 4.0F : var12;
            float x3 = var54 * (1.0F - this.current4) + var38 * this.current4;
            float var40 = var12 + width2 + 4.0F;
            float var41 = var12;
            float x = var40 * (1.0F - this.current4) + var41 * this.current4;
            this.addQuad(matrices, x3, y, width2, w);
            if (var30 && width > 4.0F) {
                float alpha = this.current3;
                MaskStack.drawGlass(matrices, x, y, width, 15.0F, alpha, 5.0F);
                MaskStack.drawRoundedRect(matrices, x, y, width, 15.0F, 5.0F, 0.18F, alpha);
                float y4 = y + 7.5F - 3.75F;
                float y2 = y + 7.5F - this.getSfMediumFont().id_2731(6.5F) / 2.0F - 0.7F;
                float x2 = x + 5.0F;
                int var47 = 0;
                if (var17) {
                    Identifier id = UserAvatar.getIdentifier();
                    if (id != null) {
                        AbstractTexture texture = mc.getTextureManager().getTexture(id);
                        if (texture != null) {
                            float var50 = 9.0F;
                            float y3 = y + 7.5F - var50 / 2.0F;
                            RenderHelpers.textureQuadRenderer.render(matrices, x2, y3, var50, var50, var50 / 2.0F, white, 0.0F, 0.0F, 1.0F, 1.0F, texture.getGlId());
                            x2 += var50 + 2.5F;
                        } else {
                            Fonts.ICOMOON.render(matrices, "U", x2, y4, 7.5F, ThemeColorUtil.getThemeColor(Math.round(255.0F * alpha)), ThemeColorUtil.getSecondaryAccentColor(Math.round(255.0F * alpha)), 1.1F);
                            x2 += Fonts.ICOMOON.getWidth("U", 7.5F) + 2.5F;
                        }
                    } else {
                        Fonts.ICOMOON.render(matrices, "U", x2, y4, 7.5F, ThemeColorUtil.getThemeColor(Math.round(255.0F * alpha)), ThemeColorUtil.getSecondaryAccentColor(Math.round(255.0F * alpha)), 1.1F);
                        x2 += Fonts.ICOMOON.getWidth("U", 7.5F) + 2.5F;
                    }

                    this.getSfMediumFont().draw(matrices, text, x2, y2, 6.5F, MaskStack.whiteWithAlpha(alpha), 0.0F);
                    x2 += this.getSfMediumFont().getWidth(text, 6.5F);
                    var47++;
                }

                if (var18) {
                    if (var47++ > 0) {
                        this.drawRoundedRect(matrices, x2 + 5.0F, y, 1.0F, 8.0F, 15.0F, alpha);
                        x2 += 11.0F;
                    }

                    Fonts.ICOMOON.render(matrices, "W", x2, y4, 7.5F, ThemeColorUtil.getThemeColor(Math.round(255.0F * alpha)), ThemeColorUtil.getSecondaryAccentColor(Math.round(255.0F * alpha)), 1.1F);
                    x2 += Fonts.ICOMOON.getWidth("W", 7.5F) + 2.5F;
                    this.getSfMediumFont().draw(matrices, text2, x2, y2, 6.5F, MaskStack.whiteWithAlpha(alpha), 0.0F);
                    x2 += this.getSfMediumFont().getWidth(text2, 6.5F);
                }

                if (var19) {
                    if (var47++ > 0) {
                        this.drawRoundedRect(matrices, x2 + 5.0F, y, 1.0F, 8.0F, 15.0F, alpha);
                        x2 += 11.0F;
                    }

                    Fonts.ICOMOON.render(matrices, "y", x2, y4, 7.5F, ThemeColorUtil.getThemeColor(Math.round(255.0F * alpha)), ThemeColorUtil.getSecondaryAccentColor(Math.round(255.0F * alpha)), 1.1F);
                    x2 += Fonts.ICOMOON.getWidth("y", 7.5F) + 2.5F;
                    this.fpsNumber.render(matrices, x2, y2, 6.5F, MaskStack.whiteWithAlpha(alpha));
                    x2 += this.fpsNumber.id_2738(6.5F);
                }

                if (var20) {
                    if (var47 > 0) {
                        this.drawRoundedRect(matrices, x2 + 5.0F, y, 1.0F, 8.0F, 15.0F, alpha);
                        x2 += 11.0F;
                    }

                    Fonts.ICON_DESHUX_FONT.draw(matrices, "i", x2, y4 + 0.3F, 7.5F, ThemeColorUtil.getThemeColor(Math.round(255.0F * alpha)), 0.0F);
                    x2 += Fonts.ICON_DESHUX_FONT.getWidth("i", 7.5F) + 2.5F;
                    this.getSfMediumFont().draw(matrices, text3, x2, y2, 6.5F, MaskStack.whiteWithAlpha(alpha), 0.0F);
                }
            }

            float x2 = var30 ? x + width + 4.0F : x3 + width2 + 4.0F;
            float var56 = 180.0F;
            float width3 = var56 * this.current2;
            if (this.current2 > 0.02F) {
                this.drawMusicTracker(matrices, x2, y, width3, 15.0F, 5.0F, 6.5F, 1.0F, 8.0F, 5.0F, white, musicTracker, lyricsParser, var24, this.current2);
            }

            float width4 = width2 + (var30 ? 4.0F + width : 0.0F) + (this.current2 > 0.02F ? 4.0F + width3 : 0.0F);
            this.getDraggable().setWidth(width4);
            this.getDraggable().setHeight(15.0F);
        }
    }

    private void drawRoundedRect(MatrixStack matrices, float x, float y2, float width, float height, float height2, float alpha) {
        float y = y2 + (height2 - height) / 2.0F;
        RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x, y, width, height, 0.5F, new Color(255, 255, 255, Math.round(45.0F * alpha)));
    }

    private void id_4755(Float v) {
        this.getDraggable().setScale(v);
        DraggableManager.getInstance().save();
    }

    private void addQuad(MatrixStack matrices, float x, float y, float width, float w) {
        MaskStack.drawGlass(matrices, x, y, width, width, 1.0F, 5.0F);
        MaskStack.drawRoundedRect(matrices, x, y, width, width, 5.0F, 0.18F, 1.0F);
        float x2 = x + (width - w) / 2.0F;
        float y2 = y + (width - w) / 2.0F;
        int var8 = (int)(System.currentTimeMillis() / 25L % 120L);
        Identifier id = Identifier.of("moondlc", String.format("textures/images/logo_anim/frame_%03d.png", var8));
        if (mc.getResourceManager().getResource(id).isEmpty()) {
            Matrix4f m = matrices.peek().getPositionMatrix();
            int accent = ThemeColorUtil.getThemeColor(255).getRGB();
            float r = w * 0.5F;
            us.movy.moondlc.RenderFallback.fillRoundedRect(m, x2, y2, w, w, r, r, r, r, accent);
            us.movy.moondlc.RenderFallback.fillRoundedRect(m, x2 + w * 0.28F, y2 + w * 0.08F, w * 0.72F, w * 0.72F, r, r, r, r, 0xFF1A1E2B);
            return;
        }
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
        RenderSystem.setShaderTexture(0, id);
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        int argb = Color.WHITE.getRGB();
        buffer.vertex(matrix, x2, y2, 0.0F).texture(0.0F, 0.0F).color(argb);
        buffer.vertex(matrix, x2, y2 + w, 0.0F).texture(0.0F, 1.0F).color(argb);
        buffer.vertex(matrix, x2 + w, y2 + w, 0.0F).texture(1.0F, 1.0F).color(argb);
        buffer.vertex(matrix, x2 + w, y2, 0.0F).texture(1.0F, 0.0F).color(argb);
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        RenderSystem.disableBlend();
    }

    private void drawRoundedRect(MatrixStack matrices, float var2, float y2, float height3, boolean var5, float scale) {
        float width = 1.3F;
        float var8 = 1.1F;
        float var9 = height3 * 0.45F;
        float height2 = 2.0F;
        long now = System.currentTimeMillis();
        Color themeColor = ThemeColorUtil.getThemeColor(Math.round(255.0F * scale));
        Color color2 = ThemeColorUtil.getSecondaryAccentColor(Math.round(255.0F * scale));

        for (int i = 0; i < 3; i++) {
            float x = var2 + i * (width + var8);
            float height;
            if (var5) {
                float var18 = (float)Math.sin(now * 0.008 + i * 1.6);
                float var19 = (float)Math.cos(now * 0.005 + i * 2.1);
                float var20 = (var18 * 0.5F + 0.5F) * 0.6F + (var19 * 0.5F + 0.5F) * 0.4F;
                height = height2 + var20 * (var9 - height2);
            } else {
                height = height2;
            }

            float y = y2 + (height3 - height) / 2.0F;
            Color color = i == 1 ? color2 : themeColor;
            RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x, y, width, height, 0.6F, color);
        }
    }
}
