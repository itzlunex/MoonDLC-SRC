package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.entity.player.ItemCooldownManager;
import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;

public class CooldownsWidget extends AbstractWidget {
    private static Set newKeySet = java.util.concurrent.ConcurrentHashMap.newKeySet();
    private final Map<String, Float> map = new HashMap<>();
    private final Map map2 = new HashMap();
    private float current2 = -1.0F;
    private float current3 = -1.0F;
    private float current4 = 1.0F;
    private final ModeWidgetSetting emotka = new ModeWidgetSetting("Emotka", List.of("Right", "Left"), "Right");
    private final ModeWidgetSetting items = new ModeWidgetSetting("Items", List.of("Combat", "All"), "Combat");
    private final SliderWidgetSetting widgetSize = new SliderWidgetSetting("Widget Size", 0.6F, 1.5F, 0.05F, this.getDraggable().getScale(), "%.1f");

    @Override
    public String getName() {
        return "Moondlc Cooldowns";
    }

    public CooldownsWidget() {
        super(490.0F, 32.0F);
        this.widgetSize.onChange(v -> this.id_5472((Float)v));
        this.addSetting(this.emotka);
        this.addSetting(this.items);
        this.addSetting(this.widgetSize);
    }

    @Override
    public void render(WidgetDrawContext context) {
        this.drawAction(context.matrixStack(), () -> this.id_5474(context));
    }

    @Override
    public void render(MatrixStack matrices) {
    }

    private void id_5474(WidgetDrawContext context) {
        this.render(context.matrixStack(), context.context());
    }

    private List<CooldownEntry> findCooldownEntries(float deltaTime) {
        LinkedHashMap<String, CooldownEntry> cooldownEntryMap = new LinkedHashMap<>();
        ItemCooldownManager itemCooldownManager = mc.player.getItemCooldownManager();
        boolean combat = this.items.isSelected("Combat");

        for (int i = 0; i < mc.player.getInventory().size(); i++) {
            ItemStack stack = mc.player.getInventory().getStack(i);
            if (!stack.isEmpty() && (!combat || newKeySet.contains(stack.getItem())) && itemCooldownManager.isCoolingDown(stack)) {
                String name = stack.getName().getString();
                if (!cooldownEntryMap.containsKey(name)) {
                    long now = System.currentTimeMillis();
                    this.map2.putIfAbsent(name, now);
                    float cooldownProgress = itemCooldownManager.getCooldownProgress(stack, 0.0F);
                    float time = cooldownProgress * 3.0F;
                    cooldownEntryMap.put(name, new CooldownEntry(name, stack, time));
                }
            }
        }

        for (String text : cooldownEntryMap.keySet()) {
            this.map.put(text, this.smoothTo(this.map.getOrDefault(text, 0.0F), 1.0F, deltaTime, 18.0F));
        }

        this.map.entrySet().removeIf(entry -> this.id_5476(cooldownEntryMap, deltaTime, entry));

        for (Entry<String, Float> entry : new ArrayList<>(this.map.entrySet())) {
            if (!cooldownEntryMap.containsKey(entry.getKey())) {
                this.map.put((String)entry.getKey(), this.smoothTo((Float)entry.getValue(), 0.0F, deltaTime, 10.0F));
            }
        }

        return new ArrayList<>(cooldownEntryMap.values());
    }

    private boolean id_5476(Map cooldownEntryMap, float deltaTime, Entry entry) {
        return !cooldownEntryMap.containsKey(entry.getKey()) && this.smoothTo((Float)entry.getValue(), 0.0F, deltaTime, 10.0F) < 0.02F;
    }

    private void id_5472(Float v) {
        this.getDraggable().setScale(v);
        DraggableManager.getInstance().save();
    }

    private void render(MatrixStack matrices, DrawContext context) {
        if (mc.player != null) {
            float deltaTime = this.getDeltaTime();
            List<CooldownEntry> cooldownEntries = this.findCooldownEntries(deltaTime);
            boolean var5 = cooldownEntries.isEmpty() && !this.isChatOpen();
            float scale = this.computeCurrent(!var5, deltaTime);
            if (!var5 || this.isShown()) {
                if (this.current2 < 0.0F) {
                    this.current2 = 80.0F;
                }

                this.current2 = this.smoothTo(this.current2, 84.0F, deltaTime, 12.0F);
                float width2 = this.roundToHalf(this.current2);
                float x4 = this.roundToHalf(this.getDraggable().getX());
                float y3 = this.roundToHalf(this.getDraggable().getY());
                float var10 = 0.0F;

                for (CooldownEntry cooldownEntry : cooldownEntries) {
                    var10 += 11.5F * this.map.getOrDefault(cooldownEntry.name(), 0.0F);
                }

                float target = 17.0F + var10 + 10.0F - 3.0F;
                if (this.current3 < 0.0F) {
                    this.current3 = target;
                }

                this.current3 = this.smoothTo(this.current3, target, deltaTime, 24.0F);
                matrices.push();
                float x = scale;
                matrices.translate(x4 + width2 / 2.0F, y3 + this.current3 / 2.0F, 0.0F);
                matrices.scale(x, x, 1.0F);
                matrices.translate(-(x4 + width2 / 2.0F), -(y3 + this.current3 / 2.0F), 0.0F);
                MaskStack.drawGlass(matrices, x4, y3, width2, this.current3, scale);
                MaskStack.drawRoundedRect(matrices, x4, y3, width2, 16.0F, MaskStack.vector4f, 0.35F, scale);
                MaskStack.drawRoundedRect(matrices, x4 + 1.0F, y3 + 16.0F, width2 - 2.0F, scale);
                this.current4 = this.smoothTo(this.current4, this.emotka.isSelected("Right") ? 1.0F : 0.0F, deltaTime, 12.0F);
                MaskStack.render(matrices, x4, y3, width2, "Cooldowns", "i", Fonts.ICON_DESHUX_FONT, scale, this.current4);
                float var13 = 0.0F;

                for (CooldownEntry cooldownEntry : cooldownEntries) {
                    float alpha = this.map.getOrDefault(cooldownEntry.name(), 0.0F) * scale;
                    if (!(alpha < 0.05F)) {
                        float var17 = y3 + 19.6F + var13;
                        float var18 = 11.5F;
                        float var19 = 8.0F;
                        float x2 = x4 + 6.0F;
                        float y = var17 + (var18 - var19) / 2.0F;
                        matrices.push();
                        matrices.translate(x2, y, 0.0F);
                        matrices.scale(0.5F, 0.5F, 1.0F);
                        context.drawItem(cooldownEntry.stack(), 0, 0);
                        matrices.pop();
                        float x3 = x2 + var19 + 3.2F;
                        float y2 = var17 + (var18 - this.getSfSemiboldFont().id_2731(6.4F)) / 2.0F - 0.4F;
                        String text = this.trimToWidth(this.getSfSemiboldFont(), cooldownEntry.name(), 6.4F, width2 - 40.0F);
                        this.getSfSemiboldFont().draw(matrices, text, x3, y2, 6.4F, MaskStack.whiteWithAlpha(alpha), 0.0F);
                        String text2 = String.format("%.1fs", cooldownEntry.remainingSeconds());
                        float width = this.getSfSemiboldFont().getWidth(text2, 6.4F);
                        this.getSfSemiboldFont().draw(matrices, text2, x4 + width2 - 6.0F - width, y2, 6.4F, MaskStack.getThemeColor(alpha), 0.0F);
                        var13 += var18 * this.map.getOrDefault(cooldownEntry.name(), 0.0F);
                    }
                }

                matrices.pop();
                this.getDraggable().setWidth(width2);
                this.getDraggable().setHeight(this.current3);
            }
        }
    }
}
