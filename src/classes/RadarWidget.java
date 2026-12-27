package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.client.util.math.MatrixStack;

public class RadarWidget extends AbstractWidget {
    private final ModeWidgetSetting showMobs = new ModeWidgetSetting("Show Mobs", List.of("Enabled", "Disabled"), "Disabled");
    private final SliderWidgetSetting range = new SliderWidgetSetting("Range", 20.0F, 80.0F, 5.0F, 47.0F, "%.0f m");
    private final SliderWidgetSetting widgetSize = new SliderWidgetSetting("Widget Size", 0.6F, 1.5F, 0.05F, this.getDraggable().getScale(), "%.1f");

    @Override
    public String getName() {
        return "Moondlc Radar";
    }

    public RadarWidget() {
        super(200.0F, 200.0F);
        this.widgetSize.onChange(v -> this.Cls_320((Float)v));
        this.addSetting(this.showMobs);
        this.addSetting(this.range);
        this.addSetting(this.widgetSize);
    }

    @Override
    public void render(MatrixStack matrices) {
        if (mc.player != null && mc.world != null) {
            float deltaTime = this.getDeltaTime();
            float scale = this.computeCurrent(true, deltaTime);
            if (this.isShown()) {
                float x2 = this.roundToHalf(this.getDraggable().getX());
                float y = this.roundToHalf(this.getDraggable().getY());
                float range = (Float)this.range.getValue();
                matrices.push();
                float x = 0.92F + 0.08F * scale;
                matrices.translate(x2 + 21.0F, y + 21.0F, 0.0F);
                matrices.scale(x, x, 1.0F);
                matrices.translate(-(x2 + 21.0F), -(y + 21.0F), 0.0F);
                MaskStack.drawGlass(matrices, x2, y, 42.0F, 42.0F, scale, 7.0F);
                MaskStack.drawRoundedRect(matrices, x2, y, 42.0F, 42.0F, 7.0F, 0.18F, scale);
                float var8 = x2 + 5.0F;
                float var9 = y + 5.0F;
                float var10 = var8 + 16.0F;
                float var11 = var9 + 16.0F;
                Color themeColor = ThemeColorUtil.getThemeColor();
                Color color = new Color(themeColor.getRed(), themeColor.getGreen(), themeColor.getBlue(), Math.round(58.0F * scale));
                RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, var10 - 0.2F, var9 + 2.0F, 0.4F, 28.0F, 0.0F, color);
                RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, var8 + 2.0F, var11 - 0.2F, 28.0F, 0.4F, 0.0F, color);
                RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, var10 - 1.0F, var11 - 1.0F, 2.0F, 2.0F, 1.0F, ThemeColorUtil.getThemeColor(Math.round(210.0F * scale)));
                float yaw = mc.player.getYaw();

                for (PlayerEntity player : mc.world.getPlayers()) {
                    if (player != mc.player) {
                        double var17 = player.getX() - mc.player.getX();
                        double var19 = player.getZ() - mc.player.getZ();
                        double var21 = Math.sqrt(var17 * var17 + var19 * var19);
                        if (!(var21 > range)) {
                            double var23 = Math.atan2(var19, var17) - Math.toRadians(yaw + 180.0F);
                            double var25 = var21 / range * 12.0;
                            float var27 = (float)(var10 + var25 * Math.cos(var23));
                            float var28 = (float)(var11 + var25 * Math.sin(var23));
                            Color color2 = this.computeColor(player, scale);
                            RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, var27 - 1.0F, var28 - 1.0F, 2.0F, 2.0F, 1.0F, color2);
                        }
                    }
                }

                if (this.showMobs.isSelected("Enabled")) {
                    for (Entity entity : mc.world.getEntities()) {
                        if (entity instanceof MobEntity mobEntity && mobEntity.isAlive()) {
                            double var18 = mobEntity.getX() - mc.player.getX();
                            double var20 = mobEntity.getZ() - mc.player.getZ();
                            double var22 = Math.sqrt(var18 * var18 + var20 * var20);
                            if (!(var22 > range)) {
                                double var24 = Math.atan2(var20, var18) - Math.toRadians(yaw + 180.0F);
                                double var26 = var22 / range * 12.0;
                                float var34 = (float)(var10 + var26 * Math.cos(var24));
                                float var35 = (float)(var11 + var26 * Math.sin(var24));
                                Color color2 = new Color(255, 170, 0, Math.round(200.0F * scale));
                                RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, var34 - 0.75F, var35 - 0.75F, 1.5F, 1.5F, 0.75F, color2);
                            }
                        }
                    }
                }

                matrices.pop();
                this.getDraggable().setWidth(42.0F);
                this.getDraggable().setHeight(42.0F);
            }
        }
    }

    private Color computeColor(PlayerEntity player, float scale) {
        if (TargetUtil.getEntity() == player) {
            return new Color(255, 82, 82, Math.round(255.0F * scale));
        } else {
            return FriendStorage.getInstance().contains(player.getName().getString())
                ? new Color(94, 255, 69, Math.round(255.0F * scale))
                : new Color(255, 255, 255, Math.round(235.0F * scale));
        }
    }

    private void Cls_320(Float v) {
        this.getDraggable().setScale(v);
        DraggableManager.getInstance().save();
    }
}
