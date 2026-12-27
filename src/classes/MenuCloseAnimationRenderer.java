package us.m0vy.moondlc.m0vyguard;

import us.movy.moondlc.Moondlc;

public class MenuCloseAnimationRenderer implements ClientAccess {
    private final EventListener<Render2DEvent> render2DListener = MenuCloseAnimationRenderer::onRender2D;

    public MenuCloseAnimationRenderer() {
        Moondlc.getInstance().getEventManager().register(this);
    }

    private static void onRender2D(Render2DEvent event) {
        AnimatedMenuScreen menuScreen = Moondlc.getInstance().getMenuScreen();
        if (menuScreen != null) {
            menuScreen.getMenuAnimation().animateTo(menuScreen.isClosing() ? 0.0F : 1.0F);
            if (menuScreen.isClosing() && !(mc.currentScreen instanceof AnimatedMenuScreen)) {
                if (menuScreen.getMenuAnimation().getValue() > 0.01F) {
                    UiDrawContext context = UiDrawContext.of(event.getContext(), -1, -1, mc.getRenderTickCounter().getTickDelta(false));
                    menuScreen.render(context);
                } else {
                    menuScreen.finishCloseAnimation();
                }
            }
        }
    }
}
