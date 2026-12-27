package us.movy.moondlc;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import us.m0vy.moondlc.m0vyguard.Render2DEvent;
import us.m0vy.moondlc.m0vyguard.TickEvent;
import us.m0vy.moondlc.m0vyguard.RenderUtil;
import us.m0vy.moondlc.m0vyguard.HandledScreenRenderEvent;
import us.m0vy.moondlc.m0vyguard.Render3DEvent;
import us.m0vy.moondlc.m0vyguard.PreTickEvent;
import us.m0vy.moondlc.m0vyguard.ScreenMouseScrollEvent;
import us.m0vy.moondlc.m0vyguard.Event;
import us.m0vy.moondlc.m0vyguard.ScreenMouseReleaseEvent;
import us.m0vy.moondlc.m0vyguard.DisconnectEvent;
import us.m0vy.moondlc.m0vyguard.ScreenMouseClickEvent;
import us.m0vy.moondlc.m0vyguard.ScreenRenderEvent;
import us.m0vy.moondlc.m0vyguard.ClientDrawContext;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.minecraft.client.gui.screen.ChatScreen;
import us.m0vy.moondlc.m0vyguard.WorldChangeEvent;
import us.m0vy.moondlc.m0vyguard.CustomFogModule;

public final class MoondlcClientHooks {
    private static volatile boolean initialized = false;
    private static volatile boolean ready = false;

    private MoondlcClientHooks() {}

    /** Posts an event once the client is ready; safe to call from mixins at any time. */
    public static void post(Event event) {
        if (ready && Moondlc.INSTANCE.getEventManager() != null) {
            Moondlc.INSTANCE.getEventManager().post(event);
        }
    }

    public static void init() {
        ClientLifecycleEvents.CLIENT_STARTED.register(client -> {
            if (!initialized) {
                initialized = true;
                try {
                    Moondlc.INSTANCE.initialize();
                    ready = true;
                } catch (Throwable t) {
                    Moondlc.LOGGER.error("Failed to initialize Moondlc", t);
                }
            }
        });

        ClientTickEvents.START_CLIENT_TICK.register(client -> post(new PreTickEvent()));
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> client.execute(() -> post(new DisconnectEvent())));

        // The view model editor is driven by the mouse while the chat is open.
        ScreenEvents.AFTER_INIT.register((client, screen, width, height) -> {
            if (screen instanceof ChatScreen) {
                ScreenEvents.afterRender(screen)
                    .register((s, drawContext, mouseX, mouseY, delta) -> post(new ScreenRenderEvent(ClientDrawContext.of(drawContext), delta)));
                ScreenMouseEvents.beforeMouseClick(screen)
                    .register((s, mouseX, mouseY, button) -> post(new ScreenMouseReleaseEvent((float)mouseX, (float)mouseY, button)));
                ScreenMouseEvents.beforeMouseRelease(screen)
                    .register((s, mouseX, mouseY, button) -> post(new ScreenMouseClickEvent((float)mouseX, (float)mouseY, button)));
                ScreenMouseEvents.allowMouseScroll(screen).register((s, mouseX, mouseY, horizontal, vertical) -> {
                    ScreenMouseScrollEvent event = new ScreenMouseScrollEvent(vertical);
                    post(event);
                    return !event.isCancelled();
                });
            }
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (ready && Moondlc.INSTANCE.getEventManager() != null) {
                Moondlc.INSTANCE.getEventManager().post(new TickEvent());
                Moondlc.INSTANCE.getEventManager().post(new WorldChangeEvent());
            }
        });

        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            if (ready && Moondlc.INSTANCE.getEventManager() != null) {
                ClientDrawContext ctx = ClientDrawContext.of(drawContext);
                float tickDelta = tickCounter.getTickDelta(true);
                Moondlc.INSTANCE.getEventManager().post(new Render2DEvent(ctx, tickDelta));
                Moondlc.INSTANCE.getEventManager().post(new HandledScreenRenderEvent(ctx, tickDelta));
            }
        });

        WorldRenderEvents.LAST.register(context -> {
            if (ready && Moondlc.INSTANCE.getEventManager() != null) {
                Moondlc.INSTANCE.getEventManager().post(
                    new Render3DEvent(
                        context.matrixStack(),
                        context.positionMatrix(),
                        context.projectionMatrix(),
                        context.camera(),
                        context.tickCounter().getTickDelta(true)
                    )
                );

                CustomFogModule customFog = CustomFogModule.getInstance();
                if (customFog != null && customFog.isEnabled() && RenderUtil.fogBlurRenderer != null) {
                    float blurStrength = customFog.getBlurStrength().getValue();
                    if (blurStrength > 0.0F) {
                        float fogStart = customFog.getDistance().getLowerValue();
                        float fogEnd = Math.max(fogStart + 1.0F, customFog.getDistance().getUpperValue());
                        float blurOffset = customFog.getBlurOffset().getValue();
                        float blurStart = Math.max(0.0F, fogStart + blurOffset);
                        float blurEnd = Math.max(blurStart + 1.0F, fogEnd + blurOffset);
                        float strength = Math.min(1.0F, blurStrength / 10.0F);
                        int iterations = Math.max(1, Math.min(8, Math.round(blurStrength)));
                        float kawaseOffset = Math.max(1.0F, blurStrength * 0.5F);
                        boolean skipSky = customFog.getNoSkyBlur().isEnabled();
                        RenderUtil.fogBlurRenderer.id_4031(blurStart, blurEnd, strength, iterations, kawaseOffset, 0.0F, skipSky);
                    }
                }
            }
        });
    }
}
