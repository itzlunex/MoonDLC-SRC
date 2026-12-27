package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;

public class KeybindsWidget extends AbstractWidget {
    private final List list = new ArrayList();
    private final List list2 = new ArrayList();
    private float current2 = 1.0F;
    private float current3 = 1.0F;
    private boolean id_6740 = false;
    private int i = -1;
    private ItemStack empty = ItemStack.EMPTY;
    private final ModeWidgetSetting showHeader = new ModeWidgetSetting("Show Header", List.of("Enabled", "Disabled"), "Enabled");
    private final ModeWidgetSetting emotka = new ModeWidgetSetting("Emotka", List.of("Right", "Left"), "Right");
    private final ModeWidgetSetting interactive = new ModeWidgetSetting("Interactive", List.of("Enabled", "Disabled"), "Enabled");
    private final SliderWidgetSetting widgetSize = new SliderWidgetSetting("Widget Size", 0.6F, 1.5F, 0.05F, this.getDraggable().getScale(), "%.1f");

    @Override
    public String getName() {
        return "Moondlc Inventory";
    }

    public KeybindsWidget() {
        super(35.0F, 175.0F);
        this.widgetSize.onChange(v -> this.id_6743((Float)v));
        this.addSetting(this.showHeader);
        this.addSetting(this.emotka);
        this.addSetting(this.interactive);
        this.addSetting(this.widgetSize);
        KeyInputHandlers.getInstance().computeHandlerSubscription(new PrioritizedHandler(v -> this.handleInventoryClick((KeyInputEvent)v)));
    }

    private void handleInventoryClick(int key) {
        if (this.interactive.isSelected("Enabled") && this.isChatOpen() && mc.player != null && mc.interactionManager != null) {
            double mouseX2 = mc.mouse.getX() * mc.getWindow().getScaledWidth() / mc.getWindow().getWidth();
            double mouseY2 = mc.mouse.getY() * mc.getWindow().getScaledHeight() / mc.getWindow().getHeight();
            float scale = this.getDraggable().getScale();
            double mouseX = mouseX2;
            double mouseY = mouseY2;
            if (scale != 0.0F) {
                mouseX = this.getDraggable().getX() + (mouseX2 - this.getDraggable().getX()) / scale;
                mouseY = this.getDraggable().getY() + (mouseY2 - this.getDraggable().getY()) / scale;
            }

            float var11 = this.roundToHalf(this.getDraggable().getX());
            float var12 = this.roundToHalf(this.getDraggable().getY());
            float var13 = (var12 + 4.0F) * (1.0F - this.current2) + (var12 + 18.5F) * this.current2;

            for (int i = 0; i < 27; i++) {
                int var15 = i % 9;
                int var16 = i / 9;
                float x = var11 + 4.0F + var15 * 13.0F;
                float y = var13 + var16 * 13.0F;
                if (MouseSensitivityUtil.isHovered((float)mouseX, (float)mouseY, x, y, 13.0F, 13.0F)) {
                    ItemStack stack = mc.player.getInventory().getStack(9 + i);
                    if (key == 0 && !stack.isEmpty()) {
                        this.id_6740 = true;
                        this.i = i;
                        this.empty = stack.copy();
                    } else if (key == 1) {
                        int slotId = 9 + i;
                        mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, slotId, 1, SlotActionType.PICKUP, mc.player);
                    }

                    return;
                }
            }
        }
    }

    private void handleInventoryClick(KeyInputEvent v) {
        if (v.mouse() && (v.key() == 0 || v.key() == 1)) {
            if (v.action() == 1) {
                this.handleInventoryClick(v.key());
            } else if (v.action() == 0) {
                this.clickSlot(v.key());
            }
        }
    }

    private void id_2013() {
        this.list.clear();
        if (mc.player != null) {
            for (int i = 9; i < 36; i++) {
                this.list.add(mc.player.getInventory().getStack(i));
            }
        }
    }

    @Override
    public void render(WidgetDrawContext context) {
        this.drawAction(context.matrixStack(), () -> this.Cls_682(context));
    }

    @Override
    public void render(MatrixStack matrices) {
    }

    private boolean isChatOpen(List<ItemStack> list) {
        if (this.isChatOpen()) {
            return true;
        }

        for (ItemStack stack : list) {
            if (!stack.isEmpty()) {
                return true;
            }
        }

        return false;
    }

    private void id_6746(WidgetDrawContext context2) {
        this.id_2013();
        float deltaTime = this.getDeltaTime();
        boolean chatOpen = this.isChatOpen(this.list);
        float scale2 = this.computeCurrent(chatOpen, deltaTime);
        if (chatOpen) {
            this.id_6747(this.list, this.list2);
        } else if (!this.isShown()) {
            this.list2.clear();
            return;
        }

        List list = chatOpen ? this.list : this.list2;
        if (!list.isEmpty() || this.isChatOpen()) {
            this.current2 = this.smoothTo(this.current2, this.showHeader.isSelected("Enabled") ? 1.0F : 0.0F, deltaTime, 12.0F);
            this.current3 = this.smoothTo(this.current3, this.emotka.isSelected("Right") ? 1.0F : 0.0F, deltaTime, 12.0F);
            MatrixStack matrices = context2.matrixStack();
            DrawContext context = context2.context();
            float x2 = this.roundToHalf(this.getDraggable().getX());
            float y2 = this.roundToHalf(this.getDraggable().getY());
            float height = 39.0F;
            float height2 = (4.0F + height + 4.0F) * (1.0F - this.current2) + 60.0F * this.current2;
            float y = (y2 + 4.0F) * (1.0F - this.current2) + (y2 + 18.5F) * this.current2;
            double mouseX2 = mc.mouse.getX() * mc.getWindow().getScaledWidth() / mc.getWindow().getWidth();
            double mouseY2 = mc.mouse.getY() * mc.getWindow().getScaledHeight() / mc.getWindow().getHeight();
            float scale = this.getDraggable().getScale();
            double mouseX = mouseX2;
            double mouseY = mouseY2;
            if (scale != 0.0F) {
                mouseX = this.getDraggable().getX() + (mouseX2 - this.getDraggable().getX()) / scale;
                mouseY = this.getDraggable().getY() + (mouseY2 - this.getDraggable().getY()) / scale;
            }

            boolean var22 = this.interactive.isSelected("Enabled") && this.isChatOpen();
            boolean var23 = var22 && MouseSensitivityUtil.isHovered((float)mouseX, (float)mouseY, x2 + 4.0F, y, 117.0F, height);
            DraggableElement.dragBlocked = var23 || this.id_6740;
            matrices.push();
            float x = 0.92F + 0.08F * scale2;
            matrices.translate(x2 + 62.5F, y2 + height2 / 2.0F, 0.0F);
            matrices.scale(x, x, 1.0F);
            matrices.translate(-(x2 + 62.5F), -(y2 + height2 / 2.0F), 0.0F);
            MaskStack.drawGlass(matrices, x2, y2, 125.0F, height2, scale2, 6.0F);
            if (this.current2 > 0.02F) {
                float alpha = scale2 * this.current2;
                MaskStack.drawRoundedRect(matrices, x2, y2, 125.0F, 16.0F, MaskStack.vector4f, 0.36F, alpha);
                MaskStack.drawRoundedRect(matrices, x2 + 1.0F, y2 + 16.0F, 123.0F, alpha);
                MaskStack.render(matrices, x2, y2, 125.0F, "Inventory", "g", Fonts.ICON_DESHUX_FONT, alpha, this.current3);
            }

            float width = 117.0F;
            RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x2 + 4.0F, y, width, height, 2.5F, new Color(0, 0, 0, Math.round(75.0F * scale2)));
            Color color = new Color(0, 0, 0, Math.round(45.0F * scale2));

            for (int i = 1; i < 9; i++) {
                float x3 = x2 + 4.0F + i * 13.0F;
                RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x3, y, 0.75F, height, 0.0F, color);
            }

            for (int i = 1; i < 3; i++) {
                float y3 = y + i * 13.0F;
                RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x2 + 4.0F, y3, width, 0.75F, 0.0F, color);
            }

            for (int i = 0; i < 27; i++) {
                ItemStack item = i < list.size() ? (ItemStack)list.get(i) : ItemStack.EMPTY;
                int var29 = i % 9;
                int var30 = i / 9;
                float x3 = x2 + 4.0F + var29 * 13.0F;
                float y3 = y + var30 * 13.0F;
                boolean var33 = var22 && MouseSensitivityUtil.isHovered((float)mouseX, (float)mouseY, x3, y3, 13.0F, 13.0F);
                if (var33) {
                    RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x3, y3, 13.0F, 13.0F, 1.5F, ThemeColorUtil.getThemeColor(Math.round(55.0F * scale2)));
                }

                if (this.id_6740 && this.i == i) {
                    RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x3, y3, 13.0F, 13.0F, 1.5F, new Color(0, 0, 0, Math.round(110.0F * scale2)));
                    this.drawStack(context, item, x3 + 2.5F, y3 + 2.5F, scale2 * 0.35F);
                } else {
                    this.drawStack(context, item, x3 + 2.5F, y3 + 2.5F, scale2);
                }
            }

            if (this.id_6740 && !this.empty.isEmpty()) {
                this.drawStack(context, this.empty, (float)mouseX - 4.0F, (float)mouseY - 4.0F);
            }

            matrices.pop();
            this.getDraggable().setWidth(125.0F);
            this.getDraggable().setHeight(height2);
        }
    }

    private void Cls_682(WidgetDrawContext context) {
        this.id_6746(context);
    }

    private void id_6743(Float v) {
        this.getDraggable().setScale(v);
        DraggableManager.getInstance().save();
    }

    private void drawStack(DrawContext context, ItemStack item, float x, float y, float alpha) {
        if (!item.isEmpty()) {
            MatrixStack matrices = context.getMatrices();
            matrices.push();
            matrices.translate(x, y, 0.0F);
            matrices.scale(0.5F, 0.5F, 1.0F);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, alpha);
            context.drawItem(item, 0, 0);
            context.drawStackOverlay(mc.textRenderer, item, 0, 0);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            matrices.pop();
        }
    }

    private void clickSlot(int key) {
        if (key != 0 || !this.id_6740) {
            this.id_6740 = false;
            this.i = -1;
            this.empty = ItemStack.EMPTY;
        } else if (mc.player != null && mc.interactionManager != null) {
            double mouseX2 = mc.mouse.getX() * mc.getWindow().getScaledWidth() / mc.getWindow().getWidth();
            double mouseY2 = mc.mouse.getY() * mc.getWindow().getScaledHeight() / mc.getWindow().getHeight();
            float scale = this.getDraggable().getScale();
            double mouseX = mouseX2;
            double mouseY = mouseY2;
            if (scale != 0.0F) {
                mouseX = this.getDraggable().getX() + (mouseX2 - this.getDraggable().getX()) / scale;
                mouseY = this.getDraggable().getY() + (mouseY2 - this.getDraggable().getY()) / scale;
            }

            float var11 = this.roundToHalf(this.getDraggable().getX());
            float var12 = this.roundToHalf(this.getDraggable().getY());
            float var13 = (var12 + 4.0F) * (1.0F - this.current2) + (var12 + 18.5F) * this.current2;
            int i2 = -1;

            for (int i = 0; i < 27; i++) {
                int var16 = i % 9;
                int var17 = i / 9;
                float x = var11 + 4.0F + var16 * 13.0F;
                float y = var13 + var17 * 13.0F;
                if (MouseSensitivityUtil.isHovered((float)mouseX, (float)mouseY, x, y, 13.0F, 13.0F)) {
                    i2 = i;
                    break;
                }
            }

            if (i2 != -1 && i2 != this.i) {
                int slotId = 9 + this.i;
                int slotId2 = 9 + i2;
                mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, slotId, 0, SlotActionType.PICKUP, mc.player);
                mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, slotId2, 0, SlotActionType.PICKUP, mc.player);
                if (!mc.player.playerScreenHandler.getCursorStack().isEmpty()) {
                    mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, slotId, 0, SlotActionType.PICKUP, mc.player);
                }
            }

            this.id_6740 = false;
            this.i = -1;
            this.empty = ItemStack.EMPTY;
        } else {
            this.id_6740 = false;
            this.i = -1;
            this.empty = ItemStack.EMPTY;
        }
    }

    private void id_6747(List<ItemStack> list, List<ItemStack> list2) {
        list2.clear();

        for (ItemStack stack : list) {
            list2.add(stack.copy());
        }
    }

    private void drawStack(DrawContext context, ItemStack item, float x, float y) {
        if (!item.isEmpty()) {
            MatrixStack matrices = context.getMatrices();
            matrices.push();
            matrices.translate(x, y, 500.0F);
            matrices.scale(0.575F, 0.575F, 1.0F);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            context.drawItem(item, 0, 0);
            context.drawStackOverlay(mc.textRenderer, item, 0, 0);
            matrices.pop();
        }
    }
}
