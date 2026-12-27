package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Identifier;
import us.movy.moondlc.Moondlc;

public class CrosshairImageOverlay implements ClientAccess {
    private static final Animation ANIMATION = new Animation(500L, Easing.QUART_IN);
    private static boolean id_0172;
    private static boolean id_6811;
    private static boolean id_8383;
    private final EventListener<KeyEvent> keyListener = CrosshairImageOverlay::onKey;
    private final EventListener<OutlineRenderEvent> outlineRenderListener = CrosshairImageOverlay::onOutlineRender;
    private static final int Cls_152 = -328780068;
    private static final int id_8386 = -1578209006;

    public CrosshairImageOverlay() {
        Moondlc.getInstance().getEventManager().register(this);
    }

    private static void onOutlineRender(OutlineRenderEvent event) {
        if (ANIMATION.getValue() == 1.0 && !id_0172) {
            id_0172 = true;
        }

        ANIMATION.animateTo(id_0172 ? 0.0F : 1.0F);
        if (ANIMATION.getValue() != 0.0F || !id_0172) {
            float width = 200.0F;
            float x = (mc.getWindow().getScaledWidth() - width) / 2.0F;
            float y = (mc.getWindow().getScaledHeight() - width) / 2.0F;
            Identifier poshalkoTexture = Moondlc.id("icons/poshalko.png");
            event.getContext().drawTexture(poshalkoTexture, x, y, width, width, ThemeColorSetting.textColor.withAlpha(255.0F * ANIMATION.getValue()));
        }
    }

    private static void onKey(KeyEvent event) {
        int key = event.getKey();
        int action = event.getAction();
        if (key == 90) {
            id_6811 = action != 0;
        } else if (key == 86) {
            id_8383 = action != 0;
        }

        if (id_6811 && id_8383) {
            id_0172 = false;
            ANIMATION.animateTo(1.0F);
        }
    }
}
