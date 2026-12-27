package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import net.minecraft.world.World;
import net.minecraft.client.util.math.MatrixStack;

public class CoordinatesWidget extends AbstractWidget {
    private final ModeWidgetSetting netherCoords = new ModeWidgetSetting("Nether Coords", List.of("Enabled", "Disabled"), "Disabled");
    private final SliderWidgetSetting widgetSize = new SliderWidgetSetting("Widget Size", 0.6F, 1.5F, 0.05F, this.getDraggable().getScale(), "%.1f");

    @Override
    public String getName() {
        return "Moondlc XYZ";
    }

    public CoordinatesWidget() {
        super(30.0F, 120.0F);
        this.widgetSize.onChange(v -> this.id_8780((Float)v));
        this.addSetting(this.netherCoords);
        this.addSetting(this.widgetSize);
    }

    @Override
    public void render(MatrixStack matrices) {
        if (mc.player != null && mc.world != null) {
            float deltaTime = this.getDeltaTime();
            float scale = this.computeCurrent(true, deltaTime);
            if (this.isShown()) {
                String x = String.valueOf((int)Math.floor(mc.player.getX()));
                String y = String.valueOf((int)Math.floor(mc.player.getY()));
                String z = String.valueOf((int)Math.floor(mc.player.getZ()));
                boolean enabled = this.netherCoords.isSelected("Enabled");
                boolean var8 = mc.world.getRegistryKey() == World.NETHER;
                int var9 = var8 ? (int)Math.floor(mc.player.getX() * 8.0) : (int)Math.floor(mc.player.getX() / 8.0);
                int var10 = var8 ? (int)Math.floor(mc.player.getZ() * 8.0) : (int)Math.floor(mc.player.getZ() / 8.0);
                String text = enabled ? String.format(" [%s %d, %d]", var8 ? "OW:" : "N:", var9, var10) : "";
                float var12 = enabled ? this.getSfMediumFont().getWidth(text, 7.0F) : 0.0F;
                float width2 = 31.0F + this.getEntryWidth("x", x) + 4.0F + this.getEntryWidth("y", y) + 4.0F + this.getEntryWidth("z", z) + (enabled ? var12 + 3.0F : 0.0F);
                float x3 = this.roundToHalf(this.getDraggable().getX());
                float y2 = this.roundToHalf(this.getDraggable().getY());
                matrices.push();
                float x2 = 0.92F + 0.08F * scale;
                matrices.translate(x3 + width2 / 2.0F, y2 + 10.0F, 0.0F);
                matrices.scale(x2, x2, 1.0F);
                matrices.translate(-(x3 + width2 / 2.0F), -(y2 + 10.0F), 0.0F);
                MaskStack.drawGlass(matrices, x3, y2, width2, 20.0F, scale, 8.0F);
                MaskStack.drawRoundedRect(matrices, x3, y2, width2, 20.0F, 8.0F, 0.22F, scale);
                BasicFont iconDeshuxFont = Fonts.ICON_DESHUX_FONT;
                float width = iconDeshuxFont.getWidth("q", 11.0F);
                iconDeshuxFont.draw(matrices, "q", x3 + 7.0F + 5.5F - width / 2.0F, y2 + 10.0F - 5.5F + 0.9F, 11.0F, ThemeColorUtil.getThemeColor(Math.round(255.0F * scale)), 0.0F);
                float x4 = x3 + 7.0F + 11.0F + 6.0F;
                x4 = this.drawEntry(matrices, x4, y2, "x", x, scale) + 4.0F;
                x4 = this.drawEntry(matrices, x4, y2, "y", y, scale) + 4.0F;
                x4 = this.drawEntry(matrices, x4, y2, "z", z, scale);
                if (enabled) {
                    float y3 = y2 + 10.0F - 4.2000003F;
                    this.getSfMediumFont().draw(matrices, text, x4 + 2.0F, y3, 7.0F, ThemeColorUtil.getThemeColor(Math.round(220.0F * scale)), 0.0F);
                }

                matrices.pop();
                this.getDraggable().setWidth(width2);
                this.getDraggable().setHeight(20.0F);
            }
        }
    }

    private void id_8780(Float v) {
        this.getDraggable().setScale(v);
        DraggableManager.getInstance().save();
    }

    private float getEntryWidth(String text, String text2) {
        BasicFont sfMediumFont = this.getSfMediumFont();
        return sfMediumFont.getWidth(text, 7.8F) + 3.0F + sfMediumFont.getWidth(text2, 7.8F);
    }

    private float drawEntry(MatrixStack matrices, float x, float y2, String text, String text2, float alpha) {
        BasicFont sfMediumFont = this.getSfMediumFont();
        float y = y2 + 10.0F - 4.6800003F;
        sfMediumFont.draw(matrices, text, x, y, 7.8F, ThemeColorUtil.getThemeColor(Math.round(255.0F * alpha)), 0.0F);
        float width = sfMediumFont.getWidth(text, 7.8F);
        sfMediumFont.draw(matrices, text2, x + width + 3.0F, y, 7.8F, MaskStack.whiteWithAlpha(alpha), 0.0F);
        return x + width + 3.0F + sfMediumFont.getWidth(text2, 7.8F);
    }
}
