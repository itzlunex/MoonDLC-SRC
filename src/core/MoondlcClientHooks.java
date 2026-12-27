package us.movy.moondlc;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import us.m0vy.moondlc.m0vyguard.Cls_021;
import us.m0vy.moondlc.m0vyguard.Cls_024;
import us.m0vy.moondlc.m0vyguard.Cls_097;
import us.m0vy.moondlc.m0vyguard.Cls_563;
import us.m0vy.moondlc.m0vyguard.Cls_657;
import us.m0vy.moondlc.m0vyguard.Cls_055;
import us.m0vy.moondlc.m0vyguard.Cls_376;
import us.m0vy.moondlc.m0vyguard.Cls_395;
import us.m0vy.moondlc.m0vyguard.Cls_435;
import us.m0vy.moondlc.m0vyguard.Cls_451;
import us.m0vy.moondlc.m0vyguard.Cls_538;
import us.m0vy.moondlc.m0vyguard.Cls_551;
import us.m0vy.moondlc.m0vyguard.Cls_721;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.minecraft.client.gui.screen.ChatScreen;
import us.m0vy.moondlc.m0vyguard.Cls_832;
import us.m0vy.moondlc.m0vyguard.CustomFogModule;

public final class MoondlcClientHooks {
    private static volatile boolean initialized = false;
    private static volatile boolean ready = false;

    private MoondlcClientHooks() {}

    /** Posts an event once the client is ready; safe to call from mixins at any time. */
    public static void post(Cls_395 event) {
        if (ready && Moondlc.INSTANCE.getEventManager() != null) {
            Moondlc.INSTANCE.getEventManager().id_9397(event);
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
                    Moondlc.id_0872.error("Failed to initialize Moondlc", t);
                }
            }
        });

        ClientTickEvents.START_CLIENT_TICK.register(client -> post(new Cls_055()));
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> client.execute(() -> post(new Cls_451())));

        // The view model editor is driven by the mouse while the chat is open.
        ScreenEvents.AFTER_INIT.register((client, screen, width, height) -> {
            if (screen instanceof ChatScreen) {
                ScreenEvents.afterRender(screen)
                    .register((s, drawContext, mouseX, mouseY, delta) -> post(new Cls_551(Cls_721.of(drawContext), delta)));
                ScreenMouseEvents.beforeMouseClick(screen)
                    .register((s, mouseX, mouseY, button) -> post(new Cls_435((float)mouseX, (float)mouseY, button)));
                ScreenMouseEvents.beforeMouseRelease(screen)
                    .register((s, mouseX, mouseY, button) -> post(new Cls_538((float)mouseX, (float)mouseY, button)));
                ScreenMouseEvents.allowMouseScroll(screen).register((s, mouseX, mouseY, horizontal, vertical) -> {
                    Cls_376 event = new Cls_376(vertical);
                    post(event);
                    return !event.id_4319();
                });
            }
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (ready && Moondlc.INSTANCE.getEventManager() != null) {
                Moondlc.INSTANCE.getEventManager().id_9397(new Cls_024());
                Moondlc.INSTANCE.getEventManager().id_9397(new Cls_832());
            }
        });

        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            if (ready && Moondlc.INSTANCE.getEventManager() != null) {
                Cls_721 ctx = Cls_721.of(drawContext);
                float tickDelta = tickCounter.getTickDelta(true);
                Moondlc.INSTANCE.getEventManager().id_9397(new Cls_021(ctx, tickDelta));
                Moondlc.INSTANCE.getEventManager().id_9397(new Cls_563(ctx, tickDelta));
            }
        });

        WorldRenderEvents.LAST.register(context -> {
            if (ready && Moondlc.INSTANCE.getEventManager() != null) {
                Moondlc.INSTANCE.getEventManager().id_9397(
                    new Cls_657(
                        context.matrixStack(),
                        context.positionMatrix(),
                        context.projectionMatrix(),
                        context.camera(),
                        context.tickCounter().getTickDelta(true)
                    )
                );

                CustomFogModule customFog = CustomFogModule.getInstance();
                if (customFog != null && customFog.id_0007() && Cls_097.id_1955 != null) {
                    float blurStrength = customFog.id_7446().id_0175();
                    if (blurStrength > 0.0F) {
                        float fogStart = customFog.id_7447().id_2246();
                        float fogEnd = Math.max(fogStart + 1.0F, customFog.id_7447().id_2250());
                        float blurOffset = customFog.id_7444().id_0175();
                        float blurStart = Math.max(0.0F, fogStart + blurOffset);
                        float blurEnd = Math.max(blurStart + 1.0F, fogEnd + blurOffset);
                        float strength = Math.min(1.0F, blurStrength / 10.0F);
                        int iterations = Math.max(1, Math.min(8, Math.round(blurStrength)));
                        float kawaseOffset = Math.max(1.0F, blurStrength * 0.5F);
                        boolean skipSky = customFog.Cls_761().id_0179();
                        Cls_097.id_1955.id_4031(blurStart, blurEnd, strength, iterations, kawaseOffset, 0.0F, skipSky);
                    }
                }
            }
        });
    }
}
