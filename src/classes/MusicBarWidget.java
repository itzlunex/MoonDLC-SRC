package us.m0vy.moondlc.m0vyguard;

import dev.redstones.mediaplayerinfo.IMediaSession;
import java.awt.Color;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.util.math.MatrixStack;
import us.movy.moondlc.Moondlc;

public class MusicBarWidget extends AbstractWidget {
    private final TimedAnimation timedAnimation = new TimedAnimation();
    private final TimedAnimation timedAnimation2 = new TimedAnimation();
    private final TimedAnimation timedAnimation3 = new TimedAnimation();
    private TrackInfo trackInfo;
    private long lastTime;
    private boolean id_5995;
    private float current2 = 0.0F;
    private final ModeWidgetSetting barLayout;
    private final ModeWidgetSetting progressBar;
    private final ModeWidgetSetting timeDisplay;
    private final SliderWidgetSetting widgetSize;

    @Override
    public String getName() {
        return "Moondlc MusicBar";
    }

    public MusicBarWidget() {
        super(0.0F, 7.0F);
        this.getDraggable().setWidth(138.0F);
        this.getDraggable().setHeight(70.0F);
        this.timedAnimation.setSpeedMs(150L);
        this.timedAnimation2.setSpeedMs(150L);
        this.timedAnimation3.setSpeedMs(150L);
        this.barLayout = new ModeWidgetSetting("Bar Layout", List.of("Bottom", "Compact"), "Bottom");
        this.progressBar = new ModeWidgetSetting("Progress Bar", List.of("Enabled", "Disabled"), "Enabled");
        this.timeDisplay = new ModeWidgetSetting("Time Display", List.of("Enabled", "Disabled"), "Enabled");
        this.widgetSize = new SliderWidgetSetting("Widget Size", 0.6F, 1.5F, 0.05F, this.getDraggable().getScale(), "%.1f");
        this.widgetSize.onChange(v -> this.id_6000((Float)v));
        this.addSetting(this.barLayout);
        this.addSetting(this.progressBar);
        this.addSetting(this.timeDisplay);
        this.addSetting(this.widgetSize);
        KeyInputHandlers.getInstance().computeHandlerSubscription(new PrioritizedHandler(v -> this.id_6001((KeyInputEvent)v)));
    }

    private void id_6002(TrackInfo trackInfo2) {
        boolean playing = trackInfo2.mediaSession.getMedia().isPlaying();
        trackInfo2.mediaSession.playPause();
        this.lastTime = System.currentTimeMillis();
        this.id_5995 = !playing;
    }

    private boolean isHovered(double var1, double var3, float var5, float var6, float var7, float var8) {
        return var1 >= var5 && var1 <= var5 + var7 && var3 >= var6 && var3 <= var6 + var8;
    }

    private void drawRoundedRect(MatrixStack matrices, TrackInfo trackInfo, float x, float y, float scale2) {
        AbstractTexture abstractTexture = trackInfo.getAbstractTexture();
        if (abstractTexture != null) {
            RenderHelpers.textureQuadRenderer.render(matrices, x, y, 38.0F, 38.0F, 5.0F, new Color(255, 255, 255, Math.round(255.0F * scale2)), 0.0F, 0.0F, 1.0F, 1.0F, abstractTexture.getGlId());
        } else {
            Color themeColor = ThemeColorUtil.getThemeColor();
            RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x, y, 38.0F, 38.0F, 5.0F, new Color(themeColor.getRed(), themeColor.getGreen(), themeColor.getBlue(), Math.round(42.0F * scale2)));
        }
    }

    @Override
    public void render(MatrixStack matrices) {
        TrackInfo trackInfo = null;
        MusicTracker musicTracker = Moondlc.getInstance().getMusicTracker();
        if (musicTracker != null && musicTracker.hasSession()) {
            IMediaSession mediaSession = musicTracker.getFirst();
            if (mediaSession != null) {
                trackInfo = new TrackInfo();
                trackInfo.title = mediaSession.getMedia().getTitle();
                trackInfo.artist = mediaSession.getMedia().getArtist();
                trackInfo.mediaSession = mediaSession;
            }
        }

        if (trackInfo == null && this.isChatOpen()) {
            trackInfo = new TrackInfo();
            trackInfo.title = "Not Playing";
            trackInfo.artist = "No Track Info";
        }

        boolean chatOpen = trackInfo != null;
        float deltaTime = this.getDeltaTime();
        float scale2 = this.computeCurrent(chatOpen, deltaTime);
        if (chatOpen) {
            this.trackInfo = trackInfo;
        } else if (!this.isShown()) {
            this.trackInfo = null;
            return;
        }

        TrackInfo trackInfo2 = chatOpen ? trackInfo : this.trackInfo;
        if (trackInfo2 != null) {
            double var8 = mc.mouse.getX() * mc.getWindow().getScaledWidth() / mc.getWindow().getWidth();
            double var10 = mc.mouse.getY() * mc.getWindow().getScaledHeight() / mc.getWindow().getHeight();
            float scale = this.getDraggable().getScale();
            double var13 = var8;
            double var15 = var10;
            if (scale != 0.0F) {
                var13 = this.getDraggable().getX() + (var8 - this.getDraggable().getX()) / scale;
                var15 = this.getDraggable().getY() + (var10 - this.getDraggable().getY()) / scale;
            }

            float x2 = Math.max(0.0F, this.roundToHalf(this.getDraggable().getX()));
            float y = this.roundToHalf(this.getDraggable().getY());
            if (y < 0.0F) {
                y = 7.0F;
            }

            this.current2 = this.smoothTo(this.current2, this.barLayout.isSelected("Compact") ? 1.0F : 0.0F, deltaTime, 12.0F);
            float height = 70.0F * (1.0F - this.current2) + 54.0F * this.current2;
            matrices.push();
            float x = 0.92F + 0.08F * scale2;
            matrices.translate(x2 + 69.0F, y + height / 2.0F, 0.0F);
            matrices.scale(x, x, 1.0F);
            matrices.translate(-(x2 + 69.0F), -(y + height / 2.0F), 0.0F);
            MaskStack.drawGlass(matrices, x2, y, 138.0F, height, scale2, 8.0F);
            MaskStack.drawRoundedRect(matrices, x2, y, 138.0F, height, 8.0F, 0.2F, scale2);
            this.drawRoundedRect(matrices, trackInfo2, x2 + 6.5F, y + 6.5F, scale2);
            this.drawTrackInfo(matrices, trackInfo2, x2, y, scale2);
            this.drawTrackInfo(matrices, trackInfo2, x2, y, var13, var15, scale2);
            this.id_6009(matrices, trackInfo2, x2, y, scale2);
            matrices.pop();
            this.getDraggable().setWidth(138.0F);
            this.getDraggable().setHeight(height);
        }
    }

    private void id_6000(Float v) {
        this.getDraggable().setScale(v);
        DraggableManager.getInstance().save();
    }

    private void id_6009(MatrixStack matrices, TrackInfo trackInfo, float x2, float y2, float scale2) {
        boolean enabled = this.progressBar.isSelected("Enabled");
        boolean enabled2 = this.timeDisplay.isSelected("Enabled");
        if (enabled || enabled2) {
            long var8 = trackInfo.mediaSession != null ? trackInfo.mediaSession.getMedia().getPosition() : 0L;
            long var10 = trackInfo.mediaSession != null ? trackInfo.mediaSession.getMedia().getDuration() : 0L;
            float var12 = var10 > 0L ? Math.max(0.0F, Math.min(1.0F, (float)var8 / (float)var10)) : 0.0F;
            float var13 = x2 + 10.0F;
            float var14 = 118.0F;
            float var15 = y2 + 62.5F;
            float var16 = x2 + 49.0F;
            float var17 = 79.0F;
            float var18 = y2 + 44.0F;
            float x = var13 * (1.0F - this.current2) + var16 * this.current2;
            float width = var14 * (1.0F - this.current2) + var17 * this.current2;
            float y = var15 * (1.0F - this.current2) + var18 * this.current2;
            if (enabled2 && this.current2 < 0.5F) {
                float var22 = scale2 * (1.0F - this.current2 * 2.0F);
                this.getSfSemiboldFont().draw(matrices, this.formatTime(var8), x, y2 + 54.5F, 5.8F, ThemeColorUtil.getThemeColor(Math.round(230.0F * var22)), 0.0F);
                String text = this.formatTime(var10);
                this.getSfSemiboldFont().draw(matrices, text, x + width - this.getSfSemiboldFont().getWidth(text, 5.8F), y2 + 54.5F, 5.8F, ThemeColorUtil.getThemeColor(Math.round(170.0F * var22)), 0.0F);
            }

            if (enabled) {
                Color themeColor = ThemeColorUtil.getThemeColor();
                RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x, y, width, 2.4F, 1.2F, new Color(themeColor.getRed(), themeColor.getGreen(), themeColor.getBlue(), Math.round(56.0F * scale2)));
                RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x, y, width * var12, 2.4F, 1.2F, ThemeColorUtil.getThemeColor(Math.round(245.0F * scale2)));
            }
        }
    }

    private String formatTime(long var1) {
        long var3 = var1 % 3600L;
        long var5 = var3 / 60L;
        long var7 = var3 % 60L;
        return String.format("%d:%02d", var5, var7);
    }

    private void drawTrackInfo(MatrixStack matrices, TrackInfo trackInfo, float x2, float y, double var5, double var7, float scale2) {
        BasicFont icomoonFont = Fonts.ICOMOON_FONT;
        boolean var11 = trackInfo.mediaSession != null && trackInfo.mediaSession.getMedia().isPlaying();
        boolean var12 = System.currentTimeMillis() - this.lastTime < 1500L ? this.id_5995 : var11;
        float x5 = x2 + 49.0F + 39.5F;
        float x = x5 - 18.0F;
        float x3 = x5;
        float x4 = x5 + 18.0F;
        float var17 = 7.0F;
        float var18 = y + 38.0F * (1.0F - this.current2) + 32.0F * this.current2;
        this.timedAnimation3.JesusModule(this.isHovered(var5, var7, x - var17, var18 - var17, var17 * 2.0F, var17 * 2.0F) ? 1.0F : 0.0F, 150L, EasingFunction.SINE_OUT);
        this.timedAnimation.JesusModule(this.isHovered(var5, var7, x3 - var17, var18 - var17, var17 * 2.0F, var17 * 2.0F) ? 1.0F : 0.0F, 150L, EasingFunction.SINE_OUT);
        this.timedAnimation2.JesusModule(this.isHovered(var5, var7, x4 - var17, var18 - var17, var17 * 2.0F, var17 * 2.0F) ? 1.0F : 0.0F, 150L, EasingFunction.SINE_OUT);
        this.timedAnimation3.update();
        this.timedAnimation.update();
        this.timedAnimation2.update();
        this.render(matrices, icomoonFont, "K", x, var18, 8.0F + (float)this.timedAnimation3.getValue(), scale2, 0.82F + 0.18F * (float)this.timedAnimation3.getValue());
        this.render(matrices, icomoonFont, var12 ? "O" : "I", x3, var18, 10.0F + (float)this.timedAnimation.getValue(), scale2, 0.92F + 0.08F * (float)this.timedAnimation.getValue());
        this.render(matrices, icomoonFont, "L", x4, var18, 8.0F + (float)this.timedAnimation2.getValue(), scale2, 0.82F + 0.18F * (float)this.timedAnimation2.getValue());
    }

    private void id_3802() {
        HUDModule hudModule = HUDModule.getInstance();
        if (hudModule != null && hudModule.isEnabled() && hudModule.id_4110() && this.isWidgetEnabled()) {
            TrackInfo trackInfo = null;
            MusicTracker musicTracker = Moondlc.getInstance().getMusicTracker();
            if (musicTracker != null && musicTracker.hasSession()) {
                IMediaSession mediaSession = musicTracker.getFirst();
                if (mediaSession != null) {
                    trackInfo = new TrackInfo();
                    trackInfo.title = mediaSession.getMedia().getTitle();
                    trackInfo.artist = mediaSession.getMedia().getArtist();
                    trackInfo.mediaSession = mediaSession;
                }
            }

            if (trackInfo != null && trackInfo.mediaSession != null) {
                TrackInfo trackInfo2 = trackInfo;
                double var5 = mc.mouse.getX() * mc.getWindow().getScaledWidth() / mc.getWindow().getWidth();
                double var7 = mc.mouse.getY() * mc.getWindow().getScaledHeight() / mc.getWindow().getHeight();
                float scale = this.getDraggable().getScale();
                double var10 = var5;
                double var12 = var7;
                if (scale != 0.0F) {
                    var10 = this.getDraggable().getX() + (var5 - this.getDraggable().getX()) / scale;
                    var12 = this.getDraggable().getY() + (var7 - this.getDraggable().getY()) / scale;
                }

                float x = Math.max(0.0F, this.getDraggable().getX());
                float var15 = this.getDraggable().getY() < 0.0F ? 7.0F : this.getDraggable().getY();
                float var16 = x + 49.0F + 39.5F;
                float var17 = var16 - 18.0F;
                float var18 = var16;
                float var19 = var16 + 18.0F;
                float var20 = 7.0F;
                float var21 = var15 + 40.0F * (1.0F - this.current2) + 33.0F * this.current2;
                if (this.isHovered(var10, var12, var17 - var20, var21 - var20, var20 * 2.0F, var20 * 2.0F)) {
                    CompletableFuture.runAsync(() -> MusicBarWidget.previous(trackInfo2));
                } else if (this.isHovered(var10, var12, var18 - var20, var21 - var20, var20 * 2.0F, var20 * 2.0F)) {
                    CompletableFuture.runAsync(() -> this.id_6002(trackInfo2));
                    if (System.currentTimeMillis() - this.lastTime > 1500L) {
                        this.id_5995 = !trackInfo2.mediaSession.getMedia().isPlaying();
                        this.lastTime = System.currentTimeMillis();
                    } else {
                        this.id_5995 = !this.id_5995;
                    }
                } else if (this.isHovered(var10, var12, var19 - var20, var21 - var20, var20 * 2.0F, var20 * 2.0F)) {
                    CompletableFuture.runAsync(() -> MusicBarWidget.id_1750(trackInfo2));
                }
            }
        }
    }

    private static void previous(TrackInfo trackInfo2) {
        trackInfo2.mediaSession.previous();
    }

    private void id_6001(KeyInputEvent v) {
        if (v.mouse() && v.action() == 1 && v.key() == 0) {
            this.id_3802();
        }
    }

    private void drawTrackInfo(MatrixStack matrices, TrackInfo trackInfo, float x2, float y3, float alpha) {
        BasicFont sfMediumFont = Fonts.SF_MEDIUM_FONT;
        BasicFont sfSemiboldFont = Fonts.SF_SEMIBOLD_FONT;
        float var8 = 79.0F;
        String text = trackInfo.title == null ? "Oczekiwanie..." : trackInfo.title;
        String text2 = trackInfo.artist == null ? "" : trackInfo.artist;
        float y = y3 + 10.0F * (1.0F - this.current2) + 8.0F * this.current2;
        sfMediumFont.draw(matrices, this.trimToWidth(sfMediumFont, text, 7.6F, var8), x2 + 49.0F, y, 7.6F, MaskStack.whiteWithAlpha(alpha), 0.0F);
        if (!text2.isEmpty()) {
            float y2 = y3 + 22.0F * (1.0F - this.current2) + 18.0F * this.current2;
            sfSemiboldFont.draw(matrices, this.trimToWidth(sfSemiboldFont, text2, 6.2F, var8), x2 + 49.0F, y2, 6.2F, MaskStack.createColor(0.86F * alpha), 0.0F);
        }
    }

    private static void id_1750(TrackInfo trackInfo2) {
        trackInfo2.mediaSession.next();
    }

    private void render(MatrixStack matrices, BasicFont icomoonFont, String text, float x, float var5, float size, float scale2, float var8) {
        icomoonFont.render(matrices, text, x, var5 - size / 2.0F + 0.75F, size, new Color(255, 255, 255, Math.round(255.0F * scale2 * var8)), 0.0F);
    }
}
