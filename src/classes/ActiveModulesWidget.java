package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.util.math.MatrixStack;
import us.movy.moondlc.Moondlc;

public class ActiveModulesWidget extends AbstractWidget {
    private final Map<IModule, Float> map = new HashMap<>();
    private float current2 = -1.0F;
    private float current3 = -1.0F;
    private float current4 = 1.0F;
    private final ModeWidgetSetting emotka = new ModeWidgetSetting("Emotka", List.of("Right", "Left"), "Right");
    private final ModeWidgetSetting displayMode = new ModeWidgetSetting("Display Mode", List.of("Always", "Active Only"), "Always");
    private final SliderWidgetSetting widgetSize = new SliderWidgetSetting("Widget Size", 0.6F, 1.5F, 0.05F, this.getDraggable().getScale(), "%.1f");

    @Override
    public String getName() {
        return "Moondlc Keybinds";
    }

    public ActiveModulesWidget() {
        super(460.0F, 32.0F);
        this.widgetSize.onChange(v -> this.id_1770((Float)v));
        this.addSetting(this.emotka);
        this.addSetting(this.displayMode);
        this.addSetting(this.widgetSize);
    }

    @Override
    public void render(MatrixStack matrices) {
        float deltaTime = this.getDeltaTime();
        List<IModule> modules = this.findModules(deltaTime);
        boolean var4 = modules.isEmpty() && !this.isChatOpen();
        float scale = this.computeCurrent(!var4, deltaTime);
        if (!var4 || this.isShown()) {
            if (this.current2 < 0.0F) {
                this.current2 = 84.0F;
            }

            this.current2 = this.smoothTo(this.current2, this.id_1777(modules), deltaTime, 12.0F);
            float width2 = this.roundToHalf(this.current2);
            float x4 = this.roundToHalf(this.getDraggable().getX());
            float y2 = this.roundToHalf(this.getDraggable().getY());
            float var9 = 0.0F;

            for (IModule module : modules) {
                var9 += 11.0F * this.map.getOrDefault(module, 0.0F);
            }

            float target = 17.0F + var9 + 10.0F - 3.0F;
            if (this.current3 < 0.0F) {
                this.current3 = target;
            }

            this.current3 = this.smoothTo(this.current3, target, deltaTime, 24.0F);
            matrices.push();
            float x = scale;
            matrices.translate(x4 + width2 / 2.0F, y2 + this.current3 / 2.0F, 0.0F);
            matrices.scale(x, x, 1.0F);
            matrices.translate(-(x4 + width2 / 2.0F), -(y2 + this.current3 / 2.0F), 0.0F);
            MaskStack.drawGlass(matrices, x4, y2, width2, this.current3, scale);
            MaskStack.drawRoundedRect(matrices, x4, y2, width2, 16.0F, MaskStack.vector4f, 0.35F, scale);
            MaskStack.drawRoundedRect(matrices, x4 + 1.0F, y2 + 16.0F, width2 - 2.0F, scale);
            this.current4 = this.smoothTo(this.current4, this.emotka.isSelected("Right") ? 1.0F : 0.0F, deltaTime, 12.0F);
            MaskStack.render(matrices, x4, y2, width2, "KeyBinds", "K", Fonts.ICOMOON, scale, this.current4);
            boolean always = this.displayMode.isSelected("Always");
            float var13 = 0.0F;

            for (IModule module : modules) {
                float alpha = this.map.getOrDefault(module, 0.0F) * scale;
                if (!(alpha < 0.05F)) {
                    float var17 = y2 + 19.6F + var13;
                    String keyName = KeyNameUtil.getKeyName(module.getKeyCode());
                    float width = this.id_1784(keyName);
                    float x3 = x4 + width2 - 6.0F - width;
                    float y = var17 + 0.45F;
                    float x2 = x4 + 6.0F;
                    float var23 = x3 - x2 - 5.0F;
                    String text = this.trimToWidth(this.getSfSemiboldFont(), module.getName(), 6.5F, var23);
                    Color color;
                    if (always) {
                        color = module.isEnabled() ? ThemeColorUtil.getThemeColor(Math.round(255.0F * alpha)) : MaskStack.whiteWithAlpha(alpha * 0.65F);
                    } else {
                        color = MaskStack.whiteWithAlpha(alpha);
                    }

                    this.getSfSemiboldFont().draw(matrices, text, x2, var17 + 5.5F - 3.9F, 6.5F, color, 0.0F);
                    RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x3, y, width, 8.4F, 2.2F, MaskStack.computeColor(alpha));
                    float x5 = x3 + width / 2.0F - this.id_1791(keyName);
                    float y3 = y + 4.2F - 3.9F;
                    this.getSfSemiboldFont().render(matrices, keyName, x5, y3, 6.5F, MaskStack.getThemeColor(alpha), 0.0F);
                    var13 += 11.0F * this.map.getOrDefault(module, 0.0F);
                }
            }

            matrices.pop();
            this.getDraggable().setWidth(width2);
            this.getDraggable().setHeight(this.current3);
        }
    }

    private float id_1777(List<IModule> modules) {
        float labelWidth = Math.max(84.0F, MaskStack.getLabelWidth("KeyBinds", "K"));

        for (IModule module : modules) {
            String keyName = KeyNameUtil.getKeyName(module.getKeyCode());
            float var6 = 6.0F + this.getSfSemiboldFont().getWidth(module.getName(), 6.5F) + 6.0F + this.id_1784(keyName) + 6.0F;
            labelWidth = Math.max(labelWidth, var6);
        }

        return Math.min(labelWidth, this.id_1796());
    }

    private void id_1770(Float v) {
        this.getDraggable().setScale(v);
        DraggableManager.getInstance().save();
    }

    private float id_1791(String keyName) {
        return keyName.length() == 1 ? 0.45F : 0.0F;
    }

    private float id_1784(String text) {
        return Math.max(12.0F, this.getSfSemiboldFont().getWidth(text, 6.5F) + 7.5F);
    }

    private float id_1796() {
        return mc.getWindow() == null ? 180.0F : Math.max(84.0F, mc.getWindow().getScaledWidth() - this.getDraggable().getX() - 8.0F);
    }

    private List<IModule> findModules(float deltaTime) {
        ArrayList<IModule> modules = new ArrayList<>();
        boolean always = this.displayMode.isSelected("Always");

        for (IModule module : Moondlc.getInstance().getModuleManager().getModules()) {
            boolean var6 = module.hasKey() && (always || module.isEnabled());
            float current = this.map.getOrDefault(module, 0.0F);
            float target = var6 ? 1.0F : 0.0F;
            float var9 = this.smoothTo(current, target, deltaTime, var6 ? 18.0F : 10.0F);
            if (!(var9 > 0.01F) && !var6) {
                this.map.remove(module);
            } else {
                this.map.put(module, var9);
            }

            if (var6 || var9 > 0.1F) {
                modules.add(module);
            }
        }

        modules.sort(Comparator.comparing(IModule::getName, String.CASE_INSENSITIVE_ORDER));
        return modules;
    }
}
