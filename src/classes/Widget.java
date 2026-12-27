package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.Identifier;
import net.minecraft.client.util.math.MatrixStack;

public abstract class Widget implements ClientHolder, MatrixDrawable {
    private final EasingFunction sineOut = EasingFunction.SINE_OUT;
    private final long id_2491 = 100L;
    private final Animation visibilityAnimation = new Animation(300L, 0.0F, Easing.OVERSHOOT_SOFT);
    private final DraggableElement draggable;
    private boolean id_8766;
    private final List settings = new ArrayList();

    public abstract String getName();

    protected Widget(float x, float y) {
        this.draggable = this.computeDraggableElement(x, y, this.getName());
    }

    public void render(WidgetDrawContext context, boolean visible) {
        this.visibilityAnimation.setEasing(visible ? Easing.OVERSHOOT_SOFT : Easing.ANTICIPATE);
        this.visibilityAnimation.animate(visible);
        float visibilityAnimation = Math.max(0.0F, this.visibilityAnimation.getValue());
        if (visible || !(visibilityAnimation <= 0.001F)) {
            float visibilityAnimation2 = Math.min(1.0F, visibilityAnimation);
            float x2 = 0.5F + visibilityAnimation * 0.5F;
            float x = this.draggable.getX() + this.draggable.getScaledWidth() * 0.5F;
            float y = this.draggable.getY() + this.draggable.getScaledHeight() * 0.5F;
            float[] shaderColor = RenderSystem.getShaderColor();
            float red = shaderColor[0];
            float green = shaderColor[1];
            float blue = shaderColor[2];
            float alpha = shaderColor[3];
            MatrixStack matrixStack = context.matrixStack();
            matrixStack.push();
            matrixStack.translate(x, y, 0.0F);
            matrixStack.scale(x2, x2, 1.0F);
            matrixStack.translate(-x, -y, 0.0F);
            RenderSystem.setShaderColor(red, green, blue, alpha * visibilityAnimation2);

            try {
                this.render(context);
            } finally {
                RenderSystem.setShaderColor(red, green, blue, alpha);
                matrixStack.pop();
            }
        }
    }

    public EasingFunction getSineOut() {
        return this.sineOut;
    }

    public float scaled() {
        return this.scaled(3.0F);
    }

    public void render(WidgetDrawContext context) {
        this.drawAction(context.matrixStack(), () -> this.id_5474(context));
    }

    public DraggableElement getDraggable() {
        return this.draggable;
    }

    public void addSetting(WidgetSetting setting) {
        this.settings.add(setting);
    }

    public boolean id_6905() {
        String text = this.getShortName().toLowerCase();
        return text.contains("keybind")
            || text.contains("potion")
            || text.contains("cooldown")
            || text.contains("staff")
            || text.contains("inventory")
            || text.contains("notification")
            || text.contains("xyz");
    }

    public BasicFont getProductSansMedium() {
        return Fonts.PRODUCT_SANS_MEDIUM;
    }

    public String getDisplayName() {
        String text = this.getShortName();
        if (text.toLowerCase().startsWith("moondlc ")) {
            text = text.substring("moondlc ".length());
        }

        if (text.equalsIgnoreCase("Target Info")) {
            return "Target HUD";
        } else if (text.equalsIgnoreCase("Armor")) {
            return "Armor HUD";
        } else if (text.equalsIgnoreCase("MusicBar")) {
            return "Music Bar";
        } else if (text.equalsIgnoreCase("Speed Graph")) {
            return "Speed Graph";
        } else if (text.equalsIgnoreCase("Keybinds")) {
            return "Keybinds";
        } else if (text.equalsIgnoreCase("Potions")) {
            return "Potions";
        } else if (text.equalsIgnoreCase("Cooldowns")) {
            return "Cooldowns";
        } else if (text.equalsIgnoreCase("Staffs")) {
            return "Staff List";
        } else if (text.equalsIgnoreCase("Inventory")) {
            return "Inventory";
        } else if (text.equalsIgnoreCase("XYZ")) {
            return "XYZ";
        } else if (text.equalsIgnoreCase("Watermark")) {
            return "Watermark";
        } else if (text.equalsIgnoreCase("Radar")) {
            return "Radar";
        } else {
            return text.equalsIgnoreCase("Notifications") ? "Notifications" : text;
        }
    }

    public BasicFont getBasicFont() {
        String text = this.getShortName().toLowerCase();
        return !text.contains("notification") && !text.contains("xyz") && !text.contains("inventory") && !text.contains("cooldown") ? Fonts.ICOMOON : Fonts.ICON_DESHUX_FONT;
    }

    public List<WidgetSetting> getWidgetSettings() {
        if (this.settings.isEmpty() && this.draggable != null) {
            SliderWidgetSetting widgetSize = new SliderWidgetSetting("Widget Size", 0.6F, 1.5F, 0.05F, this.draggable.getScale(), "%.1f");
            widgetSize.onChange(v -> this.id_8769((Float)v));
            this.settings.add(widgetSize);
        }

        return this.settings;
    }

    private void id_8769(Float v) {
        this.draggable.setScale(v);
        DraggableManager.getInstance().save();
    }

    public boolean isWidgetEnabled() {
        return HUDModule.getInstance() != null && HUDModule.getInstance().widgets.isSelected(this.getShortName());
    }

    public void id_8770(boolean var1) {
        this.id_8766 = var1;
        if (HUDModule.getInstance() != null) {
            for (MultiSelectOption multiSelectOption : (List<MultiSelectOption>)HUDModule.getInstance().widgets.getOptions()) {
                if (multiSelectOption.getName().equals(this.getShortName())) {
                    boolean multiSelectOption2 = multiSelectOption.isSelected();
                    if (var1 && !multiSelectOption2) {
                        multiSelectOption.select();
                    } else if (!var1 && multiSelectOption2) {
                        multiSelectOption.getMultiSelectOption();
                    }
                    break;
                }
            }
        }
    }

    public String getShortName() {
        return this.getName();
    }

    public String id_6907() {
        String text = this.getShortName().toLowerCase();
        if (text.contains("notification")) {
            return "i";
        } else if (text.contains("cooldown")) {
            return "i";
        } else if (text.contains("xyz")) {
            return "q";
        } else if (text.contains("inventory")) {
            return "g";
        } else if (text.contains("keybind")) {
            return "K";
        } else if (text.contains("potion")) {
            return "P";
        } else {
            return text.contains("staff") ? "S" : "";
        }
    }

    public float scaled(float var1) {
        return GuiScale.getInstance().scaled(var1);
    }

    public Identifier getIdentifier() {
        String text = this.getShortName().toLowerCase();
        if (text.contains("target")) {
            return Identifier.of("moondlc", "textures/icons/widget_settings/target_hud.png");
        } else if (text.contains("armor")) {
            return Identifier.of("moondlc", "textures/icons/widget_settings/armor_hud.png");
        } else if (text.contains("watermark")) {
            return Identifier.of("moondlc", "textures/icons/widget_settings/watermark.png");
        } else if (text.contains("radar")) {
            return Identifier.of("moondlc", "textures/icons/widget_settings/radar.png");
        } else if (text.contains("speed")) {
            return Identifier.of("moondlc", "textures/icons/widget_settings/speed_graph.png");
        } else {
            return text.contains("music")
                ? Identifier.of("moondlc", "textures/icons/widget_settings/music_bar.png")
                : Identifier.of("moondlc", "textures/icons/hud/drag.png");
        }
    }

    protected void drawAction(MatrixStack matrixStack, Runnable action) {
        float scale = this.draggable.getScale();
        if (Math.abs(scale - 1.0F) < 0.001F) {
            action.run();
        } else {
            matrixStack.push();
            matrixStack.translate(this.draggable.getX(), this.draggable.getY(), 0.0F);
            matrixStack.scale(scale, scale, 1.0F);
            matrixStack.translate(-this.draggable.getX(), -this.draggable.getY(), 0.0F);
            action.run();
            matrixStack.pop();
        }
    }

    public BasicFont getProductSansBold() {
        return Fonts.PRODUCT_SANS_BOLD;
    }

    public long id_8771() {
        return 100L;
    }

    private void id_5474(WidgetDrawContext context) {
        this.render(context.matrixStack());
    }

    public boolean id_4985() {
        return false;
    }

    public float getScale() {
        return GuiScale.getInstance().getScale();
    }

    private DraggableElement computeDraggableElement(float initialXVal, float initialYVal, String name) {
        return DraggableManager.getInstance().computeDraggableElement(HUDModule.getInstance(), name, initialXVal, initialYVal);
    }

    public Animation getVisibilityAnimation() {
        return this.visibilityAnimation;
    }
}
