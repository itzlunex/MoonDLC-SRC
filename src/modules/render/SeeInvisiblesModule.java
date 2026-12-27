package us.m0vy.moondlc.m0vyguard;

@ModuleInfo(name = "See Invisibles", category = ModuleCategory.RENDER, desc = "Shows invisible entities")
public class SeeInvisiblesModule extends ModuleBase {
    private final SliderSetting alpha = new SliderSetting(this, "Alpha")
        .min(0.0F)
        .max(1.0F)
        .step(0.1F)
        .defaultValue(0.3F);
    private final EventListener<EntityInvisibilityEvent> entityInvisibilityListener = this::onEntityInvisibility;
    private static final int id_1340 = -992402132;
    private static final int id_1341 = 504648557;

    private void onEntityInvisibility(EntityInvisibilityEvent event) {
        ClientColor color = ClientColor.fromArgb(event.getColor());
        event.setColor(color.withAlpha(this.alpha.getValue() * 255.0F).toArgb());
    }

    public float getAlpha() {
        return this.alpha.getValue();
    }
}
