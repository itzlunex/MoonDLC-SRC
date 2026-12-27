package us.m0vy.moondlc.m0vyguard;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.util.math.MatrixStack;
import us.movy.moondlc.Moondlc;

public class WidgetManager {
    private static final WidgetManager WIDGET_MANAGER = new WidgetManager();
    private final List<Widget> widgets = new ArrayList<>();
    private final EventListener<Render2DEvent> render2DListener = this::onRender2D;

    public void id_6241() {
        this.id_6242(new WatermarkWidget(), new ActiveModulesWidget(), new PotionsWidget(), new CooldownsWidget(), new StaffWidget(), new TargetHudWidget(), new ArmorWidget(), new KeybindsWidget(), new RadarWidget(), new SpeedometerWidget(), new CoordinatesWidget(), new MusicBarWidget(), new NotificationsWidget());
        DraggableManager.getInstance().load();
        WidgetSettingsStorage.getInstance().load();
        HUDModule.getInstance().id_4119();
        Moondlc.getInstance().getEventManager().register(this);
    }

    private static boolean id_4569(DraggableElement v, Widget s) {
        return s.getDraggable() == v;
    }

    private void onRender2D(Render2DEvent event) {
        HUDModule hudModule = HUDModule.getInstance();
        WidgetDrawContext context = new WidgetDrawContext(event.getContext(), event.getContext().getMatrices(), event.getTickDelta());
        boolean var4 = hudModule != null && hudModule.isEnabled();

        for (Widget widget : this.widgets) {
            widget.render(context, var4 && this.isWidgetVisible(widget));
        }

        if (var4) {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.currentScreen instanceof ChatScreen) {
                this.addQuad(context.matrixStack());
                DraggableManager.getInstance().getDraggables().forEach((k, v) -> drawDraggableElement(context, (String)k, (DraggableElement)v));
            }

            HudElementsPopup.getInstance().render(context.matrixStack());
            WidgetSettingsPopup.getInstance().drawRoundedRect(context.matrixStack());
        }
    }

    public EventListener getRender2DListener() {
        return this.render2DListener;
    }

    private void drawDraggableElement(WidgetDrawContext context, String k, DraggableElement v) {
        if (v.getModule().isEnabled()) {
            if (this.isDraggableVisible(v)) {
                v.onDraw();
                this.drawDraggableElement(context.matrixStack(), v);
            } else if (v.isActive()) {
                v.onRelease(0);
            }
        }
    }

    private boolean isWidgetVisible(Widget widget) {
        return widget.isWidgetEnabled();
    }

    private void addQuad(MatrixStack matrixStack) {
        DraggableElement v = DraggableManager.getInstance().orElse();
        if (v != null && this.isDraggableVisible(v)) {
            MinecraftClient client = MinecraftClient.getInstance();
            float scaledWidth = client.getWindow().getScaledWidth();
            float scaledHeight = client.getWindow().getScaledHeight();
            float var6 = 20.0F;

            for (float scaledWidth2 = 0.0F; scaledWidth2 <= scaledWidth; scaledWidth2 += var6) {
                int var8 = (int)scaledWidth2 % 100 == 0 ? 42 : 22;
                RenderHelpers.ARC_RENDERER.addQuad(matrixStack, scaledWidth2, 0.0F, scaledWidth2, scaledHeight, new Color(255, 255, 255, var8), 0.45F);
            }

            for (float scaledHeight2 = 0.0F; scaledHeight2 <= scaledHeight; scaledHeight2 += var6) {
                int var12 = (int)scaledHeight2 % 100 == 0 ? 42 : 22;
                RenderHelpers.ARC_RENDERER.addQuad(matrixStack, 0.0F, scaledHeight2, scaledWidth, scaledHeight2, new Color(255, 255, 255, var12), 0.45F);
            }

            float scaledWidth2 = v.getX() + v.getScaledWidth() / 2.0F;
            float scaledHeight2 = v.getY() + v.getScaledHeight() / 2.0F;
            Color themeColor = ThemeColorUtil.getThemeColor(150);
            RenderHelpers.ARC_RENDERER.addQuad(matrixStack, scaledWidth2, 0.0F, scaledWidth2, scaledHeight, themeColor, 0.9F);
            RenderHelpers.ARC_RENDERER.addQuad(matrixStack, 0.0F, scaledHeight2, scaledWidth, scaledHeight2, themeColor, 0.9F);
            RenderHelpers.outlineRenderer.drawRoundedBorder(matrixStack, v.getX(), v.getY(), v.getScaledWidth(), v.getScaledHeight(), 2.0F, 0.9F, themeColor);
        }
    }

    public boolean isDraggableVisible(DraggableElement v) {
        HUDModule hudModule = HUDModule.getInstance();
        return v != null && hudModule.isEnabled() ? this.widgets.stream().filter(s -> id_4569(v, s)).findFirst().map(this::isWidgetVisible).orElse(false) : false;
    }

    public static WidgetManager getInstance() {
        return WIDGET_MANAGER;
    }

    private void drawDraggableElement(MatrixStack matrices, DraggableElement v) {
        if (!(v.getScaledWidth() <= 0.0F) && !(v.getScaledHeight() <= 0.0F)) {
            float width = v.getResizeHandleSize();
            float x = v.getX() + v.getScaledWidth() - width;
            float y = v.getY() + v.getScaledHeight() - width;
            Color color2 = !v.isResizing() && !v.isResizeHovering() ? ThemeColorUtil.getThemeColor(90) : ThemeColorUtil.getThemeColor(145);
            Color color = new Color(255, 255, 255, !v.isResizing() && !v.isResizeHovering() ? 120 : 190);
            RenderHelpers.ARC_RENDERER.drawRoundedRect(matrices, x, y, width, width, 2.0F, color2);
            RenderHelpers.ARC_RENDERER.addQuad(matrices, x + 2.0F, y + width - 2.0F, x + width - 2.0F, y + width - 2.0F, color, 0.8F);
            RenderHelpers.ARC_RENDERER.addQuad(matrices, x + width - 2.0F, y + 2.0F, x + width - 2.0F, y + width - 2.0F, color, 0.8F);
        }
    }

    public List<Widget> getWidgets() {
        return this.widgets;
    }

    public void id_6242(Widget... widgets) {
        this.widgets.addAll(List.of(widgets));
    }
}
