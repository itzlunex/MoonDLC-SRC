package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.util.math.MatrixStack;

public class ArmorWidget extends AbstractWidget {
    private final List list = new ArrayList();
    private final ModeWidgetSetting orientation = new ModeWidgetSetting("Orientation", List.of("Horizontal", "Vertical"), "Horizontal");
    private final ModeWidgetSetting durability = new ModeWidgetSetting("Durability", List.of("Percent", "Bar", "None"), "Percent");
    private final ModeWidgetSetting showOffhand = new ModeWidgetSetting("Show Offhand", List.of("Enabled", "Disabled"), "Disabled");
    private final SliderWidgetSetting widgetSize = new SliderWidgetSetting("Widget Size", 0.6F, 1.5F, 0.05F, this.getDraggable().getScale(), "%.1f");

    @Override
    public String getName() {
        return "Moondlc Armor";
    }

    public ArmorWidget() {
        super(260.0F, 210.0F);
        this.widgetSize.onChange(v -> this.id_2858((Float)v));
        this.addSetting(this.orientation);
        this.addSetting(this.durability);
        this.addSetting(this.showOffhand);
        this.addSetting(this.widgetSize);
    }

    private float id_9187(ItemStack item) {
        if (!item.isEmpty() && item.isDamageable() && item.getMaxDamage() > 0) {
            return Math.max(0.0F, Math.min(1.0F, (float)(item.getMaxDamage() - item.getDamage()) / item.getMaxDamage()));
        } else {
            return item.isEmpty() ? 0.0F : 1.0F;
        }
    }

    private void id_8450(WidgetDrawContext context2) {
        if (mc.player != null) {
            float deltaTime = this.getDeltaTime();
            boolean var3 = mc.currentScreen instanceof ChatScreen;
            List list = this.id_2028(var3);
            boolean chatOpen = !list.isEmpty();
            float scale = this.computeCurrent(chatOpen, deltaTime);
            if (chatOpen) {
                this.id_1326(list, this.list);
            } else if (!this.isShown()) {
                this.list.clear();
                return;
            }

            List list2 = chatOpen ? list : this.list;
            int list2Count = Math.max(1, list2.size());
            MatrixStack matrices = context2.matrixStack();
            DrawContext context = context2.context();
            float x2 = this.roundToHalf(this.getDraggable().getX());
            float y = this.roundToHalf(this.getDraggable().getY());
            boolean vertical = this.orientation.isSelected("Vertical");
            float width = vertical ? 24.0F : 8.0F + list2Count * 16.0F + (list2Count - 1.0F) * 4.0F;
            float height = vertical ? 8.0F + list2Count * 16.0F + (list2Count - 1.0F) * 4.0F : 24.0F;
            matrices.push();
            float x = 0.88F + 0.12F * scale;
            matrices.translate(x2 + width / 2.0F, y + height / 2.0F, 0.0F);
            matrices.scale(x, x, 1.0F);
            matrices.translate(-(x2 + width / 2.0F), -(y + height / 2.0F), 0.0F);
            MaskStack.drawGlass(matrices, x2, y, width, height, scale, 7.0F);
            MaskStack.drawRoundedRect(matrices, x2, y, width, height, 7.0F, 0.3F, scale);

            for (int i = 0; i < list2Count; i++) {
                ItemStack item = i < list2.size() ? (ItemStack)list2.get(i) : ItemStack.EMPTY;
                float x4 = vertical ? x2 + 4.0F : x2 + 4.0F + i * 20.0F;
                float y3 = vertical ? y + 4.0F + i * 20.0F : y + 4.0F;
                float x5 = x4 + 8.0F;
                float var22 = y3 + 8.0F - 0.55F;
                this.drawRoundedRect(matrices, x4, y3, scale);
                this.drawItem(context, item, x5 - 6.5F, var22 - 6.5F, 13.0F, scale);
                if (!item.isEmpty() && item.isDamageable() && item.getMaxDamage() > 0) {
                    float var23 = this.id_9187(item);
                    if (this.durability.isSelected("Percent")) {
                        int var24 = Math.round(var23 * 100.0F);
                        String text = var24 + "%";
                        float size = 5.0F;
                        float y2 = var22 - size / 2.0F;
                        Fonts.SF_REGULAR.render(matrices, text, x5 + 0.5F, y2 + 0.5F, size, new Color(0, 0, 0, Math.round(200.0F * scale)));
                        Fonts.SF_REGULAR.render(matrices, text, x5, y2, size, MaskStack.whiteWithAlpha(scale));
                    } else if (this.durability.isSelected("Bar")) {
                        float width2 = 14.0F;
                        float height2 = 1.5F;
                        float x3 = x4 + 1.0F;
                        float y2 = y3 + 16.0F - 2.5F;
                        RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x3, y2, width2, height2, 0.5F, new Color(15, 15, 15, Math.round(180.0F * scale)));
                        int var28 = MathHelper.hsvToRgb(var23 / 3.0F, 1.0F, 1.0F);
                        RenderHelpers.ARC_RENDERER
                            .drawRoundedRect(
                                matrices,
                                x3,
                                y2,
                                width2 * var23,
                                height2,
                                0.5F,
                                new Color(var28 >> 16 & 0xFF, var28 >> 8 & 0xFF, var28 & 0xFF, Math.round(255.0F * scale))
                            );
                    }
                }
            }

            matrices.pop();
            this.getDraggable().setWidth(width);
            this.getDraggable().setHeight(height);
        }
    }

    private void drawItem(DrawContext context, ItemStack item, float x, float y, float var5, float alpha) {
        if (!item.isEmpty()) {
            MatrixStack matrices = context.getMatrices();
            matrices.push();
            matrices.translate(x, y, 0.0F);
            matrices.scale(var5 / 16.0F, var5 / 16.0F, 1.0F);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, alpha);
            context.drawItem(item, 0, 0);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            matrices.pop();
        }
    }

    @Override
    public void render(MatrixStack matrices) {
    }

    @Override
    public void render(WidgetDrawContext context) {
        this.drawAction(context.matrixStack(), () -> this.id_5474(context));
    }

    private void id_2858(Float v) {
        this.getDraggable().setScale(v);
        DraggableManager.getInstance().save();
    }

    private List id_2028(boolean var1) {
        ArrayList list = new ArrayList();
        DefaultedList armor = mc.player.getInventory().armor;
        boolean var4 = false;

        for (int index = armor.size() - 1; index >= 0; index--) {
            ItemStack armor2 = (ItemStack)armor.get(index);
            list.add(armor2);
            if (!armor2.isEmpty()) {
                var4 = true;
            }
        }

        if (this.showOffhand.isSelected("Enabled")) {
            ItemStack offHandStack = mc.player.getOffHandStack();
            list.add(offHandStack);
            if (!offHandStack.isEmpty()) {
                var4 = true;
            }
        }

        int var8 = this.showOffhand.isSelected("Enabled") ? 5 : 4;

        while (var1 && list.size() < var8) {
            list.add(ItemStack.EMPTY);
        }

        return !var4 && !var1 ? List.of() : list;
    }

    private void id_5474(WidgetDrawContext context) {
        this.id_8450(context);
    }

    private void drawRoundedRect(MatrixStack matrices, float x, float y, float scale) {
        Color themeColor = ThemeColorUtil.getThemeColor();
        RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x, y, 16.0F, 16.0F, 5.0F, new Color(themeColor.getRed(), themeColor.getGreen(), themeColor.getBlue(), Math.round(34.0F * scale)));
        RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x, y, 16.0F, 16.0F, 4.5F, new Color(0, 0, 0, Math.round(32.0F * scale)));
    }

    private void id_1326(List<ItemStack> stacks, List<ItemStack> list) {
        list.clear();

        for (ItemStack stack : stacks) {
            list.add(stack.copy());
        }
    }
}
